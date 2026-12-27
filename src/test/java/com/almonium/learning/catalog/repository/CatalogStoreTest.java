package com.almonium.learning.catalog.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.catalog.dto.response.RankedWork;
import com.almonium.learning.catalog.model.CatalogAuthor;
import com.almonium.learning.catalog.repository.CatalogStore.TitleRow;
import com.almonium.learning.catalog.repository.CatalogStore.WorkRow;
import com.almonium.learning.catalog.service.TitleFolding;
import com.almonium.learning.rights.engine.CountryTerms;
import com.almonium.learning.rights.model.RightsStatus;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import tools.jackson.databind.ObjectMapper;

/** The trigram search and the bulk writes, against PostgreSQL with pg_trgm as Liquibase sets it up. */
@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
class CatalogStoreTest {
    @Autowired
    JdbcTemplate jdbc;

    @Autowired
    EntityManager entityManager;

    CatalogStore store;
    final List<WorkRow> works = new ArrayList<>();
    final List<TitleRow> titles = new ArrayList<>();

    @BeforeEach
    void setUp() {
        store = new CatalogStore(jdbc, new NamedParameterJdbcTemplate(jdbc), new ObjectMapper());
        work("Dracula", "Bram Stoker", 1897, 120, RightsStatus.FREE, "Dracula", "Дракула");
        work("Bram Stoker's Dracula", "James V. Hart", 1992, 30, RightsStatus.PROTECTED, "Bram Stoker's Dracula");
        work(
                "The Hound of the Baskervilles",
                "Arthur Conan Doyle",
                1902,
                90,
                RightsStatus.FREE,
                "The Hound of the Baskervilles",
                "Der Hund von Baskerville");
        work("A Study in Scarlet", "Arthur Conan Doyle", 1887, 70, RightsStatus.FREE, "A Study in Scarlet");
        work("Bahnwärter Thiel", "Gerhart Hauptmann", 1888, 20, RightsStatus.FREE, "Bahnwärter Thiel");
        store.upsertWorks(works, Instant.now());
        store.replaceTitles(titles);
    }

    void work(String title, String author, int year, int popularity, RightsStatus status, String... names) {
        UUID id = UUID.randomUUID();
        works.add(new WorkRow(
                id,
                "Q" + works.size(),
                null,
                title,
                null,
                null,
                year,
                author,
                List.of(new CatalogAuthor(author, null, null, null, false, null)),
                popularity,
                status,
                null));
        for (String name : names) {
            titles.add(new TitleRow(id, name, null, "TITLE", TitleFolding.fold(name)));
        }
        titles.add(new TitleRow(id, author, null, "AUTHOR", TitleFolding.fold(author)));
        titles.add(new TitleRow(id, title + " " + author, null, "FULL", TitleFolding.fold(title + " " + author)));
    }

    List<String> search(String query) {
        return store.search(TitleFolding.fold(query), 10).stream()
                .map(RankedWork::title)
                .toList();
    }

    @Test
    void aLinkToAWorkNoBookGoesByAnyMoreIsCleared() {
        // "book-28" was the address of a book since renamed; "dracula" has a book on the shelf
        jdbc.update("update catalog_work set work_slug = 'book-28' where title = 'Bahnwärter Thiel'");
        jdbc.update("update catalog_work set work_slug = 'dracula' where title = 'Dracula'");
        Book dracula = new Book();
        dracula.setEditionSlug("dracula-en-original");
        dracula.setWorkSlug("dracula");
        dracula.setSourceHash("a".repeat(64));
        dracula.setTitle("Dracula");
        dracula.setAuthor("Bram Stoker");
        dracula.setPublicationYear(1897);
        dracula.setLanguage(Language.EN);
        dracula.setOriginalLanguage(Language.EN);
        dracula.setCefrLevel(CEFR.C1);
        dracula.setEditionType("original");
        entityManager.persist(dracula);
        entityManager.flush();
        // the renamed book's old row is still there, withdrawn
        Book renamed = new Book();
        renamed.setEditionSlug("book-28-ru-original");
        renamed.setWorkSlug("book-28");
        renamed.setSourceHash("b".repeat(64));
        renamed.setTitle("Преступление и наказание");
        renamed.setAuthor("Fyodor Dostoevsky");
        renamed.setPublicationYear(1866);
        renamed.setLanguage(Language.RU);
        renamed.setOriginalLanguage(Language.RU);
        renamed.setCefrLevel(CEFR.C1);
        renamed.setEditionType("original");
        renamed.setWithdrawnAt(Instant.now());
        entityManager.persist(renamed);
        entityManager.flush();

        assertThat(store.unlinkWorkSlugsOffTheShelf()).isEqualTo(1);

        assertThat(store.isLinked("dracula")).isTrue();
        assertThat(store.isLinked("book-28")).isFalse();
    }

    @Test
    void anImportKeepsTheYearTheStudioFoundUntilWikidataHasOne() {
        WorkRow thiel = works.stream()
                .filter(row -> row.title().equals("Bahnwärter Thiel"))
                .findFirst()
                .orElseThrow();
        jdbc.update(
                "update catalog_work set publication_year = 1888, found_publication_year = 1888 where id = ?",
                thiel.id());

        store.upsertWorks(List.of(withYear(thiel, null)), Instant.now());
        assertThat(yearOf(thiel)).isEqualTo(1888);

        store.upsertWorks(List.of(withYear(thiel, 1887)), Instant.now());
        assertThat(yearOf(thiel)).isEqualTo(1887);
    }

    Integer yearOf(WorkRow row) {
        return jdbc.queryForObject("select publication_year from catalog_work where id = ?", Integer.class, row.id());
    }

    static WorkRow withYear(WorkRow row, Integer year) {
        return new WorkRow(
                row.id(),
                row.wikidataId(),
                null,
                row.title(),
                null,
                null,
                year,
                row.authorDisplay(),
                row.authors(),
                row.popularity(),
                row.productionStatus(),
                null);
    }

    @Test
    void anExactTitleComesFirstThenTheBetterKnownWork() {
        assertThat(search("dracula")).startsWith("Dracula", "Bram Stoker's Dracula");
        assertThat(search("dracula stoker").getFirst()).isEqualTo("Dracula");
    }

    @Test
    void anExactMatchOnAnotherLabelDoesNotLiftAnObscureWorkAboveFamousOnes() {
        work(
                "Harry Potter and the Philosopher's Stone",
                "J. K. Rowling",
                1997,
                104,
                RightsStatus.PROTECTED,
                "Harry Potter and the Philosopher's Stone");
        work(
                "Harry Potter prequel",
                "J. K. Rowling",
                2008,
                21,
                RightsStatus.PROTECTED,
                "Harry Potter prequel",
                "Harry Potter");
        store.upsertWorks(works, Instant.now());
        store.replaceTitles(titles);

        assertThat(search("harry potter"))
                .startsWith("Harry Potter and the Philosopher's Stone", "Harry Potter prequel");
        assertThat(search("harry potter prequel").getFirst()).isEqualTo("Harry Potter prequel");
    }

    @Test
    void anObscureExactTitleYieldsToAFarBetterKnownWorkThatContainsTheQuery() {
        work(
                "Frankenstein; or, The Modern Prometheus",
                "Mary Shelley",
                1818,
                88,
                RightsStatus.FREE,
                "Frankenstein; or, The Modern Prometheus");
        work("Frankenstein", "Unknown", 1990, 5, RightsStatus.PROTECTED, "Frankenstein");
        work("Dracula", "Someone Else", 1990, 13, RightsStatus.PROTECTED, "Dracula");
        store.upsertWorks(works, Instant.now());
        store.replaceTitles(titles);

        assertThat(search("frankenstein")).containsExactly("Frankenstein; or, The Modern Prometheus", "Frankenstein");
        // 13 is more than a tenth of Stoker's 120: both exact titles stay above the containing ones.
        assertThat(search("dracula")).startsWith("Dracula", "Dracula", "Bram Stoker's Dracula");
    }

    @Test
    void aSeriesListsItsWorksInReadingOrderAndCountsThem() {
        List<WorkRow> series = new ArrayList<>();
        String[][] members = {
            {"Book 10", "10", "2010"},
            {"Book 2", "2", "2002"},
            {"Prequel", "0.5", "2015"},
            {"Book 1", "1", "2001"},
            {"Companion", null, "1999"}
        };
        for (String[] member : members) {
            series.add(new WorkRow(
                    UUID.randomUUID(),
                    null,
                    null,
                    member[0],
                    null,
                    null,
                    Integer.valueOf(member[2]),
                    "Author",
                    List.of(),
                    1,
                    RightsStatus.PROTECTED,
                    null,
                    null,
                    true,
                    "Q8337",
                    "Harry Potter",
                    member[1]));
        }
        store.upsertWorks(series, Instant.now());

        assertThat(store.seriesMembers("Q8337"))
                .extracting(RankedWork::title)
                .containsExactly("Prequel", "Book 1", "Book 2", "Book 10", "Companion");
        assertThat(store.seriesSizes(List.of("Q8337", "Q0"))).containsExactly(java.util.Map.entry("Q8337", 5));
        assertThat(store.seriesOf(List.of(series.getFirst().id())))
                .containsValue(new CatalogStore.SeriesRef("Q8337", "Harry Potter", "10"));
    }

    @Test
    void findsWorksByAuthorByAnotherLanguagesTitleAndWithoutAccents() {
        assertThat(search("conan doyle")).containsExactly("The Hound of the Baskervilles", "A Study in Scarlet");
        assertThat(search("hund von baskerville")).containsExactly("The Hound of the Baskervilles");
        assertThat(search("bahnwarter")).containsExactly("Bahnwärter Thiel");
        assertThat(search("дракула")).contains("Dracula");
    }

    @Test
    void publicDomainDayListsLiteraryWorksOfThatYearBestKnownFirst() {
        UUID pooh = UUID.randomUUID();
        UUID tract = UUID.randomUUID();
        UUID chalk = UUID.randomUUID();
        store.upsertWorks(
                List.of(
                        row(pooh, "Winnie-the-Pooh", 31, 2027, true),
                        row(tract, "A tract", 19, 2027, false),
                        row(chalk, "The Caucasian Chalk Circle", 23, 2027, true)),
                Instant.now());

        assertThat(store.freeFrom(2027, 10))
                .extracting(RankedWork::title)
                .containsExactly("Winnie-the-Pooh", "The Caucasian Chalk Circle");
        assertThat(store.freeFrom(2028, 10)).isEmpty();
    }

    @Test
    void freeFromCandidatesIncludesPublicationYearWorksForTheUnitedStates() {
        UUID pooh = UUID.randomUUID();
        UUID waves = UUID.randomUUID();
        UUID wells = UUID.randomUUID();
        store.upsertWorks(
                List.of(
                        row(pooh, "Winnie-the-Pooh", 31, 1926, 2027, true),
                        row(waves, "The Waves", 40, 1931, 2012, true),
                        row(wells, "The War of the Worlds", 65, 1897, 2017, true)),
                Instant.now());

        assertThat(store.freeFromCandidates(2027, CountryTerms.candidateWindow("US", 2027), 10))
                .extracting(RankedWork::title)
                .containsExactly("The Waves", "Winnie-the-Pooh");
        assertThat(store.freeFromCandidates(2027, CountryTerms.candidateWindow("ES", 2027), 10))
                .extracting(RankedWork::title)
                .containsExactly("The War of the Worlds");
    }

    static WorkRow row(UUID id, String title, int popularity, int freeFrom, boolean literary) {
        return row(id, title, popularity, 1926, freeFrom, literary);
    }

    static WorkRow row(UUID id, String title, int popularity, int publicationYear, int freeFrom, boolean literary) {
        return new WorkRow(
                id,
                null,
                null,
                title,
                null,
                "en",
                publicationYear,
                "Someone",
                List.of(),
                popularity,
                RightsStatus.PROTECTED,
                freeFrom,
                null,
                literary);
    }

    @Test
    void anImportKeepsTheShelfLinkAndReplacesTitles() {
        UUID dracula = works.getFirst().id();
        store.linkWorkSlug(dracula, "dracula");
        store.upsertWorks(works, Instant.now());
        store.replaceTitles(titles);

        assertThat(store.isLinked("dracula")).isTrue();
        assertThat(store.exactTitle("dracula")).extracting(RankedWork::workSlug).containsExactly("dracula");
        assertThat(jdbc.queryForObject("select count(*) from catalog_title", Integer.class))
                .isEqualTo(titles.size());
    }
}
