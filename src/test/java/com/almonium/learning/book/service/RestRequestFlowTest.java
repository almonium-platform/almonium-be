package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.PostgresContainer;
import com.almonium.infra.notification.service.NotificationService;
import com.almonium.learning.book.dto.response.RestRequestRow;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookSample;
import com.almonium.learning.book.model.entity.LearnerBookProgress;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.LearnerBookProgressRepository;
import com.almonium.learning.book.repository.RestRequestRepository;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.user.core.exception.ResourceConflictException;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.model.entity.User;
import com.almonium.user.core.repository.UserRepository;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.jdbc.Sql;

/** Asking for the rest of a first chapter, and the whole book arriving in its place, against PostgreSQL. */
@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Import({RestRequestService.class, RestRequestFlowTest.Auditing.class})
@Sql(scripts = "classpath:db/add-users.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class RestRequestFlowTest {
    @TestConfiguration
    @EnableJpaAuditing
    static class Auditing {}

    private static final BookSample FIRST = new BookSample(1, 21, 2);

    @MockitoBean
    BookService bookService;

    @MockitoBean
    ReadingRights readingRights;

    @MockitoBean
    NotificationService notifications;

    @MockitoBean
    BookEmailService emails;

    @Autowired
    RestRequestService service;

    @Autowired
    RestRequestRepository requests;

    @Autowired
    LearnerBookProgressRepository progress;

    @Autowired
    BookRepository books;

    @Autowired
    UserRepository users;

    @Autowired
    EntityManager entityManager;

    User john;
    User jane;
    Book colomba;

    @BeforeEach
    void setUp() {
        john = users.findByEmail("john@email.com").orElseThrow();
        jane = users.findByEmail("jane@email.com").orElseThrow();
        colomba = sample("colomba");
        when(readingRights.requireReadable(any(Book.class))).thenAnswer(call -> call.getArgument(0));
    }

    private Book sample(String slug) {
        Book book = new Book();
        book.setEditionSlug(slug + "-fr-b1");
        book.setWorkSlug(slug);
        book.setSourceHash("h");
        book.setTitle(slug);
        book.setAuthor("Prosper Mérimée");
        book.setPublicationYear(1840);
        book.setLanguage(Language.FR);
        book.setOriginalLanguage(Language.FR);
        book.setCefrLevel(CEFR.B1);
        book.setEditionType("adaptation");
        book.setWordCount(2000);
        book.setSample(FIRST);
        Book saved = books.saveAndFlush(book);
        when(bookService.getBookById(saved.getId())).thenReturn(saved);
        return saved;
    }

    @Test
    void askingTwiceIsOneRequestAndItCanBeTakenBack() {
        service.ask(john, colomba.getId());
        service.ask(john, colomba.getId());
        assertThat(service.asked(john, colomba.getId())).isTrue();
        assertThat(service.asked(jane, colomba.getId())).isFalse();
        assertThat(requests.count()).isEqualTo(1);

        service.takeBack(john, colomba.getId());
        assertThat(service.asked(john, colomba.getId())).isFalse();
    }

    @Test
    void theRestOfAWholeBookCannotBeAskedFor() {
        colomba.setSample(null);
        assertThatThrownBy(() -> service.ask(john, colomba.getId())).isInstanceOf(ResourceConflictException.class);
    }

    @Test
    void theStudioIsToldTheMostWantedFirst() {
        Book carmen = sample("carmen");
        service.ask(john, colomba.getId());
        service.ask(john, carmen.getId());
        service.ask(jane, carmen.getId());

        assertThat(service.waiting())
                .extracting(RestRequestRow::editionSlug, RestRequestRow::readers)
                .containsExactly(
                        org.assertj.core.groups.Tuple.tuple("carmen-fr-b1", 2L),
                        org.assertj.core.groups.Tuple.tuple("colomba-fr-b1", 1L));
    }

    @Test
    void theWholeBookTellsWhoeverAskedOnceAndKeepsEveryPlace() {
        service.ask(john, colomba.getId());
        Learner learner = new Learner(john, Language.FR, CEFR.B1);
        entityManager.persist(learner);
        LearnerBookProgress read = new LearnerBookProgress(learner, colomba, 100);
        read.setLastReadAt(Instant.now());
        LearnerBookProgress place = progress.saveAndFlush(read);

        colomba.setSample(null);
        colomba.setWordCount(40000);
        service.settlePublished(colomba, FIRST, 2000);
        entityManager.flush();
        entityManager.clear();

        assertThat(progress.findById(place.getId()).orElseThrow().getProgressPercentage())
                .isEqualTo(5);
        verify(notifications)
                .notifyOfRestPublished(
                        eq(john), any(), eq("colomba"), anyString(), any(), eq("/books/colomba-fr-b1/2"), eq(false));
        verify(emails).restPublished(eq(john), eq("colomba"), anyString(), eq("/books/colomba-fr-b1/2"), eq(false));
        assertThat(service.waiting()).isEmpty();
        assertThat(service.asked(john, colomba.getId())).isFalse();

        // published again whole, nobody is told twice
        service.settlePublished(colomba, null, 40000);
        verify(notifications)
                .notifyOfRestPublished(eq(john), any(), anyString(), anyString(), any(), anyString(), anyBoolean());
    }

    @Test
    void aFirstChapterPublishedAgainTellsNobody() {
        service.ask(john, colomba.getId());
        service.settlePublished(colomba, FIRST, 2000);

        verify(notifications, never()).notifyOfRestPublished(any(), any(), any(), any(), any(), any(), anyBoolean());
        assertThat(service.asked(john, colomba.getId())).isTrue();
    }

    @Test
    void theWholeOfACollectionOpensAtItsBeginningForWhoReadOneStory() {
        BookSample story = new BookSample(1, 8, 3, true);
        colomba.setSample(story);
        Learner learner = new Learner(john, Language.FR, CEFR.B1);
        entityManager.persist(learner);
        LearnerBookProgress place = new LearnerBookProgress(learner, colomba, 100);
        place.setCurrentChapter(2);
        place.setLastReadAt(Instant.now());
        progress.saveAndFlush(place);
        service.ask(john, colomba.getId());

        colomba.setSample(null);
        colomba.setWordCount(40000);
        service.settlePublished(colomba, story, 2000);
        entityManager.flush();
        entityManager.clear();

        LearnerBookProgress after = progress.findById(place.getId()).orElseThrow();
        assertThat(after.getProgressPercentage()).isZero();
        assertThat(after.getCurrentChapter()).isNull();
        verify(emails).restPublished(eq(john), eq("colomba"), anyString(), eq("/books/colomba-fr-b1"), eq(true));
    }
}
