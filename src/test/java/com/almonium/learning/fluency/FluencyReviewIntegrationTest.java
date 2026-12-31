package com.almonium.learning.fluency;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.fluency.FluencyExercises.Profile;
import com.almonium.learning.fluency.FluencyService.Attempt;
import com.almonium.learning.fluency.FluencyService.Feedback;
import com.almonium.learning.fluency.FluencyService.Fix;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest(showSql = false)
@ImportTestcontainers(PostgresContainer.class)
@Import({FluencyReviewRepository.class, FluencyReviewService.class})
@Sql(
        statements = {
            "insert into user_core(id,username,email,email_verified,registered,setup_step) values ('01956ce2-34fa-71f2-97b1-dadc41dbaf82','fluency_tester','fluency@example.com',true,now(),'COMPLETED')",
            "insert into learner(id,user_id,language,self_reported_level,active,created_at) values ('01956ce2-34fa-71f2-97b1-dadc41dbaf83','01956ce2-34fa-71f2-97b1-dadc41dbaf82','EN','A2',true,now())"
        })
class FluencyReviewIntegrationTest {
    private final UUID learner = UUID.fromString("01956ce2-34fa-71f2-97b1-dadc41dbaf83");
    private final Profile profile = new Profile(Language.EN, Language.UK, CEFR.A2, "");
    private final Fix fix = new Fix("Verb", "made", "took", "Collocation", "Зроби фото в музеї.", "take-a-photo");

    @Autowired
    FluencyReviewService reviews;

    private void mistake(String text, String source) {
        reviews.record(
                learner,
                profile,
                new Attempt(Language.UK, text, source, null, null, null),
                new Feedback("I took a photo.", "Verb", List.of(fix, fix), null, null, null, false));
    }

    @Test
    void repeatDetectionIsScopedAndForgettingCannotCrossLearners() {
        mistake("I made a photo.", null);
        mistake("I made a photo!", null);
        assertThat(reviews.patterns(learner)).containsExactly("take-a-photo");
        assertThat(reviews.suggestions(learner, profile)).isEmpty();
        mistake("We made a photo.", null);
        var review = reviews.suggestions(learner, profile).getFirst();
        assertThat(review.source()).isEqualTo(fix.practice());
        assertThat(reviews.suggestions(UUID.randomUUID(), profile)).isEmpty();
        assertThat(reviews.suggestions(learner, new Profile(Language.EN, Language.UK, CEFR.B1, "")))
                .isEmpty();
        assertThat(reviews.suggestions(learner, new Profile(Language.EN, Language.EN, CEFR.A2, "")))
                .isEmpty();
        reviews.forget(UUID.randomUUID(), review.id());
        assertThat(reviews.suggestions(learner, profile)).hasSize(1);
        reviews.forget(learner, review.id());
        assertThat(reviews.patterns(learner)).isEmpty();
    }

    @Test
    void editingAnExerciseDoesNotPromoteItAndOnlyApplyingThePatternClearsIt() {
        mistake("I made a photo.", "First prompt");
        mistake("We made a photo.", "First prompt");
        assertThat(reviews.suggestions(learner, profile)).isEmpty();
        mistake("We made a photo.", "Second prompt");
        var retry =
                new Attempt(Language.UK, "Take a photo in the museum.", fix.practice(), null, fix.why(), fix.pattern());
        reviews.record(
                learner, profile, retry, new Feedback("OK", "Other phrasing", List.of(), null, null, null, false));
        assertThat(reviews.suggestions(learner, profile)).hasSize(1);
        reviews.record(learner, profile, retry, new Feedback("OK", "Correct", List.of(), null, null, null, true));
        assertThat(reviews.patterns(learner)).isEmpty();
    }
}
