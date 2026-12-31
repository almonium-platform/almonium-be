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
    void firstVisitGeneratesOnDemandAndOnlyOtherReadersReuseTheSet() {
        var calls = new AtomicInteger();
        var second = new Prompts(List.of(new Exercise("Як справи?", "How are you?")));
        Supplier<Prompts> write = () -> calls.incrementAndGet() == 1 ? generated : second;

        assertThat(exercises.next(reader, english, write)).isSameAs(generated);
        assertThat(exercises.next(UUID.randomUUID(), english, write)).isSameAs(generated);
        assertThat(calls.get()).isOne();
        assertThat(exercises.next(reader, english, write)).isSameAs(second);
        assertThat(calls.get()).isEqualTo(2);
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
}
