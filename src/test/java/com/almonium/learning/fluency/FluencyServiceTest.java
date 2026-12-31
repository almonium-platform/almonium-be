package com.almonium.learning.fluency;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.analyzer.translator.model.enums.LanguageVariety;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.learning.inference.InferenceClient;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.model.entity.User;
import com.almonium.user.core.repository.UserRepository;
import jakarta.validation.Validation;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.json.JsonMapper;

class FluencyServiceTest {
    private final InferenceClient model = mock();
    private final LearnerFinder learners = mock();
    private final UserRepository users = mock();
    private final User user = mock();
    private final FluencyReviewService reviews = mock();
    private final FluencyService trainer = new FluencyService(
            model,
            learners,
            users,
            JsonMapper.builder().build(),
            Validation.buildDefaultValidatorFactory().getValidator(),
            reviews);
    private final FluencyService.Attempt attempt =
            new FluencyService.Attempt(Language.UK, "I made a photo.", null, null, null, null);

    FluencyServiceTest() {
        when(user.getId()).thenReturn(UUID.randomUUID());
        when(users.findFluentLangsById(user.getId())).thenReturn(Set.of(Language.UK));
        when(learners.findActiveLearner(user, Language.EN))
                .thenReturn(Learner.builder()
                        .language(Language.EN)
                        .selfReportedLevel(CEFR.A2)
                        .variety(LanguageVariety.EN_GB)
                        .build());
    }

    private void answer(String content) {
        when(model.complete(any(), any(), any(), any()))
                .thenReturn(new InferenceClient.Completion(content, "test", 5, 6));
    }

    @Test
    void exercisesRespectProfileAndShareBudgetWithFeedback() {
        answer("""
            {"exercises":[{"source":"Де ти?","example":"Where are you?"},{"source":"Привіт","example":"Hi"},
            {"source":"Ходімо","example":"Let's go"}]}
            """);
        var controller = new FluencyController(trainer, JsonMapper.builder().build());
        for (int i = 0; i < 10; i++)
            assertThat(controller.prompts(user, Language.EN, Language.UK).exercises())
                    .extracting(FluencyService.Exercise::source)
                    .containsExactly("Де ти?", "Привіт", "Ходімо");
        verify(model, times(10))
                .complete(
                        eq(InferenceClient.Job.FLUENCY_PROMPTS),
                        any(),
                        argThat(s -> s.contains("en-GB") && s.contains("A2") && s.contains("No reported speech")),
                        any());
        assertThatThrownBy(() -> trainer.feedback(user, Language.EN, attempt))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("429");
    }

    @Test
    void refusesUnknownBridgeBeforeBuyingAnAnswer() {
        assertThatThrownBy(() -> trainer.prompts(user, Language.EN, Language.DE))
                .isInstanceOf(ResponseStatusException.class);
        verifyNoInteractions(model);
    }

    @Test
    void checksPreviewSpansAndRejectsIncompleteFinalFeedback() {
        var json = JsonMapper.builder().build();
        String draft = """
            {"natural":"I took a photo.","fixes":[{"kind":"Verb","before":"imagined","after":"took","why":"Collocation"}]}
            """;
        when(model.complete(any(), any(), any(), any(), any())).thenAnswer(call -> {
            java.util.function.Consumer<tools.jackson.databind.JsonNode> preview = call.getArgument(4);
            preview.accept(json.readTree("{}"));
            preview.accept(json.readTree(draft));
            return new InferenceClient.Completion(draft, "test", 5, 6);
        });
        var drafts = new java.util.ArrayList<FluencyService.Feedback>();
        assertThatThrownBy(() -> trainer.feedback(user, Language.EN, attempt, drafts::add))
                .isInstanceOf(ApiIntegrationException.class);
        verify(reviews, never()).record(any(), any(), any(), any());
        assertThat(drafts).singleElement().satisfies(value -> {
            assertThat(value.natural()).isEqualTo("I took a photo.");
            assertThat(value.fixes()).isEmpty();
        });
    }

    @Test
    void namesTheExplanationLanguageAndDropsOnlyTheMalformedEdit() {
        answer("""
            {"natural":"I took a photo.","note":"Добре","fixes":[
            {"kind":"Артикль","before":"","after":"a","why":"Артикль"},
            {"kind":"Дієслово","before":"made","after":"took","why":"Сполучення слів"}],
            "casual":{"text":"I got a shot.","why":"Коротше"},"formal":{"text":"I took a photograph.","why":"Повне слово"}}
            """);
        var result = trainer.feedback(user, Language.EN, attempt);
        assertThat(result.fixes()).extracting(FluencyService.Fix::before).containsExactly("made");
        verify(model)
                .complete(
                        eq(InferenceClient.Job.FLUENCY_FEEDBACK),
                        any(),
                        argThat(prompt -> prompt.contains("Ukrainian (UK)")),
                        any());
    }

    @Test
    void offersLevelAppropriatePracticeWithTheCorrectionAndChecksTheFollowUpInContext() {
        answer("""
            {"natural":"I took a photo.","note":"One change","fixes":[
            {"kind":"Verb","before":"made","after":"took","why":"Use take with photo.","practice":"Я зробив фото заходу сонця."}],
            "casual":{"text":"I got a shot.","why":"Informal"},"formal":{"text":"I took a photograph.","why":"Full noun"}}
            """);
        var fix = trainer.feedback(user, Language.EN, attempt).fixes().getFirst();
        assertThat(fix.practice()).isEqualTo("Я зробив фото заходу сонця.");
        verify(model)
                .complete(
                        eq(InferenceClient.Job.FLUENCY_FEEDBACK),
                        any(),
                        argThat(prompt -> prompt.contains("A2")
                                && prompt.contains("this exact pattern")
                                && prompt.contains("BRIDGE language")),
                        any());
        answer("""
            {"natural":"I took a photo of the sunset.","note":"Correct collocation.","fixes":[],
            "casual":{"text":"I got a shot.","why":"Informal"},"formal":{"text":"I took a photograph.","why":"Full noun"}}
            """);
        var next = new FluencyService.Attempt(
                Language.UK, "I took a photo of the sunset.", fix.practice(), null, fix.why(), null);
        assertThat(trainer.feedback(user, Language.EN, next).fixes()).isEmpty();
        verify(model)
                .complete(
                        eq(InferenceClient.Job.FLUENCY_FEEDBACK),
                        any(),
                        argThat(prompt ->
                                prompt.contains("applied that pattern") && prompt.contains("valid alternative")),
                        argThat(turns -> turns.getFirst().content().contains(fix.practice())
                                && turns.getFirst().content().contains(fix.why())));
    }

    @Test
    void unusablePracticeNeverCostsTheLearnerTheCorrection() {
        var original = new FluencyService.Attempt(
                Language.UK, "I made a photo.", "Я зробив фото.", "I took a picture.", null, null);
        for (String prompt : new String[] {
            "",
            "I made a photo.",
            " I took a photo. ",
            "Я зробив фото.",
            "I took a picture.",
            "https://example.com",
            "x".repeat(401)
        }) {
            answer("""
                {"natural":"I took a photo.","note":"One change","fixes":[
                {"kind":"Verb","before":"made","after":"took","why":"Collocation","practice":"%s"}],
                "casual":{"text":"I got a shot.","why":"Informal"},"formal":{"text":"I took a photograph.","why":"Full noun"}}
                """.formatted(prompt));
            assertThat(trainer.feedback(user, Language.EN, original).fixes())
                    .singleElement()
                    .satisfies(fix -> assertThat(fix.practice()).isNull());
        }
    }

    @Test
    void checksQuotedSpansAndRequiredFields() {
        String reply = """
            {"natural":"I took a photo.","note":"One change","fixes":[{"kind":"Verb","before":"made","after":"took","why":"Collocation"}],
            "casual":{"text":"I got a shot.","why":"Informal"},"formal":{"text":"I took a photograph.","why":"Full noun"},"variety":null}
            """;
        answer(reply);
        assertThat(trainer.feedback(user, Language.EN, attempt).natural()).isEqualTo("I took a photo.");
        assertThat(trainer.feedback(user, Language.EN, attempt).fixes()).hasSize(1);
        for (String mismatch : new String[] {
            reply.replace("made", "invented"), reply.replace("took", "made"), reply.replace("made", "took")
        }) {
            answer(mismatch);
            assertThat(trainer.feedback(user, Language.EN, attempt).fixes()).isEmpty();
        }
        for (String invalid : new String[] {"{}", "bad"}) {
            answer(invalid);
            assertThatThrownBy(() -> trainer.feedback(user, Language.EN, attempt))
                    .isInstanceOf(ApiIntegrationException.class);
        }
    }
}
