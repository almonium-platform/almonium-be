package com.almonium.learning.cover.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;

class WikimediaPaceTest {
    /** A clock that only moves when the pace sleeps, and what it slept. */
    AtomicLong now = new AtomicLong();

    List<Duration> slept = new ArrayList<>();
    WikimediaPace pace;

    @BeforeEach
    void setUp() {
        pace = new WikimediaPace(
                time -> {
                    slept.add(time);
                    now.addAndGet(time.toNanos());
                },
                now::get,
                Duration.ofMillis(20));
    }

    @Test
    void requestsLeaveAGapBetweenThem() {
        pace.ask(() -> "first");
        pace.ask(() -> "second");
        pace.ask(() -> "third");

        assertThat(slept).containsExactly(WikimediaPace.GAP, WikimediaPace.GAP);
    }

    @Test
    void aRefusalIsWaitedOutForAsLongAsWikimediaAsks() {
        AtomicInteger asked = new AtomicInteger();

        String answer = pace.ask(() -> {
            if (asked.incrementAndGet() == 1) {
                throw tooManyRequests("12");
            }
            return "answered";
        });

        assertThat(answer).isEqualTo("answered");
        assertThat(slept).containsExactly(Duration.ofSeconds(12));
    }

    @Test
    void aRefusalThatNamesNoWaitIsWaitedOutFiveSecondsThenLonger() {
        AtomicInteger asked = new AtomicInteger();

        pace.ask(() -> {
            if (asked.incrementAndGet() <= 2) {
                throw tooManyRequests(null);
            }
            return "answered";
        });

        assertThat(slept).containsExactly(Duration.ofSeconds(5), Duration.ofSeconds(10));
    }

    @Test
    void aRefusalOfThisServiceIsWaitedOutWithTheLineHeldAndABusyAnswerWithItFree() {
        List<Boolean> heldWhileWaiting = new ArrayList<>();
        WikimediaPace[] made = new WikimediaPace[1];
        made[0] = new WikimediaPace(time -> heldWhileWaiting.add(made[0].lineHeld()), now::get, Duration.ZERO);
        AtomicInteger asked = new AtomicInteger();

        made[0].ask(() -> {
            if (asked.incrementAndGet() == 1) {
                throw tooManyRequests("12");
            }
            return "answered";
        });
        asked.set(0);
        made[0].ask(() -> {
            if (asked.incrementAndGet() == 1) {
                throw new WikimediaBusyException("search is too busy", WikimediaPace.COME_BACK);
            }
            return "answered";
        });

        // the refusal's wait, then (the clock stands still here) the gap before each later request, held as well
        assertThat(heldWhileWaiting).startsWith(true);
        assertThat(heldWhileWaiting).contains(false);
        assertThat(heldWhileWaiting.indexOf(false)).isGreaterThan(0);
    }

    @Test
    void aWaitIsNeverLongerThanAMinute() {
        AtomicInteger asked = new AtomicInteger();

        pace.ask(() -> {
            if (asked.incrementAndGet() == 1) {
                throw tooManyRequests("3600");
            }
            return "answered";
        });

        assertThat(slept).containsExactly(WikimediaPace.LONGEST_WAIT);
    }

    @Test
    void aRequestStillRefusedAfterItsWaitsTellsTheCallerToComeBack() {
        AtomicInteger asked = new AtomicInteger();

        assertThatThrownBy(() -> pace.ask(() -> {
                    asked.incrementAndGet();
                    throw tooManyRequests("1");
                }))
                .isInstanceOf(WikimediaBusyException.class)
                .hasMessageContaining("429");
        assertThat(asked).hasValue(WikimediaPace.RETRIES + 1);
    }

    @Test
    void anAnswerThatIsNotARefusalIsNotAskedAgain() {
        AtomicInteger asked = new AtomicInteger();

        assertThatThrownBy(() -> pace.ask(() -> {
                    asked.incrementAndGet();
                    throw HttpClientErrorException.create(HttpStatus.NOT_FOUND, "Not Found", null, null, null);
                }))
                .isInstanceOf(HttpClientErrorException.NotFound.class);
        assertThat(asked).hasValue(1);
    }

    @Test
    void aWorkBeyondThoseBeingSearchedIsToldToComeBack() throws InterruptedException {
        CountDownLatch searching = new CountDownLatch(WikimediaPace.WALKS);
        CountDownLatch finish = new CountDownLatch(1);
        List<Thread> searches = new ArrayList<>();
        for (int work = 0; work < WikimediaPace.WALKS; work++) {
            searches.add(Thread.ofVirtual()
                    .start(() -> pace.walk(() -> {
                        searching.countDown();
                        try {
                            finish.await();
                        } catch (InterruptedException interrupted) {
                            Thread.currentThread().interrupt();
                        }
                        return "found";
                    })));
        }
        searching.await();

        assertThatThrownBy(() -> pace.walk(() -> "one too many"))
                .isInstanceOfSatisfying(
                        WikimediaBusyException.class,
                        busy -> assertThat(busy.getRetryAfter()).isEqualTo(WikimediaPace.COME_BACK));

        finish.countDown();
        for (Thread search : searches) {
            search.join();
        }
        assertThat(pace.walk(() -> "a place again")).isEqualTo("a place again");
    }

    private static HttpClientErrorException tooManyRequests(String retryAfter) {
        HttpHeaders headers = new HttpHeaders();
        if (retryAfter != null) {
            headers.set(HttpHeaders.RETRY_AFTER, retryAfter);
        }
        return HttpClientErrorException.create(HttpStatus.TOO_MANY_REQUESTS, "Too Many Requests", headers, null, null);
    }
}
