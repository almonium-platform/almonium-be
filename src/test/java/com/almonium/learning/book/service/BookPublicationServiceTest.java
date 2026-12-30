package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.dto.request.BookPublicationRequest;
import com.almonium.learning.book.dto.request.BookWithdrawalRequest;
import com.almonium.learning.book.dto.response.BookWithdrawalResponse;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookOutline;
import com.almonium.learning.book.model.entity.BookSample;
import com.almonium.learning.book.model.entity.VocabularyProfile;
import com.almonium.learning.book.model.entity.VocabularyProfile.Coverage;
import com.almonium.learning.book.model.enums.EditionSpelling;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.rights.exception.ProductionBlockedException;
import com.almonium.learning.rights.service.ProductionGate;
import com.almonium.learning.rights.service.WorkRightsService;
import com.almonium.learning.wanted.service.WantService;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

@ExtendWith(MockitoExtension.class)
class BookPublicationServiceTest {
    private static final BookOutline OUTLINE = new BookOutline(List.of(List.of(0), List.of(1, 2)));

    @Mock
    BookRepository bookRepository;

    @Mock
    BookBylines bylines;

    @Mock
    TranslationOrderService translationOrderService;

    @Mock
    TranslationJobService translationJobService;

    @Mock
    EditionPurchaseService editionPurchaseService;

    @Mock
    LibrarySuggestionService librarySuggestionService;

    @Mock
    WantService wantService;

    @Mock
    RestRequestService restRequestService;

    @Mock
    ProductionGate productionGate;

    @Mock
    WorkRightsService workRightsService;

    @Mock
    ApplicationEventPublisher events;

    @InjectMocks
    BookPublicationService service;

    @Test
    void aTextThatArrivedUnjudgedKeepsAProvisionalLevelUntilAJudgedOneIsPublished() {
        Book shelved = new Book();
        when(bookRepository.findAnyByEditionSlug("dracula-en-original")).thenReturn(Optional.of(shelved));
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.publish(dracula(CEFR.C1, true));
        assertThat(shelved.isLevelProvisional()).isTrue();
        assertThat(shelved.getCefrLevel()).isEqualTo(CEFR.C1);

        // a processor that says nothing publishes a judged level, as every one did before
        service.publish(dracula(CEFR.B2, null));
        assertThat(shelved.isLevelProvisional()).isFalse();
        assertThat(shelved.getCefrLevel()).isEqualTo(CEFR.B2);
    }

    private static BookPublicationRequest dracula(CEFR level, Boolean provisional) {
        return new BookPublicationRequest(
                "dracula-en-original",
                "b".repeat(64),
                "dracula",
                "Dracula",
                "Bram Stoker",
                null,
                Language.EN,
                Language.EN,
                "original",
                null,
                null,
                null,
                1897,
                null,
                level,
                160000,
                null,
                null,
                null,
                null,
                null,
                null,
                provisional,
                null,
                null,
                null,
                null,
                null);
    }

    @Test
    void keepsTheWordCountsAndDropsThemWithTheTextTheyCounted() {
        VocabularyProfile counted =
                new VocabularyProfile(162000, 4800, 3600, 10.0, 3100, 6200, List.of(new Coverage(5000, 0.9724)));
        Book book = new Book();
        when(bookRepository.findAnyByEditionSlug("dracula-en-original")).thenReturn(Optional.of(book));
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.publish(counted(counted));
        assertThat(book.getVocabulary()).isEqualTo(counted);
        assertThat(book.getOutline()).isEqualTo(OUTLINE);

        // a level that had only its first chapter here is whole: what it was is handed on
        BookSample first = new BookSample(1, 21, 2);
        book.setSample(first);
        book.setWordCount(4100);
        service.publish(counted(counted));
        assertThat(book.getSample()).isNull();
        verify(restRequestService).settlePublished(book, first, 4100);

        // a changed text is published before its words are counted again
        service.publish(counted(null));
        assertThat(book.getVocabulary()).isNull();
    }

    @Test
    void keepsTheSpellingAndDropsItWhenTheProcessorStopsSayingIt() {
        Book book = new Book();
        when(bookRepository.findAnyByEditionSlug("dracula-en-original")).thenReturn(Optional.of(book));
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.publish(counted(null, EditionSpelling.MIXED));
        assertThat(book.getSpelling()).isEqualTo(EditionSpelling.MIXED);

        // a changed text is published before its spelling is counted again
        service.publish(counted(null, null));
        assertThat(book.getSpelling()).isNull();
    }

    @Test
    void saysTheSpellingWasUpdatedOnlyWhileTheProcessorSaysSo() {
        Book book = new Book();
        when(bookRepository.findAnyByEditionSlug("dracula-en-original")).thenReturn(Optional.of(book));
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.publish(counted(null, EditionSpelling.AMERICAN, true));
        assertThat(book.isSpellingUpdated()).isTrue();

        // an older processor, or a text put back as it was printed, says nothing
        service.publish(counted(null, EditionSpelling.BRITISH, null));
        assertThat(book.isSpellingUpdated()).isFalse();
    }

    private static BookPublicationRequest counted(VocabularyProfile vocabulary) {
        return counted(vocabulary, null);
    }

    private static BookPublicationRequest counted(VocabularyProfile vocabulary, EditionSpelling spelling) {
        return counted(vocabulary, spelling, null);
    }

    private static BookPublicationRequest counted(
            VocabularyProfile vocabulary, EditionSpelling spelling, Boolean spellingUpdated) {
        return new BookPublicationRequest(
                "dracula-en-original",
                "b".repeat(64),
                "dracula",
                "Dracula",
                "Bram Stoker",
                null,
                Language.EN,
                Language.EN,
                "original",
                null,
                null,
                null,
                1897,
                null,
                CEFR.C1,
                160000,
                null,
                null,
                null,
                null,
                null,
                null,
                false,
                vocabulary,
                spelling,
                spellingUpdated,
                OUTLINE,
                null);
    }

    @Test
    void storesTheProcessorProjectionWithoutInventedCatalogValues() {
        BookPublicationRequest request = new BookPublicationRequest(
                "frankenstein-en",
                "a".repeat(64),
                "frankenstein",
                "Frankenstein",
                "Mary Shelley",
                "A scientist creates life.",
                Language.EN,
                Language.EN,
                "original",
                "lightly modernised",
                null,
                null,
                1818,
                null,
                CEFR.C1,
                75000,
                null,
                null,
                null,
                null,
                null,
                null);
        when(bookRepository.findAnyByEditionSlug(request.editionSlug())).thenReturn(Optional.empty());
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.publish(request);

        ArgumentCaptor<Book> captor = ArgumentCaptor.forClass(Book.class);
        verify(bookRepository).save(captor.capture());
        verify(workRightsService).recompute("frankenstein");
        verify(events).publishEvent(new BookPublicationChanged(request.editionSlug(), false));
        verify(events).publishEvent(new AuthorFollows.NewOriginal(captor.getValue()));
        Book book = captor.getValue();
        assertThat(book.getSourceHash()).isEqualTo("a".repeat(64));
        assertThat(book.getPublicationYear()).isEqualTo(1818);
        assertThat(book.getDescription()).isEqualTo("A scientist creates life.");
        assertThat(book.getCefrLevel()).isEqualTo(CEFR.C1);
        assertThat(book.getLiteraryRegister()).isEqualTo("lightly modernised");
        assertThat(book.getCoverUrl()).isNull();
    }

    @Test
    void aWorkUnderCopyrightWhereBooksAreMadeIsNotPublishedAndNothingIsSaved() {
        BookPublicationRequest request = new BookPublicationRequest(
                "styles-en",
                "b".repeat(64),
                "the-mysterious-affair-at-styles",
                "The Mysterious Affair at Styles",
                "Agatha Christie",
                null,
                Language.EN,
                Language.EN,
                "original",
                null,
                null,
                null,
                1920,
                null,
                CEFR.C1,
                57000,
                null,
                null,
                null,
                null,
                null,
                null);
        doThrow(new ProductionBlockedException("Under copyright in UA and DE until the end of 2046."))
                .when(productionGate)
                .requirePublishable(
                        "the-mysterious-affair-at-styles", "The Mysterious Affair at Styles", "Agatha Christie", 1920);

        assertThatThrownBy(() -> service.publish(request)).isInstanceOf(ProductionBlockedException.class);
        verify(bookRepository, never()).save(any(Book.class));
        verify(workRightsService, never()).recompute(any());
        verify(events, never()).publishEvent(any(BookPublicationChanged.class));
    }

    @Test
    void publishingATranslationSettlesTheRequestsAndTheJob() {
        Book original = new Book();
        original.setId(UUID.randomUUID());
        original.setEditionSlug("effi-briest-de-original");
        when(bookRepository.findAnyByEditionSlug("effi-briest-uk-parallel")).thenReturn(Optional.empty());
        when(bookRepository.findByEditionSlug("effi-briest-de-original")).thenReturn(Optional.of(original));
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.publish(new BookPublicationRequest(
                "effi-briest-uk-parallel",
                "b".repeat(64),
                "effi-briest",
                "Effi Briest",
                "Theodor Fontane",
                "",
                Language.DE,
                Language.UK,
                "machine_translation",
                null,
                "effi-briest-de-original",
                "AI (contemporary neutral)",
                1895,
                null,
                CEFR.B2,
                80000,
                UUID.randomUUID(),
                null,
                null,
                null,
                null,
                null));

        ArgumentCaptor<Book> captor = ArgumentCaptor.forClass(Book.class);
        verify(translationOrderService).publishTranslation(captor.capture());
        verify(events, never()).publishEvent(any(AuthorFollows.NewOriginal.class));
        verify(translationJobService).settlePublished(captor.getValue());
        verify(editionPurchaseService).settlePublished(captor.getValue());
        assertThat(captor.getValue().getOriginalBook()).isEqualTo(original);
        verify(librarySuggestionService, never()).settlePublished(any(), any());
    }

    @Test
    void publishingAnIngestedSuggestionSettlesTheSuggestionGroup() {
        UUID suggestionId = UUID.randomUUID();
        when(bookRepository.findAnyByEditionSlug("der-schimmelreiter-de-original"))
                .thenReturn(Optional.empty());
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.publish(new BookPublicationRequest(
                "der-schimmelreiter-de-original",
                "c".repeat(64),
                "der-schimmelreiter",
                "Der Schimmelreiter",
                "Theodor Storm",
                "",
                Language.DE,
                Language.DE,
                "original",
                null,
                null,
                null,
                1888,
                null,
                CEFR.B2,
                41000,
                UUID.randomUUID(),
                suggestionId,
                null,
                null,
                null,
                null));

        verify(librarySuggestionService).settlePublished(eq(suggestionId), any(Book.class));
        verify(translationOrderService, never()).publishTranslation(any());
    }

    @Test
    void withdrawalStopsServingTheBookButKeepsTheRowReadersReferTo() {
        Book book = new Book();
        book.setEditionSlug("frankenstein-en");
        when(bookRepository.findAnyByEditionSlug("frankenstein-en")).thenReturn(Optional.of(book));
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));

        BookWithdrawalResponse response = service.withdraw(new BookWithdrawalRequest("frankenstein-en"));

        assertThat(response.withdrawn()).isTrue();
        assertThat(book.getWithdrawnAt()).isNotNull();
        verify(bookRepository).save(book);
        verify(events).publishEvent(new BookPublicationChanged("frankenstein-en", true));
    }

    @Test
    void withdrawalIsRefusedWhilePublishedTranslationsPointAtTheBook() {
        Book book = new Book();
        book.setEditionSlug("frankenstein-en");
        when(bookRepository.findAnyByEditionSlug("frankenstein-en")).thenReturn(Optional.of(book));
        when(bookRepository.countTranslationsOf(book.getId())).thenReturn(1L);

        assertThatThrownBy(() -> service.withdraw(new BookWithdrawalRequest("frankenstein-en")))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("translation");
        assertThat(book.getWithdrawnAt()).isNull();
    }

    @Test
    void withdrawingTwiceReportsNothingLeftToDoSoARetriedTakedownCanFinish() {
        Book book = new Book();
        book.setEditionSlug("frankenstein-en");
        book.setWithdrawnAt(Instant.now());
        when(bookRepository.findAnyByEditionSlug("frankenstein-en")).thenReturn(Optional.of(book));

        BookWithdrawalResponse response = service.withdraw(new BookWithdrawalRequest("frankenstein-en"));

        assertThat(response.withdrawn()).isFalse();
        verify(bookRepository, never()).save(any(Book.class));
    }

    @Test
    void withdrawingAnEditionWeNeverPublishedIsNotAnError() {
        when(bookRepository.findAnyByEditionSlug("unknown-en")).thenReturn(Optional.empty());

        BookWithdrawalResponse response = service.withdraw(new BookWithdrawalRequest("unknown-en"));

        assertThat(response.withdrawn()).isFalse();
        assertThat(response.bookId()).isNull();
    }

    @Test
    void publishingAgainRevivesAWithdrawnBookInsteadOfDuplicatingIt() {
        Book withdrawn = new Book();
        withdrawn.setEditionSlug("frankenstein-en");
        withdrawn.setWithdrawnAt(Instant.now());
        BookPublicationRequest request = new BookPublicationRequest(
                "frankenstein-en",
                "a".repeat(64),
                "frankenstein",
                "Frankenstein",
                "Mary Shelley",
                "A scientist creates life.",
                Language.EN,
                Language.EN,
                "original",
                null,
                null,
                null,
                1818,
                null,
                CEFR.C1,
                75000,
                null,
                null,
                null,
                null,
                null,
                null);
        when(bookRepository.findAnyByEditionSlug("frankenstein-en")).thenReturn(Optional.of(withdrawn));
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.publish(request);
        verify(bookRepository).updateAdaptationFloor("frankenstein", request.adaptsTo());
        verify(events, never()).publishEvent(any(AuthorFollows.NewOriginal.class));

        ArgumentCaptor<Book> captor = ArgumentCaptor.forClass(Book.class);
        verify(bookRepository).save(captor.capture());
        assertThat(captor.getValue()).isSameAs(withdrawn);
        assertThat(captor.getValue().getWithdrawnAt()).isNull();
    }
}
