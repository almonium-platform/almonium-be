package com.almonium.learning.review.service;

import static com.almonium.analyzer.translator.model.enums.Language.EN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.card.core.model.entity.LearningItem;
import com.almonium.card.core.repository.LearningItemRepository;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.review.model.ReviewOutcome;
import com.almonium.learning.review.repository.ReviewEventRepository;
import com.almonium.user.core.exception.BadUserRequestActionException;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.model.entity.User;
import io.github.openspacedrepetition.Card;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest(showSql = false)
@ImportTestcontainers(PostgresContainer.class)
@Import({EnglishReviewSeedService.class, ReviewService.class, LearnerFinder.class})
@Sql("classpath:db/add-users.sql")
class EnglishReviewSeedServiceTest {
    @TestConfiguration
    @EnableJpaAuditing
    static class Auditing {}

    private static final UUID TARGET = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1");
    private static final UUID OPERATOR = UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf");

    @Autowired
    TestEntityManager em;

    @Autowired
    EnglishReviewSeedService seed;

    @Autowired
    ReviewService reviews;

    @Autowired
    LearningItemRepository items;

    @Autowired
    ReviewEventRepository events;

    @Test
    void addsOnlyMissingWordsAndReplaysGradedSessionsForTheTarget() {
        var learner = em.persist(Learner.builder()
                .selfReportedLevel(CEFR.B1)
                .user(em.find(User.class, TARGET))
                .language(EN)
                .build());
        em.persist(LearningItem.builder()
                .owner(learner)
                .legacyOwnerId(TARGET)
                .language(EN)
                .entry("Launch")
                .normalizedForm("launch")
                .selectedSense("my meaning")
                .dueAt(Instant.now())
                .build());
        var result = seed.seed(TARGET, OPERATOR);
        em.flush();
        em.clear();
        assertThat(result).isEqualTo(new EnglishReviewSeedService.Result(63, 1, 159));
        assertThat(seed.seed(TARGET, OPERATOR)).isEqualTo(new EnglishReviewSeedService.Result(0, 64, 0));
        var words = items.findAllByOwner(learner);
        assertThat(words).hasSize(64);
        assertThat(words)
                .filteredOn(i -> i.getEntry().equals("Launch"))
                .singleElement()
                .satisfies(i -> {
                    assertThat(i.getTotalReviews()).isZero();
                    assertThat(i.getSelectedSense()).isEqualTo("my meaning");
                });
        assertThat(words.stream()
                        .filter(i -> i.getFsrsCardJson() != null)
                        .map(i -> Card.fromJson(i.getFsrsCardJson()).getState().name()))
                .contains("LEARNING", "REVIEW", "RELEARNING");
        var history = events.findAll();
        assertThat(history).hasSize(result.reviews()).allSatisfy(event -> {
            assertThat(event.getOwner().getId()).isEqualTo(TARGET);
            assertThat(event.getSession().getCompletedAt()).isNotNull();
            assertThat(event.getReviewedAt()).isBetween(event.getLearningItem().getCreatedAt(), Instant.now());
        });
        assertThat(history)
                .extracting(e -> e.getOutcome())
                .contains(ReviewOutcome.INCORRECT, ReviewOutcome.CORRECT, ReviewOutcome.RECOVERED_WITH_HINT);
        User user = em.find(User.class, TARGET);
        var summary = reviews.getSummary(user, EN);
        assertThat(summary.leechCount()).isEqualTo(8);
        assertThat(summary.dueCount()).isBetween(20L, 48L);
        assertThat(reviews.startSession(user, EN).items()).hasSize(10);
    }

    @Test
    void requiresActiveEnglish() {
        em.persist(Learner.builder()
                .selfReportedLevel(CEFR.B1)
                .user(em.find(User.class, TARGET))
                .language(EN)
                .active(false)
                .build());
        assertThatThrownBy(() -> seed.seed(TARGET, OPERATOR)).isInstanceOf(BadUserRequestActionException.class);
        assertThat(items.count()).isZero();
    }
}
