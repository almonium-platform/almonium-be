package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.BookRepository.Byline;
import com.almonium.learning.catalog.model.CatalogAuthor;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.catalog.service.WikidataCatalogSource;
import com.almonium.learning.catalog.service.WikidataCatalogSource.AuthorLanguage;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class BookBylinesTest {
    private final BookRepository books = mock(BookRepository.class);
    private final CatalogWorkRepository catalog = mock(CatalogWorkRepository.class);
    private final WikidataCatalogSource source = mock(WikidataCatalogSource.class);
    private final BookBylines bylines =
            new BookBylines(books, new LibraryDirectory(books, null, catalog, null), source);

    @Test
    void editionLanguageChoosesTheCreditEvenWithALatinTitle() {
        assertThat(credit("intermezzo", Language.UK, "Mykhailo Kotsiubynskyi")).isEqualTo("Михайло Коцюбинський");
        assertThat(credit("intermezzo", Language.EN, "Mykhailo Kotsiubynskyi")).isEqualTo("Mykhailo Kotsiubynskyi");
        assertThat(credit("alices-adventures-in-wonderland", Language.UK, "Lewis Carroll"))
                .isEqualTo("Льюїс Керрол");
        assertThat(credit("alices-adventures-in-wonderland", Language.FR, "Lewis Carroll"))
                .isEqualTo("Lewis Carroll");
        assertThat(credit("a-pal-utcai-fiuk", Language.HU, "Ferenc Molnár")).isEqualTo("Molnár Ferenc");
        assertThat(credit("kaminnyy-khrest", Language.UK, "В. Стефаник")).isEqualTo("В. Стефаник");
        assertThat(credit("namesake", Language.UK, "Vasyl Stefanyk")).isEqualTo("Vasyl Stefanyk");
        verifyNoInteractions(source);
    }

    @Test
    void aNewAuthorIsLookedUpOnceAcrossLevelsAndTheCreditSurvivesRepublication() {
        CatalogWork work = new CatalogWork();
        work.setWorkSlug("story");
        work.setAuthors(List.of(new CatalogAuthor("Writer", "Q123", null, null, false, null)));
        when(catalog.findByWorkSlugIn(Set.of("story"))).thenReturn(List.of(work));
        var original = new Byline(UUID.randomUUID(), "story", Language.JA, Language.JA, "Writer");
        var level = new Byline(UUID.randomUUID(), "story", Language.JA, Language.JA, "Writer");
        var translation = new Byline(UUID.randomUUID(), "story", Language.DE, Language.JA, "Schriftsteller");
        var copied = new Byline(UUID.randomUUID(), "story", Language.DE, Language.JA, "作家");
        when(books.findAllBy()).thenReturn(List.of(original, level, translation, copied));
        var ja = new AuthorLanguage("Q123", "ja");
        var de = new AuthorLanguage("Q123", "de");
        when(source.authorNames(anyList())).thenReturn(Map.of(ja, "作家", de, "Schriftsteller"));
        bylines.refresh();
        for (Byline row : List.of(original, level)) {
            verify(books).replaceAuthor(row.id(), "story", Language.JA, "Writer", "作家");
        }
        verify(books, never()).replaceAuthor(eq(translation.id()), any(), any(), any(), any());
        assertThat(credit("story", Language.JA, "Writer")).isEqualTo("作家");
        assertThat(credit("story", Language.DE, "Schriftsteller")).isEqualTo("Schriftsteller");
        verify(books).replaceAuthor(copied.id(), "story", Language.DE, "作家", "Schriftsteller");
        verify(source).authorNames(argThat(keys -> keys.size() == 2 && keys.containsAll(List.of(ja, de))));
        verifyNoMoreInteractions(source);
    }

    @Test
    void missingLabelsKeepTheEditionCreditAndAreNotRequestedOnEveryPass() {
        var row = new Byline(UUID.randomUUID(), "intermezzo", Language.JA, Language.UK, "Михайло Коцюбинський");
        when(books.findAllBy()).thenReturn(List.of(row));
        bylines.refresh();
        bylines.refresh();
        verify(source).authorNames(List.of(new AuthorLanguage("Q2347996", "ja")));
        verify(books, never()).replaceAuthor(any(), any(), any(), any(), any());
    }

    private String credit(String slug, Language language, String author) {
        Book edition = new Book();
        edition.setWorkSlug(slug);
        edition.setLanguage(language);
        edition.setAuthor(author);
        bylines.localize(edition);
        return edition.getAuthor();
    }
}
