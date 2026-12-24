package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.dto.response.BookExamplesResponse;
import com.almonium.learning.book.dto.response.BookExamplesResponse.Edition;
import com.almonium.learning.book.dto.response.BookExamplesResponse.Example;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.BookRepository.ExampleEdition;
import com.almonium.learning.book.service.StudioClient.BookSentence;
import com.almonium.learning.rights.service.ReaderLocation;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.learning.rights.service.WorkRightsService;
import java.util.Collection;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class BookExampleServiceTest {
    private static final String RIVER = "0b7c1f0e-5a4b-4c7d-8e9f-0a1b2c3d4e5f";
    private static final String MONEY = "7a1d2c3b-4e5f-4a6b-8c7d-9e0f1a2b3c4d";

    private final StudioClient studio = mock(StudioClient.class);
    private final BookRepository books = mock(BookRepository.class);
    private final WorkRightsService workRights = mock(WorkRightsService.class);
    private BookExampleService service;

    @BeforeEach
    void setUp() {
        ReaderLocation location = mock(ReaderLocation.class);
        when(location.country()).thenReturn("DE");
        // Every work is readable from Germany unless a test hides it.
        when(workRights.readable(any(), any())).thenReturn(true);
        service = new BookExampleService(studio, books, new ReadingRights(workRights, location));
    }

    @Test
    void namesTheBookFromItsOwnRecordAndGroupsBySenseInStudiosOrder() {
        studioAnswers(
                "bank",
                sentence(MONEY, "emma-en-original", 7, true, 0.6),
                sentence(RIVER, "dubliners-en-original-b1", 3, true, 0.97),
                sentence(MONEY, "dubliners-en-original-b1", 9, true, 0.9));
        published(
                new ExampleEdition("emma-en-original", "emma", "Emma", "Jane Austen", CEFR.C1, "original"),
                new ExampleEdition(
                        "dubliners-en-original-b1", "dubliners", "Dubliners", "James Joyce", CEFR.B1, "adaptation"));

        // The word is asked as typed, trimmed.
        var answer = service.examplesFor(Language.EN, "  bank ");

        assertThat(answer.entry()).isEqualTo("bank");
        assertThat(answer.language()).isEqualTo(Language.EN);
        assertThat(answer.senses())
                .extracting(BookExamplesResponse.Sense::senseKey)
                .containsExactly(MONEY, RIVER);
        assertThat(answer.senses().get(1).examples())
                .containsExactly(new Example(
                        "We lay on the bank for some time without speaking.",
                        15,
                        19,
                        3,
                        new Edition("dubliners-en-original-b1", "Dubliners", "James Joyce", CEFR.B1, "adaptation")));
        assertThat(editionsOf(answer, 0)).containsExactly("dubliners-en-original-b1", "emma-en-original");
    }

    @Test
    void asksForEveryBookInOneQuery() {
        studioAnswers(
                "bank",
                sentence(RIVER, "emma-en-original", 1, true, 0.9),
                sentence(RIVER, "dubliners-en-original-b1", 2, true, 0.8),
                sentence(MONEY, "emma-en-original", 3, true, 0.7));
        published(new ExampleEdition("emma-en-original", "emma", "Emma", "Jane Austen", CEFR.C1, "original"));

        service.examplesFor(Language.EN, "bank");

        ArgumentCaptor<Collection<String>> asked = ArgumentCaptor.captor();
        verify(books, times(1)).findExampleEditionsByEditionSlugIn(asked.capture());
        assertThat(asked.getValue()).containsExactlyInAnyOrder("emma-en-original", "dubliners-en-original-b1");
    }

    @Test
    void leavesOutBooksThatAreNotPublishedOrNotReadableInTheReadersCountry() {
        studioAnswers(
                "bank",
                sentence(RIVER, "private-import-of-someone", 1, true, 0.99),
                sentence(RIVER, "ulysses-en-original", 2, true, 0.98),
                sentence(RIVER, "emma-en-original", 3, true, 0.5),
                sentence(MONEY, "ulysses-en-original", 4, true, 0.9));
        // The private import is not a published book, so the query does not return it.
        published(
                new ExampleEdition("ulysses-en-original", "ulysses", "Ulysses", "James Joyce", CEFR.C2, "original"),
                new ExampleEdition("emma-en-original", "emma", "Emma", "Jane Austen", CEFR.C1, "original"));
        when(workRights.readable("ulysses", "DE")).thenReturn(false);

        var answer = service.examplesFor(Language.EN, "bank");

        // The sense whose only sentence is in a hidden book is gone altogether.
        assertThat(answer.senses())
                .extracting(BookExamplesResponse.Sense::senseKey)
                .containsExactly(RIVER);
        assertThat(editionsOf(answer, 0)).containsExactly("emma-en-original");
        verify(workRights).readable("ulysses", "DE");
    }

    @Test
    void putsClearSentencesFirstThenEditionsThatAreNotTranslationsThenTheHigherScore() {
        studioAnswers(
                "Bank",
                sentence(RIVER, "unclear-original", 1, false, 0.99),
                sentence(RIVER, "machine", 1, true, 0.95),
                sentence(RIVER, "human", 1, true, 0.96),
                sentence(RIVER, "level", 1, true, 0.4),
                sentence(RIVER, "original", 1, true, 0.7));
        published(
                edition("unclear-original", "work-a", "original"),
                edition("machine", "work-b", "machine_translation"),
                edition("human", "work-c", "human_translation"),
                edition("level", "work-d", "adaptation"),
                edition("original", "work-e", "original"));

        var answer = service.examplesFor(Language.DE, "Bank");

        // Three a sense: the second translation and the sentence that is hard to follow do not fit.
        assertThat(editionsOf(answer, 0)).containsExactly("original", "level", "human");
    }

    @Test
    void keepsOneSentenceAWorkWithinASenseAndAtMostThree() {
        studioAnswers(
                "bank",
                sentence(RIVER, "emma-en-original", 1, true, 0.5),
                sentence(RIVER, "emma-en-original-b1", 2, true, 0.9),
                sentence(RIVER, "emma-en-original", 3, true, 0.8),
                sentence(RIVER, "persuasion-en-original", 4, true, 0.7),
                sentence(RIVER, "dubliners-en-original", 5, true, 0.6),
                sentence(RIVER, "ulysses-en-original", 6, true, 0.55),
                // The same work may still show another sense.
                sentence(MONEY, "emma-en-original", 7, true, 0.3));
        published(
                edition("emma-en-original", "emma", "original"),
                edition("emma-en-original-b1", "emma", "adaptation"),
                edition("persuasion-en-original", "persuasion", "original"),
                edition("dubliners-en-original", "dubliners", "original"),
                edition("ulysses-en-original", "ulysses", "original"));

        var answer = service.examplesFor(Language.EN, "bank");

        assertThat(editionsOf(answer, 0))
                .containsExactly("emma-en-original-b1", "persuasion-en-original", "dubliners-en-original");
        assertThat(answer.senses().get(0).examples())
                .extracting(Example::chapterSequence)
                .containsExactly(2, 4, 5);
        assertThat(editionsOf(answer, 1)).containsExactly("emma-en-original");
    }

    @Test
    void aStudioWithNothingToSayIsAnEmptyAnswerAndNoQuery() {
        // StudioClient turns a 404, a timeout, a 5xx and a malformed body into an empty list.
        when(studio.bookSentences(Language.EN, "bank")).thenReturn(List.of());

        var answer = service.examplesFor(Language.EN, "bank");

        assertThat(answer).isEqualTo(new BookExamplesResponse("bank", Language.EN, List.of()));
        verifyNoInteractions(books);
    }

    @Test
    void doesNotAskStudioAboutNothingOrAboutAPage() {
        assertThat(service.examplesFor(Language.EN, "   ").senses()).isEmpty();
        assertThat(service.examplesFor(Language.EN, "a".repeat(BookExampleService.LONGEST_ENTRY + 1))
                        .senses())
                .isEmpty();
        verify(studio, never()).bookSentences(any(), any());
    }

    @Test
    void publicDictionaryPrefersClearOriginalsAndOnlyUsesWorldwideEditions() {
        studioAnswers(
                "bank",
                sentence(RIVER, "blocked", 1, true, 1.0),
                sentence(RIVER, "level", 2, true, 0.95),
                sentence(RIVER, "original", 3, true, 0.65),
                sentence(RIVER, "other", 4, true, 0.7));
        when(books.findWorldwideExampleEditions(anyCollection(), org.mockito.ArgumentMatchers.eq(Language.EN)))
                .thenReturn(List.of(
                        edition("level", "work-a", "adaptation"),
                        edition("original", "work-a", "original"),
                        edition("other", "work-b", "adaptation")));
        var result = service.examplesForDictionary("en", "bank");
        assertThat(result)
                .singleElement()
                .satisfies(sense -> assertThat(sense.examples())
                        .extracting(example -> example.book().editionSlug())
                        .containsExactly("original", "other"));
        verifyNoInteractions(workRights);
    }

    @Test
    void noBookLanguageOrUnavailableEditionChecksLeaveThePageWithoutQuotes() {
        assertThat(service.examplesForDictionary("xyz", "bank")).isEmpty();
        verifyNoInteractions(studio);
        studioAnswers("bank", sentence(RIVER, "original", 3, true, 0.65));
        when(books.findWorldwideExampleEditions(anyCollection(), any()))
                .thenThrow(new org.springframework.dao.DataAccessResourceFailureException("offline"));
        assertThat(service.examplesForDictionary("en", "bank")).isEmpty();
    }

    private void studioAnswers(String word, BookSentence... sentences) {
        when(studio.bookSentences(any(), org.mockito.ArgumentMatchers.eq(word))).thenReturn(List.of(sentences));
    }

    private void published(ExampleEdition... editions) {
        when(books.findExampleEditionsByEditionSlugIn(anyCollection())).thenReturn(List.of(editions));
    }

    private static ExampleEdition edition(String editionSlug, String workSlug, String editionType) {
        return new ExampleEdition(editionSlug, workSlug, "Title", "Author", CEFR.B2, editionType);
    }

    private static BookSentence sentence(
            String senseKey, String editionSlug, int chapter, boolean clear, double score) {
        return new BookSentence(
                senseKey,
                editionSlug,
                chapter,
                "We lay on the bank for some time without speaking.",
                15,
                19,
                clear,
                score);
    }

    private static List<String> editionsOf(BookExamplesResponse answer, int sense) {
        return answer.senses().get(sense).examples().stream()
                .map(example -> example.book().editionSlug())
                .toList();
    }
}
