package com.almonium.learning.book.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.mockito.Mockito.*;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.book.dto.request.BookPitchRequest;
import com.almonium.learning.book.dto.request.BookSubjectsRequest;
import com.almonium.learning.book.mapper.BookMapperImpl;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookDetailsProjection;
import com.almonium.learning.book.model.entity.BookFavorite;
import com.almonium.learning.book.model.entity.BookOutline;
import com.almonium.learning.book.model.entity.ChapterPlace;
import com.almonium.learning.book.model.entity.LearnerBookProgress;
import com.almonium.learning.book.model.entity.VocabularyProfile;
import com.almonium.learning.book.model.entity.VocabularyProfile.Coverage;
import com.almonium.learning.book.model.enums.EditionSpelling;
import com.almonium.learning.book.service.BookPitches;
import com.almonium.learning.book.service.BookService;
import com.almonium.learning.book.service.BookSubjectsService;
import com.almonium.learning.book.service.BookSummaries;
import com.almonium.learning.book.service.PublishedBookContentService;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.rights.model.RightsStatus;
import com.almonium.learning.rights.model.entity.WorkRightsBlock;
import com.almonium.learning.rights.model.enums.BlockSource;
import com.almonium.learning.rights.service.ReaderLocation;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.learning.rights.service.WorkRightsService;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.repository.UserRepository;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Stream;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
class BookEditionRepositoryTest {
    @Autowired
    BookRepository books;

    @Autowired
    LearnerBookProgressRepository progressRows;

    @Autowired
    BookPitchRepository pitchRows;

    @Autowired
    BookSubjectsRepository subjectRows;

    @Autowired
    BookFavoriteRepository favoriteRows;

    @Autowired
    EntityManager entityManager;

    @Test
    void theFloorChangesForOneWorkAcrossLanguagesWithoutChangingEditionLevels() {
        Book original = edition("original", Language.EN, CEFR.C1, null);
        edition("translated", Language.FR, CEFR.B2, original);
        Book other = edition("unrelated", Language.EN, CEFR.C1, null);
        other.setWorkSlug("other");
        entityManager.flush();
        entityManager.clear();

        assertThat(books.updateAdaptationFloor("novel", CEFR.B2)).isEqualTo(2);
        assertThat(books.updateAdaptationFloor("novel", CEFR.B2)).isZero();
        assertThat(books.updateAdaptationFloor("novel", CEFR.B1)).isEqualTo(2);
        assertThat(books.findByWorkSlug("novel"))
                .extracting(Book::getCefrLevel, Book::getAdaptsTo)
                .containsExactlyInAnyOrder(tuple(CEFR.C1, CEFR.B1), tuple(CEFR.B2, CEFR.B1));
        assertThat(books.findByEditionSlug("unrelated").orElseThrow().getAdaptsTo())
                .isNull();

        entityManager.clear();
        assertThat(books.updateAdaptationFloor("novel", null)).isEqualTo(2);
        assertThat(books.findByWorkSlug("novel")).allMatch(book -> book.getAdaptsTo() == null);
    }

    @Test
    void eachShelfReadsItsEditionsInOneQueryEvenWhenTheirSourcesAreElsewhere() {
        Book original = edition("original", Language.EN, CEFR.C1, null);
        Book translated = edition("translated", Language.FR, CEFR.C1, original);
        edition("adapted", Language.FR, CEFR.B1, translated);
        var stats = entityManager
                .getEntityManagerFactory()
                .unwrap(SessionFactory.class)
                .getStatistics();
        boolean enabled = stats.isStatisticsEnabled();
        stats.setStatisticsEnabled(true);
        try {
            entityManager.clear();
            long before = stats.getPrepareStatementCount();
            assertThat(books.findByLanguage(Language.FR))
                    .filteredOn(book -> "novel".equals(book.getWorkSlug()))
                    .extracting(Book::getEditionSlug)
                    .containsExactlyInAnyOrder("translated", "adapted");
            assertThat(stats.getPrepareStatementCount() - before).isOne();

            entityManager.clear();
            before = stats.getPrepareStatementCount();
            assertThat(books.findByEditionSlugIn(List.of("adapted"))).hasSize(1);
            assertThat(stats.getPrepareStatementCount() - before).isOne();

            entityManager.clear();
            before = stats.getPrepareStatementCount();
            assertThat(books.findShelfBy())
                    .filteredOn(book -> "novel".equals(book.getWorkSlug()))
                    .extracting(Book::getEditionSlug)
                    .containsExactlyInAnyOrder("original", "translated", "adapted");
            assertThat(stats.getPrepareStatementCount() - before).isOne();
        } finally {
            stats.setStatisticsEnabled(enabled);
        }
    }

    @Test
    void sameAuthorRecommendationsStillFindTheOriginalByItsCatalogueName() {
        var work = new CatalogWork();
        work.setId(UUID.randomUUID());
        work.setWorkSlug("novel");
        work.setTitle("Novel");
        work.setAuthorDisplay("Vasyl Stefanyk");
        work.setProductionStatus(RightsStatus.FREE);
        work.setUpdatedAt(Instant.now());
        entityManager.persist(work);
        Book original = edition("novel-uk", Language.UK, CEFR.C1, null);
        original.setAuthor("Василь Стефаник");
        assertThat(books.findByAuthorContainingIgnoreCaseOrderByTitleAsc("stefanyk"))
                .containsExactly(original);
        assertThat(books.findByAuthorContainingIgnoreCaseOrderByTitleAsc("Стефаник"))
                .containsExactly(original);
    }

    @Test
    void correctsPublishedCreditsWithoutOverwritingAnInterveningEdit() {
        Book original = edition("novel-uk", Language.UK, CEFR.C1, null);
        Book withdrawn = edition("removed", Language.UK, CEFR.B1, original);
        withdrawn.setWithdrawnAt(Instant.now());
        entityManager.flush();
        entityManager.clear();
        assertThat(books.findAllBy())
                .contains(new BookRepository.Byline(original.getId(), "novel", Language.UK, Language.EN, "Author"))
                .noneMatch(row -> row.id().equals(withdrawn.getId()));
        assertThat(books.replaceAuthor(original.getId(), "novel", Language.UK, "Author", "Автор"))
                .isOne();
        assertThat(books.replaceAuthor(original.getId(), "novel", Language.UK, "Author", "Other"))
                .isZero();
        assertThat(books.findById(original.getId()).orElseThrow().getAuthor()).isEqualTo("Автор");
    }

    @Test
    @Sql("classpath:db/add-relationships.sql")
    void searchesPublishedTitlesAndFiltersByEditionTypeAcrossTheShelf() {
        var learnerId = UUID.fromString("01956ce3-1111-7000-8000-000000000001");
        var learner = entityManager.getReference(Learner.class, learnerId);
        Book original = edition("de", Language.DE, CEFR.C1, null);
        original.setTitle("Der Prozess");
        Book english = edition("en", Language.EN, CEFR.C1, original);
        english.setTitle("The Trial");
        english.setEditionType("machine_translation");
        Book spanish = edition("es", Language.ES, CEFR.C1, original);
        spanish.setTitle("El proceso");
        spanish.setEditionType("machine_translation");
        Book human = edition("human", Language.ES, CEFR.C1, null);
        human.setEditionType("human_translation");
        human.setTitle("El proceso");
        Book adapted = edition("adapted", Language.ES, CEFR.B2, spanish);
        adapted.setTitle("El proceso");
        entityManager.flush();

        var rows = books.findAvailableBooks(Language.ES, learnerId, true);
        assertThat(rows)
                .extracting("editionSlug", "isTranslation")
                .containsExactlyInAnyOrder(tuple("es", true), tuple("human", true), tuple("adapted", false));
        assertThat(books.findAvailableBooks(Language.ES, learnerId, false))
                .extracting("editionSlug")
                .containsExactly("adapted");
        var workRights = mock(WorkRightsService.class);
        when(workRights.readable(eq("novel"), any())).thenReturn(true);
        var rights = new ReadingRights(workRights, mock(ReaderLocation.class));
        var content = mock(PublishedBookContentService.class);
        when(content.alignedEditions())
                .thenReturn(Map.of("es", Set.of("en"), "en", Set.of("es"), "adapted", Set.of("de")));
        var users = mock(UserRepository.class);
        var finder = mock(LearnerFinder.class);
        var user = learner.getUser();
        when(finder.findLearner(user, Language.ES)).thenReturn(learner);
        when(users.findFluentLangsById(user.getId())).thenReturn(Set.of(Language.EN));
        var pitches = new BookPitches(pitchRows);
        var subjects = new BookSubjectsService(subjectRows);
        var service = new BookService(
                finder,
                content,
                null,
                books,
                users,
                progressRows,
                favoriteRows,
                null,
                new BookMapperImpl(),
                rights,
                mock(BookSummaries.class),
                pitches,
                subjects);
        assertThat(service.getBooksInLanguage(Language.ES)).hasSize(3).allSatisfy(book -> {
            assertThat(book.hook()).isNull();
            assertThat(book.subjects()).isEmpty();
            assertThat(book.otherTitles()).containsExactly("Der Prozess", "The Trial");
            assertThat(book.hasTranslation()).isTrue();
            assertThat(book.hasParallelTranslation())
                    .isEqualTo(!book.editionSlug().equals("human"));
        });

        assertThat(service.getPublicBook("es").getLanguageVariants())
                .filteredOn("aligned", true)
                .extracting("editionSlug")
                .containsExactly("en");
        assertThat(service.getPublicBook("human").getHasParallelTranslation()).isFalse();
        entityManager.persist(new BookFavorite(learner, human));
        spanish.setChapterCount(2);
        spanish.setOutline(new BookOutline(List.of(List.of(0), List.of(1, 2, 3))));
        var progress = new LearnerBookProgress(learner, spanish, 20);
        progress.setCurrentChapter(2);
        progress.setLastReadAt(Instant.now());
        progress.setStartedAt(Instant.now());
        entityManager.persist(progress);
        entityManager.flush();
        assertThat(books.findFavoriteBooks(Language.ES, learnerId, false)).isEmpty();
        assertThat(books.findBooksInProgressByLearner(learnerId, Language.ES, false))
                .isEmpty();
        assertThat(books.findFavoriteBooks(Language.ES, learnerId, true)).hasSize(1);
        assertThat(books.findBooksInProgressByLearner(learnerId, Language.ES, true))
                .hasSize(1);
        assertThat(service.getBooksInLanguage(user, Language.ES, true).continueReading())
                .isEmpty();
        assertThat(service.openReader(user, spanish.getId())).isEqualTo(180);
        service.changeShelf(user, spanish.getId(), BookService.ShelfAction.ADD);
        var shelf = service.getBooksInLanguage(user, Language.ES, true);
        assertThat(shelf.recent()).containsExactly(spanish.getId());
        assertThat(details(spanish, learnerId).getOnShelf()).isTrue();
        service.clearRecent(user, Language.ES);
        assertThat(service.getBooksInLanguage(user, Language.ES, true).recent()).isEmpty();
        assertThat(shelf.continueReading()).singleElement().satisfies(book -> {
            assertThat(book.hasParallelTranslation()).isTrue();
            assertThat(book.place()).isEqualTo(new ChapterPlace(2, 2, 3));
        });
        assertThat(details(spanish, learnerId).getPlace()).isEqualTo(new ChapterPlace(2, 2, 3));
        assertThat(shelf.favorites())
                .singleElement()
                .satisfies(book -> assertThat(book.hasParallelTranslation()).isFalse());
        assertThat(shelf.available())
                .singleElement()
                .satisfies(book -> assertThat(book.hasParallelTranslation()).isFalse());
        assertThat(service.getPublicBook("es").getWhyRead()).isNull();
        // One pitch a work: every edition of it shows the same line and the same paragraph.
        pitches.keep(new BookPitchRequest("novel", "EN", " A man is arrested and never told why. ", "Why it is read."));
        pitches.keep(new BookPitchRequest("another-novel", "en", "Not this one.", "Nor this."));
        entityManager.flush();
        assertThat(service.getBooksInLanguage(Language.ES))
                .hasSize(3)
                .allSatisfy(book -> assertThat(book.hook()).isEqualTo("A man is arrested and never told why."));
        var pitched = service.getBooksInLanguage(user, Language.ES, true);
        assertThat(Stream.of(pitched.continueReading(), pitched.favorites(), pitched.available())
                        .flatMap(List::stream))
                .hasSize(3)
                .allSatisfy(book -> assertThat(book.hook()).isEqualTo("A man is arrested and never told why."));
        assertThat(service.getPublicBook("human"))
                .extracting("hook", "whyRead")
                .containsExactly("A man is arrested and never told why.", "Why it is read.");
        assertThat(service.getBookById(user, Language.ES, spanish.getId()))
                .extracting("hook", "whyRead")
                .containsExactly("A man is arrested and never told why.", "Why it is read.");
        // What a work is about is told once for the work: every edition carries its codes, in the order sent.
        subjects.keep(new BookSubjectsRequest("novel", "thema-1.7", List.of("FBC", "FXM", "FBC", "3MPBF")));
        subjects.keep(new BookSubjectsRequest("another-novel", "thema-1.7", List.of("FM")));
        entityManager.flush();
        assertThat(service.getBooksInLanguage(Language.ES))
                .hasSize(3)
                .allSatisfy(book -> assertThat(book.subjects()).containsExactly("FBC", "FXM", "3MPBF"));
        var described = service.getBooksInLanguage(user, Language.ES, true);
        assertThat(Stream.of(described.continueReading(), described.favorites(), described.available())
                        .flatMap(List::stream))
                .hasSize(3)
                .allSatisfy(book -> assertThat(book.subjects()).containsExactly("FBC", "FXM", "3MPBF"));
        // A second answer replaces the first whole.
        subjects.keep(new BookSubjectsRequest("novel", "thema-1.7", List.of("FF")));
        entityManager.flush();
        assertThat(service.getBooksInLanguage(Language.ES))
                .allSatisfy(book -> assertThat(book.subjects()).containsExactly("FF"));
        // The newest pitch replaces the one kept.
        pitches.keep(new BookPitchRequest("novel", "en", "A second line.", "A second paragraph."));
        entityManager.flush();
        assertThat(service.getPublicBook("es").getHook()).isEqualTo("A second line.");
        english.setWithdrawnAt(Instant.now());
        entityManager.flush();
        assertThat(service.getPublicBook("es").getHasParallelTranslation()).isFalse();
        assertThat(service.getBooksInLanguage(Language.ES))
                .allSatisfy(book -> assertThat(book.otherTitles()).containsExactly("Der Prozess"));
    }

    @Test
    void aSecondLevelInTheSameLanguageIsNotParallelText() {
        Book source = edition("en", Language.EN, CEFR.C1, null);
        Book adapted = edition("b2", Language.EN, CEFR.B2, source);
        var row = details(adapted, UUID.randomUUID());
        assertThat(row.getHasTranslation()).isFalse();
        assertThat(row.getIsTranslation()).isFalse();
    }

    @Test
    void discoversSiblingsAndSameLanguageLevelsButNotWithdrawnEditions() {
        Book original = edition("novel-original", Language.EN, CEFR.C1, null);
        Book adaptation = edition("novel-b2", Language.EN, CEFR.B2, original);
        Book ukrainian = edition("novel-uk", Language.UK, CEFR.C1, original);
        assertThat(books.findAvailableLanguagesForBook(adaptation.getId()))
                .extracting("editionSlug")
                .containsExactlyInAnyOrder("novel-original", "novel-b2", "novel-uk");
        var variants = books.findAvailableLanguagesForBook(adaptation.getId());
        assertThat(variants.stream()
                        .filter(v -> v.getEditionSlug().equals("novel-b2"))
                        .findFirst()
                        .orElseThrow()
                        .getCefrLevel())
                .isEqualTo("B2");
        ukrainian.setWithdrawnAt(Instant.now());
        books.saveAndFlush(ukrainian);
        assertThat(books.findAvailableLanguagesForBook(adaptation.getId())).hasSize(2);
    }

    @Test
    void namesTheOriginalTitleOnlyWhenAnEditionIsTitledDifferently() {
        Book original = edition("novel-original", Language.EN, CEFR.C1, null);
        Book adaptation = edition("novel-b2", Language.EN, CEFR.B2, original);
        Book ukrainian = edition("novel-uk", Language.UK, CEFR.C1, original);
        ukrainian.setTitle("Роман");
        books.saveAndFlush(ukrainian);
        UUID learner = UUID.randomUUID();
        assertThat(details(ukrainian, learner).getOriginalTitle()).isEqualTo("Novel");
        // The same title twice would only repeat itself; the original names nobody.
        assertThat(details(adaptation, learner).getOriginalTitle()).isNull();
        assertThat(details(original, learner).getOriginalTitle()).isNull();
    }

    @Test
    void saysHowManyWordsEachEditionAsksFor() {
        Book original = edition("novel-original", Language.EN, CEFR.C1, null);
        Book adaptation = edition("novel-b1", Language.EN, CEFR.B1, original);
        VocabularyProfile counted =
                new VocabularyProfile(162162, 4825, 3585, 10.0, 3097, 6183, List.of(new Coverage(5000, 0.9724)));
        adaptation.setVocabulary(counted);
        books.saveAndFlush(adaptation);
        entityManager.clear();

        assertThat(details(adaptation, UUID.randomUUID()).getVocabulary()).isEqualTo(counted);
        // An edition whose words nobody has counted is listed beside it, saying nothing.
        assertThat(books.findAvailableLanguagesForBook(original.getId()))
                .extracting("editionSlug", "vocabulary")
                .containsExactlyInAnyOrder(tuple("novel-original", null), tuple("novel-b1", counted));
    }

    @Test
    void saysWhichSpellingEachEditionUses() {
        Book original = edition("novel-original", Language.EN, CEFR.C1, null);
        Book adaptation = edition("novel-b1", Language.EN, CEFR.B1, original);
        original.setSpelling(EditionSpelling.MIXED);
        books.saveAndFlush(original);
        entityManager.clear();

        assertThat(details(original, UUID.randomUUID()).getSpelling()).isEqualTo(EditionSpelling.MIXED);
        // An edition nobody has counted is listed beside it, saying nothing.
        assertThat(books.findAvailableLanguagesForBook(adaptation.getId()))
                .extracting("editionSlug", "spelling")
                .containsExactlyInAnyOrder(tuple("novel-original", EditionSpelling.MIXED), tuple("novel-b1", null));
    }

    @Test
    void saysWhichOriginalHadItsSpellingUpdated() {
        Book original = edition("novel-original", Language.EN, CEFR.C1, null);
        Book adaptation = edition("novel-b1", Language.EN, CEFR.B1, original);
        original.setSpellingUpdated(true);
        books.saveAndFlush(original);
        entityManager.clear();

        assertThat(details(original, UUID.randomUUID()).getSpellingUpdated()).isTrue();
        assertThat(details(adaptation, UUID.randomUUID()).getSpellingUpdated()).isFalse();
    }

    @Test
    void namesTheEditionsOfBookExamplesAndLeavesOutWithdrawnAndUnknownOnes() {
        Book original = edition("novel-original", Language.EN, CEFR.C1, null);
        edition("novel-b1", Language.EN, CEFR.B1, original);
        Book german = edition("novel-de", Language.DE, CEFR.C1, original);
        german.setEditionType("machine_translation");
        Book withdrawn = edition("novel-uk", Language.UK, CEFR.C1, original);
        withdrawn.setWithdrawnAt(Instant.now());
        entityManager.flush();
        entityManager.clear();

        var editions = books.findExampleEditionsByEditionSlugIn(
                Set.of("novel-b1", "novel-de", "novel-uk", "a-private-import", "novel-original"));

        assertThat(editions)
                .extracting("editionSlug", "workSlug", "title", "author", "cefrLevel", "editionType", "translation")
                .containsExactlyInAnyOrder(
                        tuple("novel-original", "novel", "Novel", "Author", CEFR.C1, "original", false),
                        tuple("novel-b1", "novel", "Novel", "Author", CEFR.B1, "adaptation", false),
                        tuple("novel-de", "novel", "Novel", "Author", CEFR.C1, "machine_translation", true));
        assertThat(books.findExampleEditionsByEditionSlugIn(Set.of())).isEmpty();
    }

    @Test
    void anonymousDictionaryRequiresTheLanguageAndNoBlockAnywhere() {
        edition("novel-original", Language.EN, CEFR.C1, null);
        edition("novel-de", Language.DE, CEFR.C1, null);
        var restricted = edition("restricted", Language.EN, CEFR.B2, null);
        restricted.setWorkSlug("restricted-work");
        var removed = edition("removed", Language.EN, CEFR.B1, null);
        removed.setWithdrawnAt(Instant.now());
        entityManager.persist(new WorkRightsBlock("restricted-work", "CA", BlockSource.ENGINE));
        entityManager.flush();
        entityManager.clear();

        var slugs = Set.of("novel-original", "novel-de", "restricted", "removed", "private-import");
        assertThat(books.findWorldwideExampleEditions(slugs, Language.EN))
                .containsExactly(new BookRepository.ExampleEdition(
                        "novel-original", "novel", "Novel", "Author", CEFR.C1, "original"));
        entityManager.persist(new WorkRightsBlock("novel", WorkRightsBlock.EVERYWHERE, BlockSource.OVERRIDE));
        entityManager.flush();
        assertThat(books.findWorldwideExampleEditions(slugs, Language.EN)).isEmpty();
    }

    private BookDetailsProjection details(Book book, UUID learner) {
        return books.findBookDtoById(book.getId(), learner).orElseThrow();
    }

    private Book edition(String slug, Language language, CEFR level, Book source) {
        Book book = new Book();
        book.setEditionSlug(slug);
        book.setWorkSlug("novel");
        book.setSourceHash("a".repeat(64));
        book.setTitle("Novel");
        book.setAuthor("Author");
        book.setPublicationYear(1818);
        book.setLanguage(language);
        book.setOriginalLanguage(Language.EN);
        book.setCefrLevel(level);
        book.setEditionType(source == null ? "original" : "adaptation");
        book.setOriginalBook(source);
        return books.saveAndFlush(book);
    }
}
