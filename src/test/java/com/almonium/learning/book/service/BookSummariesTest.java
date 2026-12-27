package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookOutline;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.rights.exception.UnavailableInCountryException;
import com.almonium.learning.rights.service.ReaderLocation;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.learning.rights.service.WorkRightsService;
import jakarta.persistence.EntityNotFoundException;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.json.JsonMapper;

class BookSummariesTest {
    private final BookRepository books = mock(BookRepository.class);
    private final WorkRightsService rights = mock(WorkRightsService.class);
    private final Book carol = new Book();
    private BookSummaries summaries;
    private final StudioClient studio = mock(StudioClient.class);

    @BeforeEach
    void setUp() throws Exception {
        ReaderLocation location = mock(ReaderLocation.class);
        when(location.country()).thenReturn("DE");
        summaries = new BookSummaries(new JsonMapper(), books, new ReadingRights(rights, location), studio);
        carol.setLanguage(Language.EN);
        carol.setEditionSlug("a-christmas-carol-en-original");
        carol.setWorkSlug("a-christmas-carol");
        carol.setSourceHash("8557960c8d5e62e23ebfeedacad8ad0a4ebf8d056c1ad37210b2a528c2a2d6cb");
        carol.setChapterCount(6);
        when(books.findByEditionSlug(carol.getEditionSlug())).thenReturn(Optional.of(carol));
        when(books.findByEditionSlugIn(anyList())).thenReturn(List.of(carol));
    }

    @Test
    void skipsFrontMatterAndUsesThePublishedSequences() {
        when(rights.readable(carol.getWorkSlug(), "DE")).thenReturn(true);
        assertThat(summaries.titles()).extracting(BookSummaries.Title::workSlug).containsExactly(carol.getWorkSlug());
        var summary = summaries.read(carol.getWorkSlug(), null);
        assertThat(summary.nutshell()).contains("Scrooge");
        assertThat(summary.chapters())
                .extracting(BookSummaries.Chapter::sequence)
                .containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    void countryRestrictionHidesTheListingAndBlocksTheContent() {
        assertThat(summaries.titles()).isEmpty();
        assertThatThrownBy(() -> summaries.read(carol.getWorkSlug(), null))
                .isInstanceOf(UnavailableInCountryException.class);
    }

    @Test
    void withdrawnUnknownAndChangedEditionsHaveNoSummary() {
        assertThat(summaries.exists("the-great-gatsby", null)).isFalse();
        assertThat(summaries.exists("unknown", null)).isFalse();
        carol.setChapterCount(7);
        assertThat(summaries.exists(carol.getWorkSlug(), null)).isFalse();
        carol.setChapterCount(6);
        // the guide's count is of pieces, whatever number of chapters they make up
        carol.setChapterCount(5);
        carol.setOutline(new BookOutline(List.of(List.of(0), List.of(1), List.of(2, 3), List.of(4), List.of(5))));
        assertThat(summaries.exists(carol.getWorkSlug(), null)).isTrue();
        carol.setSourceHash("changed");
        assertThat(summaries.titles()).isEmpty();
        assertThatThrownBy(() -> summaries.read(carol.getWorkSlug(), null)).isInstanceOf(EntityNotFoundException.class);
    }

    @Test
    void readsApprovedGuidesOnlyAfterRightsAndRechecksTheEdition() {
        String slug = "study";
        carol.setWorkSlug(slug);
        carol.setEditionSlug("study-original");
        when(books.findByEditionSlug(carol.getEditionSlug())).thenReturn(Optional.of(carol));
        var page = new BookSummaries.Copy(
                slug,
                carol.getEditionSlug(),
                carol.getSourceHash(),
                6,
                "Short",
                List.of(new BookSummaries.Chapter(0, "Arrival", "The journey starts.")),
                "fr",
                "Quick",
                "Detailed",
                "Ending",
                List.of(new BookSummaries.Note("Name", "Visitor")),
                List.of(),
                null);
        when(studio.summaryIndex()).thenReturn(List.of(page));
        assertThat(summaries.exists(slug, null)).isTrue();
        assertThatThrownBy(() -> summaries.read(slug, null)).isInstanceOf(UnavailableInCountryException.class);
        verify(studio, never()).summary(slug, null);
        when(rights.readable(slug, "DE")).thenReturn(true);
        when(studio.summary(slug, null)).thenReturn(Optional.of(page));
        assertThat(summaries.read(slug, null).quick()).isEqualTo("Quick");
        assertThat(summaries.read(slug, null).chapters().getFirst().sequence()).isZero();
        verify(studio).summaryIndex();
        when(studio.summary(slug, null)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> summaries.read(slug, null)).isInstanceOf(EntityNotFoundException.class);
        carol.setChapterCount(7);
        assertThat(summaries.exists(slug, null)).isFalse();
    }

    @Test
    void aStudioThatDoesNotAnswerLeavesTheGuidesItListedLast() {
        String slug = "study";
        carol.setWorkSlug(slug);
        carol.setEditionSlug("study-original");
        when(books.findByEditionSlug(carol.getEditionSlug())).thenReturn(Optional.of(carol));
        var page = new BookSummaries.Copy(
                slug,
                carol.getEditionSlug(),
                carol.getSourceHash(),
                6,
                "Short",
                List.of(),
                "fr",
                "Quick",
                "Detailed",
                "Ending",
                List.of(),
                List.of(),
                null);
        when(studio.summaryIndex()).thenReturn(List.of(page)).thenThrow(new ResourceAccessException("Read timed out"));
        assertThat(summaries.exists(slug, null)).isTrue();
        ReflectionTestUtils.setField(summaries, "refreshAt", Instant.MIN);
        assertThat(summaries.exists(slug, null)).isTrue();
        assertThat(summaries.publishedIndex()).containsExactly(page);
        verify(studio, times(2)).summaryIndex();
    }

    @Test
    void anUnavailableFirstIndexIsDistinctFromAnEmptyListOfPublishedGuides() {
        when(studio.summaryIndex())
                .thenThrow(new ResourceAccessException("Read timed out"))
                .thenReturn(List.of());
        assertThat(summaries.hasSummary(carol)).isTrue();
        assertThatThrownBy(summaries::publishedIndex)
                .isInstanceOfSatisfying(
                        ResponseStatusException.class,
                        error -> assertThat(error.getStatusCode().value()).isEqualTo(503));
        ReflectionTestUtils.setField(summaries, "refreshAt", Instant.MIN);
        assertThat(summaries.publishedIndex()).isEmpty();
        assertThat(summaries.hasSummary(carol)).isTrue();
        verify(studio, times(2)).summaryIndex();
    }

    @Test
    void aTranslationHasTheGuideInItsLanguageBesideTheOriginals() {
        String slug = "study";
        carol.setWorkSlug(slug);
        carol.setEditionSlug("study-original");
        Book french = new Book();
        french.setWorkSlug(slug);
        french.setEditionSlug("study-fr");
        french.setTitle("Étude");
        french.setLanguage(Language.FR);
        french.setSourceHash("fr-hash");
        french.setChapterCount(6);
        when(books.findByEditionSlug(carol.getEditionSlug())).thenReturn(Optional.of(carol));
        when(books.findByEditionSlug(french.getEditionSlug())).thenReturn(Optional.of(french));
        when(books.findByEditionSlugIn(anyList())).thenReturn(List.of(carol, french));
        var rendering = copy(slug, french, "fr", "Bref", null);
        var page = copy(slug, carol, "en", "Short", List.of(rendering));
        when(studio.summaryIndex()).thenReturn(List.of(page));
        when(rights.readable(slug, "DE")).thenReturn(true);
        when(studio.summary(slug, null)).thenReturn(Optional.of(page));
        when(studio.summary(slug, "fr")).thenReturn(Optional.of(rendering));

        assertThat(summaries.titles().getFirst().translations()).containsExactly("fr");
        assertThat(summaries.titles().getFirst().language()).isEqualTo("en");
        assertThat(summaries.path(carol)).contains("/summaries/study");
        assertThat(summaries.path(french)).contains("/summaries/study/fr");
        var original = summaries.read(slug, null);
        assertThat(original.book().translations()).containsExactly("fr");
        assertThat(original.original()).isEqualTo("en");
        var translated = summaries.read(slug, "FR");
        assertThat(translated.nutshell()).isEqualTo("Bref");
        assertThat(translated.book().editionSlug()).isEqualTo("study-fr");
        assertThat(translated.book().title()).isEqualTo("Étude");
        assertThat(translated.language()).isEqualTo("fr");
        assertThat(translated.original()).isEqualTo("en");
        assertThat(summaries.exists(slug, "fr")).isTrue();
        assertThat(summaries.exists(slug, "de")).isFalse();
        assertThatThrownBy(() -> summaries.read(slug, "de")).isInstanceOf(EntityNotFoundException.class);

        // the translated edition changed since its guide was approved
        french.setChapterCount(7);
        assertThat(summaries.exists(slug, "fr")).isFalse();
        assertThat(summaries.path(french)).isEmpty();
        assertThat(summaries.read(slug, null).book().translations()).isEmpty();
        french.setChapterCount(6);

        // without the original's guide there is no translated one
        carol.setSourceHash("changed");
        assertThat(summaries.exists(slug, "fr")).isFalse();
        assertThat(summaries.path(french)).isEmpty();
    }

    @Test
    void anAdaptedLevelOffersTheGuideOfItsBookInItsLanguage() {
        String slug = "study";
        carol.setWorkSlug(slug);
        carol.setEditionSlug("study-original");
        Book french = edition(slug, "study-fr", Language.FR);
        Book adapted = edition(slug, "study-original-b1", Language.EN);
        Book german = edition(slug, "study-de", Language.DE);
        when(books.findByEditionSlug(carol.getEditionSlug())).thenReturn(Optional.of(carol));
        when(books.findByEditionSlug(french.getEditionSlug())).thenReturn(Optional.of(french));
        when(studio.summaryIndex())
                .thenReturn(List.of(copy(slug, carol, "en", "Short", List.of(copy(slug, french, "fr", "Bref", null)))));

        assertThat(summaries.pathBeside(carol)).contains("/summaries/study");
        assertThat(summaries.pathBeside(french)).contains("/summaries/study/fr");
        assertThat(summaries.pathBeside(adapted)).contains("/summaries/study");
        assertThat(summaries.pathBeside(edition(slug, "study-fr-b1", Language.FR)))
                .contains("/summaries/study/fr");
        // no guide in the reader's language, and none for a work nobody summed up
        assertThat(summaries.pathBeside(german)).isEmpty();
        assertThat(summaries.pathBeside(edition("other", "other-en", Language.EN)))
                .isEmpty();
        // the sitemap lists a guide under its own edition only
        assertThat(summaries.path(adapted)).isEmpty();

        carol.setSourceHash("changed");
        assertThat(summaries.pathBeside(adapted)).isEmpty();
    }

    @Test
    void namesTheLevelsAChapterCanBeReadAtAfterTheOriginal() {
        carol.setCefrLevel(CEFR.C1);
        Book b1 = level("carol-b1", CEFR.B1);
        Book b2 = level("carol-b2", CEFR.B2);
        Book cutOtherwise = level("carol-a2", CEFR.A2);
        cutOtherwise.setChapterCount(5);
        Book german = level("carol-de-b1", CEFR.B1);
        german.setLanguage(Language.DE);
        Book translation = level("carol-en-other", CEFR.B2);
        translation.setEditionType("machine_translation");
        when(rights.readable(carol.getWorkSlug(), "DE")).thenReturn(true);
        when(books.findByWorkSlug(carol.getWorkSlug()))
                .thenReturn(List.of(b1, carol, cutOtherwise, german, translation, b2));

        assertThat(summaries.read(carol.getWorkSlug(), null).editions())
                .containsExactly(
                        new BookSummaries.Edition(carol.getEditionSlug(), CEFR.C1),
                        new BookSummaries.Edition("carol-b2", CEFR.B2),
                        new BookSummaries.Edition("carol-b1", CEFR.B1));
    }

    private Book level(String editionSlug, CEFR level) {
        Book book = edition(carol.getWorkSlug(), editionSlug, Language.EN);
        book.setEditionType("adaptation");
        book.setCefrLevel(level);
        return book;
    }

    private static Book edition(String workSlug, String editionSlug, Language language) {
        Book book = new Book();
        book.setWorkSlug(workSlug);
        book.setEditionSlug(editionSlug);
        book.setLanguage(language);
        book.setSourceHash(editionSlug + "-hash");
        book.setChapterCount(6);
        return book;
    }

    private static BookSummaries.Copy copy(
            String slug, Book book, String language, String nutshell, List<BookSummaries.Copy> translations) {
        return new BookSummaries.Copy(
                slug,
                book.getEditionSlug(),
                book.getSourceHash(),
                book.getChapterCount(),
                nutshell,
                List.of(new BookSummaries.Chapter(0, "Arrival", "The journey starts.")),
                language,
                "Quick",
                "Detailed",
                "Ending",
                List.of(),
                List.of(),
                translations);
    }
}
