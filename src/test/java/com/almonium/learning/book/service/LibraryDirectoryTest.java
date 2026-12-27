package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.catalog.model.CatalogAuthor;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogStore;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

class LibraryDirectoryTest {
    private final CatalogWorkRepository catalog = mock(CatalogWorkRepository.class);
    private final LibraryDirectory directory = new LibraryDirectory(null, null, catalog, mock(CatalogStore.class));

    @Test
    void profilesHaveUniqueAddressesAndLocalPortraits() throws java.io.IOException {
        var books = new ClassPathResource("library/authors.tsv").getContentAsString(StandardCharsets.UTF_8);
        var works = books.lines()
                .flatMap(line -> Arrays.stream(line.split("\\t")[3].split("[|]")))
                .map(this::book)
                .toList();
        var result = directory.build(works);
        assertThat(result.authors())
                .hasSize((int) books.lines().count())
                .extracting(LibraryDirectory.Author::slug)
                .doesNotHaveDuplicates();
        for (var author : result.authors()) {
            assertThat(author.slug()).matches("[a-z0-9-]+");
            if (author.portrait() != null) {
                assertThat(author.credit()).startsWith("https://commons.wikimedia.org/wiki/File:");
                assertThat(new ClassPathResource("library/portraits/" + author.portrait()).exists())
                        .isTrue();
            }
        }
    }

    @Test
    void groupsNewWorksByIdentityAndKeepsLocalizedNames() {
        CatalogWork first = work("one", "John");
        CatalogWork second = work("two", "Jean");
        when(catalog.findByWorkSlugIn(Set.of("one", "two"))).thenReturn(List.of(first, second));
        var translated = book("one");
        translated.setAuthor("Juan");
        var result = directory.build(List.of(book("one"), translated, book("two")));
        assertThat(result.authors()).singleElement().satisfies(a -> {
            assertThat(a.works()).containsExactly("one", "two");
            assertThat(a.aliases()).contains("Juan");
        });
        assertThat(directory.build(List.of(book("through-the-looking-glass"))).series())
                .isEmpty();
    }

    private CatalogWork work(String slug, String name) {
        var work = new CatalogWork();
        work.setId(UUID.randomUUID());
        work.setWorkSlug(slug);
        work.setAuthors(List.of(new CatalogAuthor(name, "Q1", null, null, false, null)));
        return work;
    }

    @Test
    void sortsFractionalPositionsNumericallyAndLeavesMissingOrTextualPositionsLast() {
        assertThat(LibraryDirectory.position("0.5")).isEqualTo(0.5);
        assertThat(LibraryDirectory.position("2")).isLessThan(LibraryDirectory.position("10"));
        assertThat(LibraryDirectory.position(null)).isEqualTo(Double.POSITIVE_INFINITY);
        for (String label : List.of("", "prelude", "2.3.4", "2.", "2e4", "9".repeat(33))) {
            assertThat(LibraryDirectory.position(label)).isEqualTo(Double.POSITIVE_INFINITY);
        }
    }

    private Book book(String slug) {
        Book b = new Book();
        b.setWorkSlug(slug);
        return b;
    }
}
