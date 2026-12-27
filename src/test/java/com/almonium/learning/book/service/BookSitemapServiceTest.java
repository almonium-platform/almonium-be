package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.config.properties.AppProperties;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.BookTextCopyStore;
import com.almonium.learning.catalog.repository.CatalogStore;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.rights.service.WorkRightsService;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.ResourceAccessException;

/** The public pages, each book and every chapter it has, on the app domain. */
@ExtendWith(MockitoExtension.class)
class BookSitemapServiceTest {
    @Mock
    BookRepository bookRepository;

    @Mock
    PublishedBookContentService content;

    @Mock
    BookSummaries summaries;

    @Mock
    BookTextCopyStore textCopies;

    BookSitemapService service;

    @BeforeEach
    void setUp() {
        AppProperties properties = new AppProperties();
        properties.setWebDomain("https://almonium.com");
        service = new BookSitemapService(
                bookRepository,
                content,
                properties,
                mock(WorkRightsService.class),
                summaries,
                textCopies,
                new LibraryDirectory(
                        bookRepository, null, mock(CatalogWorkRepository.class), mock(CatalogStore.class)));
    }

    @Test
    void listsPublicPagesBooksAndEveryChapterByItsProcessorSequence() {
        when(bookRepository.findAll()).thenReturn(List.of(book("the-hobbit-en"), book("alice-en")));
        when(content.chapterSequences())
                .thenReturn(
                        Map.of("the-hobbit-en", List.of(12, 11), "alice-en", List.of(1), "unlisted-en", List.of(1)));

        String xml = service.sitemap();

        assertThat(xml)
                .startsWith("<?xml version=\"1.0\" encoding=\"UTF-8\"?>")
                .contains("<loc>https://almonium.com/</loc>")
                .contains("<loc>https://almonium.com/pricing</loc>")
                .contains("<loc>https://almonium.com/books/the-hobbit-en/11</loc>")
                .contains("<loc>https://almonium.com/books/the-hobbit-en/12</loc>")
                .contains("<loc>https://almonium.com/books/alice-en/1</loc>")
                .doesNotContain("/books/the-hobbit-en/1<")
                .doesNotContain("unlisted-en")
                .endsWith("</urlset>\n");
        assertThat(xml.indexOf("/books/alice-en<")).isLessThan(xml.indexOf("/books/the-hobbit-en<"));
        assertThat(xml.indexOf("/the-hobbit-en/11<")).isLessThan(xml.indexOf("/the-hobbit-en/12<"));
    }

    @Test
    void cutsALongShelfIntoFilesAndKeepsABookWithItsChapters() {
        when(bookRepository.findAll()).thenReturn(List.of(book("alice-en"), book("emma-en"), book("faust-de")));
        when(content.chapterSequences())
                .thenReturn(Map.of("alice-en", List.of(1, 2), "emma-en", List.of(1, 2, 3), "faust-de", List.of(1)));
        // the seven public pages and Alice's three addresses fill the first file; Emma's four would not fit
        service.setUrlsPerFile(10);

        assertThat(service.files()).isEqualTo(2);
        assertThat(service.sitemap())
                .contains("<loc>https://almonium.com/pricing</loc>", "/books/alice-en/2<")
                .doesNotContain("emma-en")
                .endsWith("</urlset>\n");
        assertThat(service.file(2))
                .hasValueSatisfying(file -> assertThat(file)
                        .startsWith("<?xml version=\"1.0\" encoding=\"UTF-8\"?>")
                        .contains("/books/emma-en<", "/books/emma-en/3<", "/books/faust-de/1<")
                        .doesNotContain("/pricing<", "alice-en"));
        assertThat(service.file(1)).contains(service.sitemap());
        assertThat(service.file(3)).isEmpty();
        assertThat(service.file(0)).isEmpty();
    }

    @Test
    void aShelfThatFitsIsOneFile() {
        when(bookRepository.findAll()).thenReturn(List.of(book("alice-en")));
        when(content.chapterSequences()).thenReturn(Map.of("alice-en", List.of(1)));

        assertThat(service.files()).isEqualTo(1);
        assertThat(service.file(2)).isEmpty();
    }

    @Test
    void servesTheBuiltDocumentWithoutAskingTheProcessorAgainUntilARefresh() {
        when(bookRepository.findAll()).thenReturn(List.of(book("alice-en")));
        when(content.chapterSequences())
                .thenReturn(Map.of("alice-en", List.of(1)))
                .thenReturn(Map.of("alice-en", List.of(1, 2)));

        assertThat(service.sitemap()).doesNotContain("/alice-en/2<");
        assertThat(service.sitemap()).doesNotContain("/alice-en/2<");
        verify(content, times(1)).chapterSequences();

        service.refresh();
        assertThat(service.sitemap()).contains("/alice-en/2<");
        verify(content, times(2)).chapterSequences();
    }

    @Test
    void publicationRefreshesTheBookUrlAndRetriesUntilStudioExposesItsChapters() {
        Book alice = book("alice-en");
        Book newBook = book("new-book-de");
        newBook.setChapterCount(2);
        when(bookRepository.findAll()).thenReturn(List.of(alice), List.of(alice, newBook));
        when(content.chapterSequences())
                .thenReturn(Map.of("alice-en", List.of(1)), Map.of("alice-en", List.of(1)))
                .thenReturn(Map.of("alice-en", List.of(1), "new-book-de", List.of(11, 12)));

        assertThat(service.sitemap()).doesNotContain("/books/new-book-de");
        assertThat(service.needsRefresh()).isFalse();

        service.publicationChanged(new BookPublicationChanged("frankenstein-en", false));

        assertThat(service.sitemap()).contains("/books/new-book-de<").doesNotContain("/books/new-book-de/");
        assertThat(service.needsRefresh()).isTrue();

        service.refresh();
        assertThat(service.sitemap()).contains("/books/new-book-de/11<", "/books/new-book-de/12<");
        assertThat(service.needsRefresh()).isFalse();
    }

    @Test
    void retainsKnownChaptersAndReflectsShelfChangesWhenStudioIsUnavailable() {
        Book alice = book("alice-en");
        when(bookRepository.findAll())
                .thenReturn(List.of(alice, book("withdrawn-en")), List.of(alice, book("new-book-de")));
        when(content.chapterSequences())
                .thenReturn(Map.of("alice-en", List.of(1), "withdrawn-en", List.of(1)))
                .thenThrow(new ResourceAccessException("Read timed out"));

        assertThat(service.sitemap()).contains("/books/withdrawn-en/1<");
        service.publicationChanged(new BookPublicationChanged("frankenstein-en", false));

        assertThat(service.sitemap())
                .contains("/books/alice-en/1<", "/books/new-book-de<")
                .doesNotContain("/books/withdrawn-en");
        assertThat(service.needsRefresh()).isTrue();
    }

    @Test
    void listsBookPagesOnlyUntilTheProcessorFirstAnswers() {
        when(bookRepository.findAll()).thenReturn(List.of(book("new-book-de")));
        when(content.chapterSequences())
                .thenThrow(new ResourceAccessException("Connection refused"))
                .thenReturn(Map.of("new-book-de", List.of(3)));

        assertThat(service.sitemap())
                .contains("<loc>https://almonium.com/books/new-book-de</loc>")
                .doesNotContain("/books/new-book-de/");

        service.refresh();
        assertThat(service.sitemap()).contains("<loc>https://almonium.com/books/new-book-de/3</loc>");
    }

    @Test
    void includesOnlyReviewedSummariesAndRemovesThemOnWithdrawal() {
        Book original = book("gatsby-en");
        original.setWorkSlug("gatsby");
        Book french = book("gatsby-fr");
        french.setWorkSlug("gatsby");
        when(summaries.path(original)).thenReturn(Optional.of("/summaries/gatsby"));
        when(summaries.path(french)).thenReturn(Optional.of("/summaries/gatsby/fr"));
        when(bookRepository.findAll()).thenReturn(List.of(original, french)).thenReturn(List.of());
        assertThat(service.sitemap())
                .contains("/summaries</loc>", "/summaries/gatsby</loc>", "/summaries/gatsby/fr</loc>");
        assertThat(service.refresh()).doesNotContain("/summaries");
    }

    @Test
    void datesABookAndItsChaptersByWhenItsTextChangedAndEachFileByItsNewestPage() {
        Instant alice = Instant.parse("2026-12-20T10:00:00.250Z");
        Instant emma = Instant.parse("2026-12-25T08:30:00Z");
        Book gatsby = book("gatsby-en");
        when(summaries.path(org.mockito.ArgumentMatchers.any()))
                .thenAnswer(
                        asked -> asked.getArgument(0) == gatsby ? Optional.of("/summaries/gatsby") : Optional.empty());
        when(bookRepository.findAll()).thenReturn(List.of(book("alice-en"), book("emma-en"), book("faust-de"), gatsby));
        when(content.chapterSequences()).thenReturn(Map.of("alice-en", List.of(1), "emma-en", List.of(1, 2)));
        when(textCopies.changedAt()).thenReturn(Map.of("alice-en", alice, "emma-en", emma, "gatsby-en", emma));
        // the public pages, the summaries list and Alice fill the first file; faust-de has no kept text yet
        service.setUrlsPerFile(10);

        assertThat(service.sitemap())
                .contains(
                        "<loc>https://almonium.com/pricing</loc></url>",
                        "/books/alice-en</loc><lastmod>2026-12-20T10:00:00Z</lastmod>",
                        "/books/alice-en/1</loc><lastmod>2026-12-20T10:00:00Z</lastmod>");
        assertThat(service.file(2))
                .hasValueSatisfying(file -> assertThat(file)
                        .contains(
                                "/books/emma-en</loc><lastmod>2026-12-25T08:30:00Z</lastmod>",
                                "/books/emma-en/2</loc><lastmod>2026-12-25T08:30:00Z</lastmod>",
                                "/books/faust-de</loc></url>",
                                "/summaries/gatsby</loc></url>"));
        assertThat(service.changed()).containsExactly(Optional.of(alice), Optional.of(emma));
    }

    @Test
    void aFileWithNoDatedPageHasNoDate() {
        when(bookRepository.findAll()).thenReturn(List.of(book("alice-en")));
        when(content.chapterSequences()).thenReturn(Map.of("alice-en", List.of(1)));

        assertThat(service.sitemap()).doesNotContain("<lastmod>");
        assertThat(service.changed()).containsExactly(Optional.empty());
    }

    @Test
    void listsOneAuthorAcrossEditionsAndOnlySeriesWithMultipleTitles() {
        Book alice = book("alice-en");
        alice.setWorkSlug("alices-adventures-in-wonderland");
        Book other = book("alice-fr");
        other.setWorkSlug(alice.getWorkSlug());
        Book sequel = book("looking-glass");
        sequel.setWorkSlug("through-the-looking-glass");
        when(bookRepository.findAll()).thenReturn(List.of(alice, other, sequel));
        assertThat(service.sitemap())
                .containsOnlyOnce("/authors</loc>")
                .containsOnlyOnce("https://almonium.com/series</loc>")
                .containsOnlyOnce("/works/authors/lewis-carroll</loc>")
                .containsOnlyOnce("/works/series/alice</loc>")
                .doesNotContain("jane-austen");
    }

    private static Book book(String slug) {
        Book book = new Book();
        book.setId(UUID.randomUUID());
        book.setEditionSlug(slug);
        book.setWorkSlug(slug);
        return book;
    }
}
