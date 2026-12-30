package com.almonium.learning.fluency;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.fluency.FluencyExercises.Profile;
import com.almonium.learning.fluency.FluencyService.Exercise;
import com.almonium.learning.fluency.FluencyService.Prompts;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(5)
class FluencyExercisesTest {
    private final FluencyExercises exercises = new FluencyExercises();
    private final UUID reader = UUID.randomUUID();
    private final Profile english = new Profile(Language.EN, Language.UK, CEFR.A2, "en-GB");
    private final Prompts generated = new Prompts(List.of(new Exercise("Де ти?", "Where are you?")));

    @Test
    void starterDoesNotWaitForStudioAndReadersShareOnePendingBatch() throws Exception {
        var started = new CountDownLatch(1);
        var answer = new CompletableFuture<Prompts>();
        var calls = new AtomicInteger();
        Supplier<Prompts> write = () -> {
            calls.incrementAndGet();
            started.countDown();
            return answer.join();
        };
        try {
            var first = exercises.next(reader, english, write);
            assertThat(first.exercises()).hasSize(3);
            assertThat(started.await(2, TimeUnit.SECONDS)).isTrue();
            assertThat(exercises.next(UUID.randomUUID(), english, write)).isEqualTo(first);
            assertThat(calls.get()).isEqualTo(1);
        } finally {
            answer.complete(generated);
        }
        assertThat(exercises.next(reader, english, write)).isEqualTo(generated);
    }

    @Test
    void failedGenerationIsRetriedAndVarietiesStaySeparate() {
        var german = new Profile(Language.DE, Language.EN, CEFR.B1, "de-DE");
        var swiss = new Profile(Language.DE, Language.EN, CEFR.B1, "de-CH");
        assertThatThrownBy(() -> exercises.next(reader, german, () -> {
                    throw new IllegalStateException();
                }))
                .isInstanceOf(IllegalStateException.class);
        assertThat(exercises.next(UUID.randomUUID(), german, () -> generated)).isEqualTo(generated);
        var other = new Prompts(List.of(new Exercise("Hello", "Grüezi")));
        assertThat(exercises.next(reader, swiss, () -> other)).isEqualTo(other);
    }

    @Test
    void englishStartersHaveDistinctCuesAtEveryLevel() {
        for (var level : CEFR.values()) {
            var profile = new Profile(Language.EN, Language.EN, level, "en-US");
            assertThat(exercises.next(reader, profile, () -> generated).exercises())
                    .hasSize(3)
                    .allSatisfy(item -> assertThat(item.source()).isNotEqualTo(item.example()));
        }
    }
}
