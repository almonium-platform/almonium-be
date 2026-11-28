package com.almonium.learning.wanted.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.catalog.dto.response.CatalogHit;
import com.almonium.learning.catalog.dto.response.CatalogHit.CatalogState;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.catalog.service.CatalogSearchService;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.learning.wanted.dto.response.WorkPage;
import com.almonium.learning.wanted.model.entity.Preparation;
import com.almonium.learning.wanted.model.enums.WantStatus;
import com.almonium.learning.wanted.repository.WantRepository;
import com.almonium.learning.wanted.repository.WantRepository.WantGroup;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkPageServiceTest {
    CatalogSearchService catalog = mock(CatalogSearchService.class);
    CatalogWorkRepository works = mock(CatalogWorkRepository.class);
    BookRepository books = mock(BookRepository.class);
    WantRepository wants = mock(WantRepository.class);
    PreparationService preparations = mock(PreparationService.class);
    LiveBookService live = mock(LiveBookService.class);
    ReadingRights readingRights = mock(ReadingRights.class);
    WorkPageService service = new WorkPageService(catalog, works, books, wants, preparations, live, readingRights);

    UUID id = UUID.randomUUID();
    CatalogWork work = new CatalogWork();

    @BeforeEach
    void theHound() {
        work.setId(id);
        work.setTitle("The Hound of the Baskervilles");
        work.setAuthorDisplay("Arthur Conan Doyle");
        work.setPublicationYear(1902);
        when(works.findById(id)).thenReturn(Optional.of(work));
        when(readingRights.mayRead(any())).thenReturn(true);
        when(preparations.find(any(), any())).thenReturn(Optional.empty());
    }

    void answers(CatalogState state) {
        when(catalog.work(any(), any()))
                .thenReturn(new CatalogHit(
                        id,
                        work.getTitle(),
                        null,
                        "en",
                        work.getAuthorDisplay(),
                        1902,
                        state,
                        work.getWorkSlug(),
                        null,
                        null,
                        false,
                        "DE",
                        null,
                        List.of(),
                        null));
    }

    static WantGroup group(UUID workId, Language language, long readers) {
        WantGroup group = mock(WantGroup.class);
        when(group.getCatalogWorkId()).thenReturn(workId);
        when(group.getLanguage()).thenReturn(language);
        when(group.getReaders()).thenReturn(readers);
        when(group.getFirstWantedAt()).thenReturn(Instant.EPOCH);
        return group;
    }

    static Book book(String workSlug, String editionSlug, String author, Book original) {
        Book book = new Book();
        book.setWorkSlug(workSlug);
        book.setEditionSlug(editionSlug);
        book.setTitle(workSlug);
        book.setAuthor(author);
        book.setOriginalBook(original);
        book.setLanguage(Language.EN);
        return book;
    }

    @Test
    void aWantableWorkSaysItsPlaceInTheQueueAndWhatTheShelfHasByTheSameAuthor() {
        answers(CatalogState.WANTABLE);
        when(live.openable(work)).thenReturn(true);
        // the mocks are made before they are handed to a stubbing
        List<WantGroup> open = List.of(group(UUID.randomUUID(), Language.EN, 9), group(id, Language.EN, 4));
        when(wants.groups(List.of(WantStatus.OPEN))).thenReturn(open);
        Book holmes = book("sherlock-holmes", "sherlock-holmes-en", "Arthur Conan Doyle", null);
        Book holmesInUkrainian = book("sherlock-holmes", "sherlock-holmes-uk", "Артур Конан Doyle", holmes);
        Book hidden = book("the-lost-world", "the-lost-world-en", "Arthur Conan Doyle", null);
        when(books.findByAuthorContainingIgnoreCaseOrderByTitleAsc("Doyle"))
                .thenReturn(List.of(holmesInUkrainian, holmes, hidden));
        when(readingRights.mayRead("the-lost-world")).thenReturn(false);

        WorkPage page = service.page(id, Language.EN);

        assertThat(page.rank()).isEqualTo(2);
        assertThat(page.openable()).isTrue();
        assertThat(page.beingPrepared()).isFalse();
        assertThat(page.editionSlug()).isNull();
        // one tile a work, the original, and never a book this reader's country cannot open
        assertThat(page.meanwhile()).extracting(WorkPage.ShelfBook::editionSlug).containsExactly("sherlock-holmes-en");
    }

    @Test
    void aWorkBeingPreparedTheSlowWaySaysSoAndABookArrivingLiveDoesNot() {
        answers(CatalogState.WANTABLE);
        when(wants.groups(any())).thenReturn(List.of());
        Preparation slow = mock(Preparation.class);
        when(slow.getPhase()).thenReturn("ingesting");
        when(slow.getReporter()).thenReturn(PreparationService.REPORTER_FACTORY);
        when(slow.getProgress()).thenReturn(2);
        when(preparations.find(id, Language.EN)).thenReturn(Optional.of(slow));

        WorkPage page = service.page(id, Language.EN);
        assertThat(page.beingPrepared()).isTrue();
        assertThat(page.stagesDone()).isEqualTo(2);

        when(slow.getReporter()).thenReturn(PreparationService.REPORTER_LIVE);
        assertThat(service.page(id, Language.EN).beingPrepared()).isFalse();
    }

    @Test
    void aWorkOnTheShelfNamesTheEditionToOpenAndAnUndatedOneSaysItsYearIsUnknown() {
        work.setWorkSlug("the-hound");
        answers(CatalogState.ON_SHELF);
        Book original = book("the-hound", "the-hound-en", "Arthur Conan Doyle", null);
        Book german = book("the-hound", "the-hound-de", "Arthur Conan Doyle", original);
        german.setLanguage(Language.DE);
        when(books.findByWorkSlug("the-hound")).thenReturn(List.of(original, german));

        assertThat(service.page(id, Language.DE).editionSlug()).isEqualTo("the-hound-de");
        assertThat(service.page(id, null).rank()).isNull();

        work.setPublicationYear(null);
        answers(CatalogState.WANTABLE);
        assertThat(service.page(id, Language.EN).yearUnknown()).isTrue();
    }
}
