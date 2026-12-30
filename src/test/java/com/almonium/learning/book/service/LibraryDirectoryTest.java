package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.catalog.dto.response.RankedWork;
import com.almonium.learning.catalog.model.CatalogAuthor;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogStore;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.rights.model.RightsStatus;
import com.almonium.learning.rights.service.ReaderLocation;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.learning.rights.service.WorkRightsService;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

class LibraryDirectoryTest {
    private final CatalogWorkRepository catalog = mock(CatalogWorkRepository.class);
    private final CatalogStore store = mock(CatalogStore.class);
    private final LibraryDirectory directory = new LibraryDirectory(null, null, catalog, store);

    @Test
    void authorShelfUsesOnlyVisibleTitlesAndSkipsSeriesLookups() {
        var books = mock(BookRepository.class);
        var rights = mock(WorkRightsService.class);
        var location = mock(ReaderLocation.class);
        when(location.country()).thenReturn("DE");
        when(rights.readable("one", "DE")).thenReturn(true);
        var original = book("one");
        original.setTitle("The Story");
        original.setLanguage(Language.EN);
        original.setEditionType("original");
        original.setAuthor("John");
        var translated = book("one");
        translated.setTitle("Le récit");
        translated.setLanguage(Language.FR);
        translated.setEditionType("human_translation");
        translated.setAuthor("Jean");
        var hidden = book("two");
        hidden.setAuthor("Hidden");
        when(books.findShelfBy()).thenReturn(List.of(original, translated, translated, hidden));

        var shelf = new LibraryDirectory(books, new ReadingRights(rights, location), catalog, store).visibleAuthors();

        assertThat(shelf.authors()).extracting(LibraryDirectory.Author::name).containsExactly("John");
        assertThat(shelf.titles())
                .containsExactly(
                        new LibraryDirectory.Title("one", "The Story", Language.EN, "original"),
                        new LibraryDirectory.Title("one", "Le récit", Language.FR, "human_translation"));
        verifyNoInteractions(store);
    }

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
    void aMissingVolumeBecomesReadableInPlaceAndHiddenEditionsAreOmitted() {
        var work = work(null, "Leblanc");
        work.setWikidataId("Q2864487");
        work.setTitle("Herlock Sholmes");
        work.setProductionStatus(RightsStatus.FREE);
        when(catalog.findByWikidataIdIn(anyCollection())).thenReturn(List.of(work));
        var first = book("arsene-lupin-gentleman-cambrioleur");
        var third = book("laiguille-creuse");
        var s = directory.build(List.of(first, third)).series().getFirst();
        assertThat(s.works()).hasSize(2);
        assertThat(s.volumes().get(1))
                .isEqualTo(new LibraryDirectory.Volume(null, work.getId(), work.getTitle(), true));
        work.setProductionStatus(RightsStatus.PROTECTED);
        assertThat(directory
                        .build(List.of(first, third))
                        .series()
                        .getFirst()
                        .volumes()
                        .get(1)
                        .requestable())
                .isFalse();
        work.setWorkSlug("two");
        assertThat(directory.build(List.of(first, third)).series().getFirst().volumes())
                .hasSize(2);
        assertThat(directory
                        .build(List.of(first, third, book("two")))
                        .series()
                        .getFirst()
                        .works())
                .containsExactly(first.getWorkSlug(), "two", third.getWorkSlug());
    }

    @Test
    void aCatalogueSeriesTakesItsReadingAdviceFromTheRegister() {
        assertThat(catalogueSeries("Q6027")).isEqualTo("independent");
        assertThat(catalogueSeries("Q1")).isEqualTo("catalog");
    }

    private String catalogueSeries(String id) {
        var first = work("one", "Zola");
        var second = work("two", "Zola");
        var ref = new CatalogStore.SeriesRef(id, "A series", null);
        when(catalog.findByWorkSlugIn(Set.of("one", "two"))).thenReturn(List.of(first, second));
        when(store.seriesOf(anyCollection())).thenReturn(Map.of(first.getId(), ref, second.getId(), ref));
        when(store.seriesMembers(id)).thenReturn(List.of(hit(first), hit(second)));
        var series = directory.build(List.of(book("one"), book("two"))).series();
        assertThat(series).singleElement().satisfies(s -> assertThat(s.name()).isEqualTo("A series"));
        return series.getFirst().order();
    }

    private static RankedWork hit(CatalogWork work) {
        return new RankedWork(
                work.getId(),
                work.getWorkSlug(),
                null,
                "fr",
                1880,
                "Zola",
                0,
                work.getWorkSlug(),
                RightsStatus.FREE,
                null,
                0);
    }

    private Book book(String slug) {
        Book b = new Book();
        b.setWorkSlug(slug);
        return b;
    }
}
