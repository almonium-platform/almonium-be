package com.almonium.learning.wanted.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.catalog.dto.response.TextSourceView;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.catalog.service.TextSources;
import com.almonium.learning.rights.model.RightsStatus;
import com.almonium.learning.wanted.dto.request.FactoryReservationRequest;
import com.almonium.learning.wanted.dto.request.ShelfReservationRequest;
import com.almonium.learning.wanted.dto.response.FactoryQueueRow;
import com.almonium.learning.wanted.model.entity.Preparation;
import com.almonium.learning.wanted.model.entity.Want;
import com.almonium.learning.wanted.model.enums.WantStatus;
import com.almonium.learning.wanted.repository.WantRepository;
import com.almonium.learning.wanted.repository.WantRepository.WantGroup;
import com.almonium.user.core.exception.ResourceConflictException;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FactoryServiceTest {
    WantRepository wants = mock(WantRepository.class);
    CatalogWorkRepository works = mock(CatalogWorkRepository.class);
    TextSources sources = mock(TextSources.class);
    BookRepository books = mock(BookRepository.class);
    PreparationService preparations = mock(PreparationService.class);
    FactoryService service = new FactoryService(
            wants,
            works,
            sources,
            books,
            preparations,
            Clock.fixed(Instant.parse("2026-10-11T00:00:00Z"), ZoneOffset.UTC));

    CatalogWork dracula = work("Dracula", "en");
    CatalogWork faust = work("Faust", "de");

    @BeforeEach
    void setUp() {
        when(works.findAllById(any())).thenReturn(List.of(dracula, faust));
        when(preparations.forWorks(any())).thenReturn(List.of());
        when(wants.findByCatalogWorkIdAndLanguageAndStatusIn(any(), any(), any()))
                .thenReturn(List.of());
    }

    @Test
    void aWaitingReadersChosenTextBeatsTheCataloguesDefault() {
        WantGroup draculaInEnglish = group(dracula, Language.EN, 3, "2026-10-01T00:00:00Z");
        when(wants.groups(List.of(WantStatus.OPEN))).thenReturn(List.of(draculaInEnglish));
        TextSourceView standard =
                source("en", RightsStatus.FREE, "https://standardebooks.org/ebooks/bram-stoker/dracula");
        TextSourceView gutenberg = source("en", RightsStatus.FREE, "https://www.gutenberg.org/ebooks/345");
        when(sources.forWork(dracula.getId())).thenReturn(List.of(standard, gutenberg));
        Want chooser = new Want();
        chooser.setSourceDownloadUrl(gutenberg.downloadUrl());
        when(wants.findByCatalogWorkIdAndLanguageAndStatusIn(dracula.getId(), Language.EN, WantStatus.STANDING))
                .thenReturn(List.of(new Want(), chooser));

        List<FactoryQueueRow> queue = service.queue();

        assertThat(queue.getFirst().source().downloadUrl()).isEqualTo(gutenberg.downloadUrl());
    }

    @Test
    void ranksOpenWantsByReadersAndOffersEachTheBestFreeText() {
        WantGroup draculaInUkrainian = group(dracula, Language.UK, 2, "2026-10-01T00:00:00Z");
        WantGroup faustInGerman = group(faust, Language.DE, 5, "2026-10-02T00:00:00Z");
        when(wants.groups(List.of(WantStatus.OPEN))).thenReturn(List.of(draculaInUkrainian, faustInGerman));
        when(sources.forWork(dracula.getId()))
                .thenReturn(List.of(
                        source("en", RightsStatus.FREE, "https://www.gutenberg.org/ebooks/345"),
                        source("uk", RightsStatus.UNKNOWN, "https://uk.wikisource.org/wiki/Dracula")));
        when(sources.forWork(faust.getId()))
                .thenReturn(List.of(
                        source("en", RightsStatus.FREE, "https://www.gutenberg.org/ebooks/14591"),
                        source("de", RightsStatus.FREE, "https://www.gutenberg.org/ebooks/2229")));

        List<FactoryQueueRow> queue = service.queue();

        assertThat(queue).extracting(FactoryQueueRow::title).containsExactly("Faust", "Dracula");
        // Faust wanted in German: the free German text, not the English translation that sorts first
        assertThat(queue.get(0).source().language()).isEqualTo("de");
        assertThat(queue.get(0).readers()).isEqualTo(5);
        // Dracula wanted in Ukrainian: no free Ukrainian text, so the original to translate from
        assertThat(queue.get(1).source().pageUrl()).isEqualTo("https://www.gutenberg.org/ebooks/345");
        assertThat(queue.get(1).workLanguage()).isEqualTo("en");
    }

    @Test
    void leavesOutWhatIsBeingPreparedAndWhatHasNoFreeText() {
        WantGroup draculaInEnglish = group(dracula, Language.EN, 1, "2026-10-01T00:00:00Z");
        WantGroup faustInGerman = group(faust, Language.DE, 1, "2026-10-01T00:00:00Z");
        when(wants.groups(List.of(WantStatus.OPEN))).thenReturn(List.of(draculaInEnglish, faustInGerman));
        Preparation preparing = new Preparation();
        preparing.setCatalogWork(dracula);
        preparing.setLanguage(Language.EN);
        when(preparations.forWorks(any())).thenReturn(List.of(preparing));
        when(sources.forWork(faust.getId()))
                .thenReturn(List.of(source("de", RightsStatus.PROTECTED, "https://www.gutenberg.org/ebooks/1")));

        List<FactoryQueueRow> queue = service.queue();

        assertThat(queue).extracting(FactoryQueueRow::title).containsExactly("Faust");
        assertThat(queue.get(0).source()).isNull();
    }

    @Test
    void aReservationMovesTheWantsToInProgressWithNobodyDeciding() {
        UUID sourceId = UUID.randomUUID();
        Preparation reserved = new Preparation();
        reserved.setId(UUID.randomUUID());
        when(preparations.reserve(dracula.getId(), Language.UK, sourceId)).thenReturn(reserved);
        Want want = new Want();
        want.setStatus(WantStatus.OPEN);
        when(wants.findByCatalogWorkIdAndLanguageAndStatusIn(dracula.getId(), Language.UK, WantStatus.STANDING))
                .thenReturn(List.of(want));

        var reservation = service.reserve(new FactoryReservationRequest(dracula.getId(), Language.UK, sourceId));

        assertThat(reservation.preparationId()).isEqualTo(reserved.getId());
        assertThat(want.getStatus()).isEqualTo(WantStatus.IN_PROGRESS);
        assertThat(want.getDecidedBy()).isNull();
        assertThat(want.getDecidedAt()).isEqualTo(Instant.parse("2026-10-11T00:00:00Z"));
    }

    @Test
    void aReservationNobodyWaitsOnIsRefused() {
        UUID sourceId = UUID.randomUUID();
        when(preparations.reserve(any(), any(), any())).thenReturn(new Preparation());
        when(wants.findByCatalogWorkIdAndLanguageAndStatusIn(any(), any(), any()))
                .thenReturn(List.of());

        assertThatThrownBy(() -> service.reserve(new FactoryReservationRequest(dracula.getId(), Language.UK, sourceId)))
                .isInstanceOf(ResourceConflictException.class);
    }

    @Test
    void aShelfReservationNamesTheOriginalsBestFreeTextAndTheOnesThatStandBy() {
        when(works.findById(dracula.getId())).thenReturn(Optional.of(dracula));
        TextSourceView german = translation(source("de", RightsStatus.FREE, "https://www.gutenberg.org/ebooks/9"));
        TextSourceView standard =
                source("en", RightsStatus.FREE, "https://standardebooks.org/ebooks/bram-stoker/dracula");
        TextSourceView protectedText = source("en", RightsStatus.PROTECTED, "https://www.gutenberg.org/ebooks/7");
        TextSourceView gutenberg = source("en", RightsStatus.FREE, "https://www.gutenberg.org/ebooks/345");
        when(sources.forWork(dracula.getId())).thenReturn(List.of(german, standard, protectedText, gutenberg));
        Preparation reserved = new Preparation();
        reserved.setId(UUID.randomUUID());
        when(preparations.reserve(dracula.getId(), Language.EN, standard.id())).thenReturn(reserved);

        var reservation = service.shelve(new ShelfReservationRequest(dracula.getId()));

        assertThat(reservation.preparationId()).isEqualTo(reserved.getId());
        assertThat(reservation.title()).isEqualTo("Dracula");

        // a work the catalogue lists by its English name is shelved under the one it was written under
        dracula.setOriginalTitle("Drakula");
        when(preparations.reserve(dracula.getId(), Language.EN, standard.id())).thenReturn(reserved);
        assertThat(service.shelve(new ShelfReservationRequest(dracula.getId())).title())
                .isEqualTo("Drakula");
        assertThat(reservation.language()).isEqualTo("en");
        assertThat(reservation.source().kind()).isEqualTo("gutenberg");
        assertThat(reservation.source().downloadUrl()).isEqualTo(standard.downloadUrl());
        assertThat(reservation.fallbacks())
                .extracting(fallback -> fallback.downloadUrl())
                .containsExactly(gutenberg.downloadUrl());
        // nobody was waiting: the wants are left for publication to settle
        verify(wants, never()).saveAll(any());
    }

    @Test
    void nothingIsReservedForTheShelfWithoutAFreeOriginalAYearOrWhenItIsThereAlready() {
        when(works.findById(dracula.getId())).thenReturn(Optional.of(dracula));
        when(works.findById(faust.getId())).thenReturn(Optional.of(faust));
        when(sources.forWork(dracula.getId()))
                .thenReturn(List.of(
                        translation(source("de", RightsStatus.FREE, "https://www.gutenberg.org/ebooks/9")),
                        source("en", RightsStatus.PROTECTED, "https://www.gutenberg.org/ebooks/7")));
        assertThatThrownBy(() -> service.shelve(new ShelfReservationRequest(dracula.getId())))
                .isInstanceOf(ResourceConflictException.class)
                .hasMessageContaining("No free text");

        when(sources.forWork(faust.getId()))
                .thenReturn(List.of(source("de", RightsStatus.FREE, "https://www.gutenberg.org/ebooks/2229")));
        faust.setWorkSlug("faust");
        Book shelved = new Book();
        shelved.setLanguage(Language.DE);
        when(books.findByWorkSlug("faust")).thenReturn(List.of(shelved));
        assertThatThrownBy(() -> service.shelve(new ShelfReservationRequest(faust.getId())))
                .isInstanceOf(ResourceConflictException.class)
                .hasMessageContaining("on the shelf already");

        faust.setPublicationYear(null);
        assertThatThrownBy(() -> service.shelve(new ShelfReservationRequest(faust.getId())))
                .isInstanceOf(ResourceConflictException.class)
                .hasMessageContaining("year of publication");
        verify(preparations, never()).reserve(any(), any(), any());
    }

    static TextSourceView translation(TextSourceView source) {
        return new TextSourceView(
                source.id(),
                source.kind(),
                source.language(),
                source.label(),
                true,
                source.translators(),
                source.edition(),
                source.pageUrl(),
                source.downloadUrl(),
                source.status(),
                source.freeFrom(),
                source.shape());
    }

    static CatalogWork work(String title, String language) {
        CatalogWork work = new CatalogWork();
        work.setId(UUID.randomUUID());
        work.setTitle(title);
        work.setAuthorDisplay("Author");
        work.setOriginalLanguage(language);
        work.setPublicationYear(1897);
        return work;
    }

    static WantGroup group(CatalogWork work, Language language, long readers, String since) {
        WantGroup group = mock(WantGroup.class);
        when(group.getCatalogWorkId()).thenReturn(work.getId());
        when(group.getLanguage()).thenReturn(language);
        when(group.getReaders()).thenReturn(readers);
        when(group.getFirstWantedAt()).thenReturn(Instant.parse(since));
        return group;
    }

    static TextSourceView source(String language, RightsStatus status, String pageUrl) {
        return new TextSourceView(
                UUID.randomUUID(),
                "GUTENBERG",
                language,
                "Label",
                false,
                List.of(),
                true,
                pageUrl,
                pageUrl + ".epub3.images",
                status,
                null,
                null);
    }
}
