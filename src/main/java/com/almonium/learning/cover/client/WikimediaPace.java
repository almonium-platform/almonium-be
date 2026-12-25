package com.almonium.learning.cover.client;

import java.time.Duration;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpStatusCodeException;

/**
 * How fast this service asks Wikimedia. Its APIs give a client that names itself 200 requests a minute and ask for
 * them one after another (mediawiki.org/wiki/Wikimedia_APIs/Rate_limits). One work's search is some eighty requests,
 * and on 25 December 2026 a shelf of publications asked for many works at once: Wikimedia answered 429 ninety times
 * and 138 cover choices failed. So requests go one at a time with a gap between them, a refusal is waited out for as
 * long as Wikimedia says, and only {@link #WALKS} works are searched at once; the others are told to come back.
 */
@Slf4j
@Component
public class WikimediaPace {
    /** 150 requests a minute, a quarter under the limit: staging shares the address. */
    static final Duration GAP = Duration.ofMillis(400);

    /** How many times one request waits out a refusal before the work gives up. */
    static final int RETRIES = 3;
    /** Wikimedia's own advice where it names no wait: five seconds, then longer. */
    static final Duration FIRST_WAIT = Duration.ofSeconds(5);

    static final Duration LONGEST_WAIT = Duration.ofSeconds(60);
    /** Works searched at once: two finish in about a minute each, well inside the studio's five. */
    static final int WALKS = 2;

    static final Duration COME_BACK = Duration.ofSeconds(60);

    interface Sleeper {
        void sleep(Duration time) throws InterruptedException;
    }

    private final ReentrantLock line = new ReentrantLock(true);
    private final Semaphore walks = new Semaphore(WALKS, true);
    private final Sleeper sleeper;
    private final LongSupplier nanoTime;
    private final Duration walkWait;
    /** When the next request may leave; read and written by whoever holds the line. */
    private long nextAt;

    @Autowired
    public WikimediaPace() {
        this(time -> Thread.sleep(time.toMillis()), System::nanoTime, Duration.ofSeconds(15));
    }

    WikimediaPace(Sleeper sleeper, LongSupplier nanoTime, Duration walkWait) {
        this.sleeper = sleeper;
        this.nanoTime = nanoTime;
        this.walkWait = walkWait;
        this.nextAt = nanoTime.getAsLong();
    }

    /**
     * One request to a Wikimedia API, in its turn. A refusal (429, 503, or {@link WikimediaBusyException} from an
     * answer that says "too busy") is waited out with the line held, since it is said to this whole service.
     */
    public <T> T ask(Supplier<T> request) {
        line.lock();
        try {
            for (int attempt = 0; ; attempt++) {
                pause(Duration.ofNanos(nextAt - nanoTime.getAsLong()));
                Duration wait;
                try {
                    return request.get();
                } catch (WikimediaBusyException busy) {
                    wait = waitFor(null, attempt);
                    refuse(busy, busy.getMessage(), attempt, wait);
                } catch (HttpStatusCodeException refused) {
                    int status = refused.getStatusCode().value();
                    if (status != 429 && status != 503) {
                        throw refused;
                    }
                    wait = waitFor(refused.getResponseHeaders(), attempt);
                    refuse(refused, "Wikimedia answered " + status, attempt, wait);
                } finally {
                    nextAt = nanoTime.getAsLong() + GAP.toNanos();
                }
                pause(wait);
            }
        } finally {
            line.unlock();
        }
    }

    /** The whole search for one work. With {@link #WALKS} already running and no place soon, the caller comes back. */
    public <T> T walk(Supplier<T> search) {
        boolean entered;
        try {
            entered = walks.tryAcquire(walkWait.toMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            entered = false;
        }
        if (!entered) {
            throw new WikimediaBusyException("Other works are being searched on Wikimedia", COME_BACK);
        }
        try {
            return search.get();
        } finally {
            walks.release();
        }
    }

    private static void refuse(RuntimeException cause, String what, int attempt, Duration wait) {
        if (attempt >= RETRIES) {
            WikimediaBusyException busy =
                    new WikimediaBusyException(what + " after " + RETRIES + " waits", COME_BACK.plus(wait));
            busy.initCause(cause);
            throw busy;
        }
        log.info("{}; asking again in {} s", what, wait.toSeconds());
    }

    /** What Wikimedia asks for in Retry-After, or five seconds doubling; never more than a minute. */
    private static Duration waitFor(HttpHeaders headers, int attempt) {
        Duration wait = FIRST_WAIT.multipliedBy(1L << Math.min(attempt, 4));
        String asked = headers == null ? null : headers.getFirst(HttpHeaders.RETRY_AFTER);
        if (asked != null && asked.strip().matches("\\d{1,6}")) {
            wait = Duration.ofSeconds(Long.parseLong(asked.strip()));
        }
        return wait.compareTo(LONGEST_WAIT) > 0 ? LONGEST_WAIT : wait;
    }

    private void pause(Duration time) {
        if (time.isNegative() || time.isZero()) {
            return;
        }
        try {
            sleeper.sleep(time);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw new WikimediaBusyException("Interrupted while waiting for Wikimedia", COME_BACK);
        }
    }
}
