package com.almonium.analyzer.analyzer.service;

import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.almonium.learning.lexicon.model.enums.WantedState;
import java.time.Duration;
import java.util.concurrent.Semaphore;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Holds a waiting sheet's request open until the entry it waits for is written, so the sheet is told and does not
 * ask on a timer. The dictionary holds the question in its turn ({@link Dictionary#awaited}); this asks it again
 * until the reader's time is up. A held request keeps a thread, so only so many are held at once: past that a
 * request is answered as it stands, and the sheet asks again after a pause of its own.
 */
@Component
@RequiredArgsConstructor
public class DiscoverEntryWait {
    /** The longest one request is held; a sheet that waits longer sends another. */
    static final Duration LONGEST = Duration.ofSeconds(25);

    /** Seconds the dictionary holds one question: well under the time this backend waits for any answer of its. */
    static final int ONE_QUESTION = 10;

    /** A question the dictionary answered this fast it did not hold; asking again at once would only spin. */
    private static final Duration NOT_HELD = Duration.ofMillis(500);

    private static final int HELD_AT_ONCE = 50;

    private final Dictionary dictionary;
    private final Semaphore held = new Semaphore(HELD_AT_ONCE);

    public Wanted standing(String language, String entry, Duration atMost) {
        return standing(language, entry, atMost, null);
    }

    public Wanted standing(String language, String entry, Duration atMost, String phase) {
        Wanted wanted = dictionary.awaited(language, entry, 0);
        Duration longest = atMost.compareTo(LONGEST) > 0 ? LONGEST : atMost;
        if (phase != null
                && wanted != null
                && !phase.equals(wanted.phase() == null ? wanted.state().name() : wanted.phase())) return wanted;
        if (!unsettled(wanted) || longest.isZero() || longest.isNegative() || !held.tryAcquire()) {
            return wanted;
        }
        try {
            long until = System.nanoTime() + longest.toNanos();
            while (unsettled(wanted)) {
                long left = until - System.nanoTime();
                if (left <= 0) {
                    break;
                }
                long asked = System.nanoTime();
                int seconds = (int) Math.clamp(Duration.ofNanos(left).toSeconds(), 1, ONE_QUESTION);
                var previous = wanted;
                wanted = phase == null
                        ? dictionary.awaited(language, entry, seconds)
                        : dictionary.awaitedSince(language, entry, seconds, phase);
                if (!previous.equals(wanted) || System.nanoTime() - asked < NOT_HELD.toNanos()) {
                    break;
                }
            }
            return wanted;
        } finally {
            held.release();
        }
    }

    private static boolean unsettled(Wanted wanted) {
        return wanted != null && (wanted.state() == WantedState.QUEUED || wanted.state() == WantedState.WRITING);
    }
}
