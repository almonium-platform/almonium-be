package com.almonium.learning.encounter;

import static com.almonium.analyzer.translator.model.enums.Language.*;
import static com.almonium.learning.encounter.dto.Encounter.Kind.*;
import static com.almonium.learning.encounter.dto.Encounter.Source.*;
import static org.assertj.core.api.Assertions.*;

import com.almonium.card.core.service.LearnerFinder;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.encounter.dto.Encounter.*;
import com.almonium.learning.encounter.repository.EncounterStore;
import com.almonium.learning.encounter.service.EncounterService;
import com.almonium.learning.review.service.EnglishReviewSeedService;
import com.almonium.learning.review.service.ReviewService;
import com.almonium.user.core.exception.BadUserRequestActionException;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest(showSql = false)
@ImportTestcontainers(PostgresContainer.class)
@Import({
    EncounterStore.class,
    EncounterService.class,
    ReviewService.class,
    EnglishReviewSeedService.class,
    LearnerFinder.class
})
@Sql("classpath:db/add-users.sql")
@Sql(
        statements =
                "insert into learner(id,user_id,language,self_reported_level,active,created_at) values (gen_random_uuid(),'01956ce2-34fa-71f2-97b1-dacd41dbaba1','EN','B1',true,now())")
class EncounterHistoryTest {
    @TestConfiguration
    @EnableJpaAuditing
    static class Auditing {}

    private static final UUID JOHN = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1");
    private static final UUID JANE = UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf");

    @Autowired
    EncounterService encounters;

    @Autowired
    EnglishReviewSeedService seed;

    @Autowired
    EntityManager em;

    @Test
    void unsavedLookupsArePrivateAndPaged() {
        for (int i = 0; i < 21; i++)
            encounters.record(
                    JOHN, new Observation(EN, DISCOVER, INSPECTED, List.of("  Fox "), null, null, null, null));
        assertThat(encounters.history(JOHN, EN, "FOX", 0).more()).isTrue();
        assertThat(encounters.history(JOHN, EN, "fox", 20).events()).hasSize(1);
        assertThat(encounters.history(JANE, EN, "fox", 0).events()).isEmpty();
        assertThat(encounters.history(JOHN, DE, "fox", 0).events()).isEmpty();
    }

    @Test
    void almoLookupsRememberTheSentenceWithoutCreatingABookVisit() {
        encounters.record(
                JOHN,
                new Observation(EN, ALMO, INSPECTED, List.of("journey"), "How was the journey?", null, null, null));
        var event = encounters.history(JOHN, EN, "journey", 0).events().getFirst();
        assertThat(event.source()).isEqualTo("ALMO");
        assertThat(event.context()).isEqualTo("How was the journey?");
        assertThat(event.bookTitle()).isNull();
        assertThatThrownBy(() -> encounters.record(
                        JOHN,
                        new Observation(EN, ALMO, DISPLAYED, List.of("journey"), null, null, null, UUID.randomUUID())))
                .isInstanceOf(BadUserRequestActionException.class);
    }

    @Test
    void joinsReviewEvidenceWithoutGradingExposuresOrRecordingUnownedWords() {
        seed.seed(JOHN, JANE);
        em.flush();
        var display = new Observation(
                EN, READER, DISPLAYED, List.of("scARce", "scarce", "other"), null, "Moon", 3, UUID.randomUUID());
        encounters.record(JOHN, display);
        encounters.record(JOHN, display);
        encounters.record(JANE, display);
        encounters.record(
                JOHN, new Observation(EN, READER, TRANSLATED, List.of("scarce"), "Water was scarce.", "Moon", 3, null));
        assertThat(encounters.history(JOHN, EN, "other", 0).events()).isEmpty();
        assertThat(encounters.history(JANE, EN, "scarce", 0).events()).isEmpty();
        var rows = encounters.history(JOHN, EN, "scarce", 0).events();
        assertThat(rows).extracting(Event::kind).containsExactly("TRANSLATED", "DISPLAYED", "REVIEWED", "SAVED");
        var all = encounters.history(JOHN, EN, null, 0);
        assertThat(all.more()).isTrue();
        assertThat(all.events()).hasSize(20);
        assertThat(all.events().getFirst().entry()).isEqualTo("scarce");
        assertThat(encounters.history(JANE, EN, null, 0).events()).isEmpty();
        assertThat(rows.getFirst().bookTitle()).isEqualTo("Moon");
        assertThat(rows.getFirst().context()).isEqualTo("Water was scarce.");
        assertThat(rows.get(2).outcome()).isEqualTo("RECOVERED_WITH_HINT");
        assertThatThrownBy(() -> encounters.record(
                        JOHN, new Observation(EN, READER, DISPLAYED, List.of("scarce"), null, null, null, null)))
                .isInstanceOf(BadUserRequestActionException.class);
    }
}
