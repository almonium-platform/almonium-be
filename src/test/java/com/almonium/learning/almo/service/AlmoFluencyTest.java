package com.almonium.learning.almo.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.fluency.FluencyReviewService;
import com.almonium.learning.inference.InferenceClient.Turn;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.repository.UserRepository;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class AlmoFluencyTest {
    private final UserRepository users = mock();
    private final FluencyReviewService reviews = mock();
    private final AlmoFluency fluency = new AlmoFluency(users, reviews);
    private final AlmoFluency.Context context =
            new AlmoFluency.Context(UUID.randomUUID(), Language.UK, CEFR.A2, List.of());
    private static final String TEXT = "I made a photo.";
    private static final String PRACTICE = "Зроби фото лісу.";

    @Test
    void ignoresQuotesCopiesAndUnsubstantiatedOrUnsafeCorrections() {
        var fix = mistake("took a photo", PRACTICE);
        for (String input : List.of(
                "I took a photo.", "He said “I made a photo.”", TEXT + " www.example.com", "I made a photograph.")) {
            fluency.record(context, input, List.of(new Turn("user", input)), fix);
        }
        fluency.record(context, TEXT, List.of(new Turn("assistant", TEXT)), fix);
        fluency.record(context, TEXT, List.of(new Turn("assistant", PRACTICE)), fix);
        fluency.record(context, TEXT, List.of(), mistake("made a photo", PRACTICE));
        fluency.record(context, TEXT, List.of(), mistake("took a photo", "Translate " + TEXT));
        fluency.record(context, TEXT, List.of(), mistake("took a photo", "Send to test@example.com"));
        fluency.record(context, TEXT, List.of(), mistake("took a photo", "after"));
        verifyNoInteractions(reviews);
    }

    @Test
    void fallsBackToAFluentLanguageAndKeepsChatAvailableOnReviewFailures() {
        UUID owner = UUID.randomUUID();
        Learner learner = mock();
        when(learner.getId()).thenReturn(context.learner());
        when(learner.getLanguage()).thenReturn(Language.EN);
        when(learner.getSelfReportedLevel()).thenReturn(CEFR.A2);
        when(users.findFluentLangsById(owner)).thenReturn(Set.of(Language.UK, Language.EN));
        assertThat(fluency.prepare(owner, learner, Language.FR)).isEqualTo(context);
        when(reviews.patterns(context.learner())).thenThrow(new IllegalStateException());
        assertThat(fluency.prepare(owner, learner, null)).isNull();
        doThrow(new IllegalStateException()).when(reviews).recordChat(any(), any(), any(), any(), any());
        fluency.record(context, TEXT, List.of(new Turn("user", TEXT)), mistake("took a photo", PRACTICE));
        verify(reviews).recordChat(eq(context.learner()), eq(Language.UK), eq(CEFR.A2), eq(TEXT), any());
    }

    private static AlmoDraft.Mistake mistake(String after, String practice) {
        return new AlmoDraft.Mistake("made a photo", after, "take-a-photo", "Дієслово", practice);
    }
}
