package com.almonium.learning.review.service;

import static com.almonium.analyzer.translator.model.enums.Language.EN;
import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.card.core.model.entity.LearningItem;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.config.PostgresContainer;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.model.entity.User;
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
@Import({ReviewService.class, LearnerFinder.class})
@Sql("classpath:db/add-users.sql")
class BookReviewTest {
    @TestConfiguration
    @EnableJpaAuditing
    static class Auditing {}

    private static final UUID TARGET = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1");
    private static final UUID OPERATOR = UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf");

    @Autowired
    TestEntityManager em;

    @Autowired
    ReviewService reviews;

    @Test
    void groupsAnOwnersSavesByEditionAndSchedulesOnlyTheirDueItems() {
        var user = em.find(User.class, TARGET);
        var other = em.find(User.class, OPERATOR);
        var learner = em.persist(Learner.builder()
                .selfReportedLevel(CEFR.B1)
                .user(user)
                .language(EN)
                .build());
        var stranger = em.persist(Learner.builder()
                .selfReportedLevel(CEFR.B1)
                .user(other)
                .language(EN)
                .build());
        UUID first = UUID.randomUUID();
        UUID second = UUID.randomUUID();
        for (int i = 0; i < 13; i++) {
            var item = save(learner, first, "word" + i);
            if (i == 11) item.setLeech(true);
            if (i == 12) item.setDueAt(Instant.now().plusSeconds(5000));
        }
        save(learner, second, "other");
        save(learner, null, "manual");
        save(stranger, first, "private");
        em.flush();
        em.clear();
        assertThat(reviews.books(user, EN))
                .hasSize(2)
                .filteredOn(book -> book.bookId().equals(first))
                .singleElement()
                .satisfies(book -> {
                    assertThat(book.saved()).isEqualTo(13);
                    assertThat(book.due()).isEqualTo(11);
                    assertThat(book.title()).isEqualTo("Same title");
                });
        var words = reviews.bookWords(user, EN, first);
        assertThat(words).hasSize(13).allSatisfy(word -> {
            assertThat(word.entry()).startsWith("word");
            assertThat(word.sequence()).isZero();
            assertThat(word.chapter()).isEqualTo(1);
            assertThat(word.context()).isEqualTo("The sentence.");
            assertThat(word.meaning()).isEqualTo("test");
        });
        assertThat(reviews.bookWords(other, EN, second)).isEmpty();
        var session = reviews.startBookSession(user, EN, first);
        assertThat(session.backlogCount()).isEqualTo(11);
        assertThat(session.items())
                .hasSize(10)
                .extracting(i -> i.itemId())
                .containsExactlyElementsOf(
                        words.stream().limit(10).map(w -> w.itemId()).toList());
    }

    private LearningItem save(Learner owner, UUID book, String word) {
        return em.persist(LearningItem.builder()
                .owner(owner)
                .legacyOwnerId(owner.getUser().getId())
                .language(EN)
                .entry(word)
                .normalizedForm(word)
                .selectedSense("test")
                .sourceBookId(book)
                .sourceBookTitle("Same title")
                .sourceChapter(0)
                .sourcePlace(new com.almonium.learning.book.model.entity.ChapterPlace(1, 1, 2))
                .sourceContext("The sentence.")
                .dueAt(Instant.now())
                .build());
    }
}
