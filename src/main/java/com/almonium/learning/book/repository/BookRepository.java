package com.almonium.learning.book.repository;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookDetailsProjection;
import com.almonium.learning.book.model.entity.BookMiniProjection;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface BookRepository extends JpaRepository<Book, UUID> {
    Optional<Book> findByEditionSlug(String editionSlug);

    @EntityGraph("Book.shelf")
    List<Book> findShelfBy();

    @EntityGraph("Book.shelf")
    List<Book> findByEditionSlugIn(List<String> editionSlugs);

    boolean existsByEditionSlug(String editionSlug);

    // Native, so it sees withdrawn rows too: publishing an edition again must
    // revive the book readers already have progress on, not duplicate it.
    @Query(value = "select * from book where edition_slug = :editionSlug", nativeQuery = true)
    Optional<Book> findAnyByEditionSlug(String editionSlug);

    /** The floor is a verdict on the work, shared by all its editions in every language. */
    @Modifying
    @Query("""
            update Book b set b.adaptsTo = :floor
            where b.workSlug = :workSlug and b.withdrawnAt is null and b.adaptsTo is distinct from :floor
            """)
    int updateAdaptationFloor(String workSlug, CEFR floor);

    @EntityGraph("Book.shelf")
    List<Book> findByLanguage(Language language);

    record Byline(UUID id, String workSlug, Language language, Language originalLanguage, String author) {}

    List<Byline> findAllBy();

    /** A republication while the names were being fetched wins. */
    @Transactional
    @Modifying
    @Query("""
            update Book b set b.author = :name where b.id = :id and b.author = :previous
              and b.language = :language and b.workSlug = :workSlug and b.withdrawnAt is null
            """)
    int replaceAuthor(UUID id, String workSlug, Language language, String previous, String name);

    record ShelfEdition(String workSlug, String editionSlug, String title, Language language) {}

    List<ShelfEdition> findDistinctByWorkSlugIn(Collection<String> workSlugs);

    /** What Discover says about the book a sentence comes from, and the work the rights check needs. */
    record ExampleEdition(
            String editionSlug, String workSlug, String title, String author, CEFR cefrLevel, String editionType) {
        public boolean translation() {
            return "machine_translation".equals(editionType) || "human_translation".equals(editionType);
        }
    }

    /** One query for every edition asked for; withdrawn and unknown slugs are simply absent. */
    List<ExampleEdition> findExampleEditionsByEditionSlugIn(Collection<String> editionSlugs);

    /** Shared HTML has no reader location. Only quote works with no country or worldwide block. */
    @Query("""
            select b.editionSlug, b.workSlug, b.title, b.author, b.cefrLevel, b.editionType
            from Book b
            where b.editionSlug in :slugs and b.language = :language and b.workSlug is not null
              and b.editionType in ('original', 'adaptation', 'human_translation', 'machine_translation')
              and not exists (select 1 from WorkRightsBlock block where block.workSlug = b.workSlug)
            """)
    List<ExampleEdition> findWorldwideExampleEditions(Collection<String> slugs, Language language);

    /** Every edition of a work, whatever its language; the caller matches the author. */
    List<Book> findByWorkSlug(String workSlug);

    /** "By the same author" starts with the catalogue surname, which can be in another script. */
    @Query("""
            select b from Book b
            where locate(lower(:name), lower(b.author)) > 0
               or exists (select w.id from CatalogWork w
                          where w.workSlug = b.workSlug and locate(lower(:name), lower(w.authorDisplay)) > 0)
            order by b.title
            """)
    List<Book> findByAuthorContainingIgnoreCaseOrderByTitleAsc(String name);

    /** Every work on the shelf, once. */
    @Query("select distinct b.workSlug from Book b where b.workSlug is not null")
    List<String> findWorkSlugs();

    // Withdrawn translations are already invisible here, so this counts only the
    // ones that would be left pointing at a book nobody can read.
    @Query("select count(t) from Book t where t.originalBook.id = :bookId")
    long countTranslationsOf(UUID bookId);

    // Source links also connect adaptations. The type identifies a translation, and a fluent
    // companion may be another translation of the same work in a different language.
    String EDITION_FLAGS = """
               case when exists (select 1 from Book t where t.workSlug = b.workSlug and t.language <> b.language)
                    then true else false end as hasTranslation,
               case when b.editionType in ('machine_translation', 'human_translation') then true else false end as isTranslation
        """;
    String TRANSLATION_FILTER = """
        and (:includeTranslations = true or b.editionType not in ('machine_translation', 'human_translation'))
        """;

    @Query("""
        select b.id as id,
               b.editionSlug as editionSlug,
               b.workSlug as workSlug,
               b.title as title,
               b.author as author,
               b.publicationYear as publicationYear,
               b.coverUrl as coverUrl,
               b.wordCount as wordCount,
               b.language as language,
               b.cefrLevel as cefrLevel,
               b.levelProvisional as levelProvisional,
               b.adaptsTo as adaptsTo,
               b.editionType as editionType,
               b.literaryRegister as literaryRegister,
               b.spelling as spelling,
               bp.onShelf as onShelf,
               bp.openedAt as openedAt,
               bp.finishedAt as finishedAt,
               bp.progressPercentage as progressPercentage,
               bp.currentChapter as currentChapter,
               b.chapterCount as chapterCount,
               b.outline as outline,
               b.sample as sample,
        """ + EDITION_FLAGS + """
        from Book b
        join LearnerBookProgress bp on b.id = bp.book.id
        where bp.learner.id = :learnerId
        and b.language = :language
        """ + TRANSLATION_FILTER + """
        order by bp.lastReadAt desc
    """)
    List<BookDetailsProjection> findBooksInProgressByLearner(
            UUID learnerId, Language language, boolean includeTranslations);

    @Query("""
        select b.id as id,
               b.editionSlug as editionSlug,
               b.workSlug as workSlug,
               b.title as title,
               b.author as author,
               b.publicationYear as publicationYear,
               b.coverUrl as coverUrl,
               b.wordCount as wordCount,
               b.language as language,
               b.cefrLevel as cefrLevel,
               b.levelProvisional as levelProvisional,
               b.adaptsTo as adaptsTo,
               b.editionType as editionType,
               b.literaryRegister as literaryRegister,
               b.spelling as spelling,
               null as progressPercentage,
               null as currentChapter,
               b.chapterCount as chapterCount,
               b.outline as outline,
               b.sample as sample,
        """ + EDITION_FLAGS + """
        from Book b
        where b.language = :language
        """ + TRANSLATION_FILTER + """
        and not exists (
            select 1 from LearnerBookProgress lbp
            where lbp.book.id = b.id
            and lbp.learner.id = :learnerId
        )
        and not exists (
            select 1 from BookFavorite bf
            where bf.book.id = b.id
            and bf.learner.id = :learnerId
        )
        order by b.title asc
    """)
    List<BookDetailsProjection> findAvailableBooks(Language language, UUID learnerId, boolean includeTranslations);

    @Query("""
        select b.id as id,
               b.editionSlug as editionSlug,
               b.workSlug as workSlug,
               b.title as title,
               b.author as author,
               b.publicationYear as publicationYear,
               b.coverUrl as coverUrl,
               b.wordCount as wordCount,
               b.language as language,
               b.cefrLevel as cefrLevel,
               b.levelProvisional as levelProvisional,
               b.adaptsTo as adaptsTo,
               b.editionType as editionType,
               b.literaryRegister as literaryRegister,
               b.spelling as spelling,
               bp.progressPercentage as progressPercentage,
               bp.currentChapter as currentChapter,
               b.chapterCount as chapterCount,
               b.outline as outline,
               b.sample as sample,
        """ + EDITION_FLAGS + """
        from Book b
        join BookFavorite bf on b.id = bf.book.id
        left join LearnerBookProgress bp on b.id = bp.book.id and bp.learner.id = :learnerId
        where bf.learner.id = :learnerId
        and b.language = :language
        """ + TRANSLATION_FILTER + """
        order by b.title asc
    """)
    List<BookDetailsProjection> findFavoriteBooks(Language language, UUID learnerId, boolean includeTranslations);

    @Query("""
        select b.id as id,
               b.editionSlug as editionSlug,
               b.workSlug as workSlug,
               b.title as title,
               b.author as author,
               b.description as description,
               b.publicationYear as publicationYear,
               b.coverUrl as coverUrl,
               b.wordCount as wordCount,
               b.language as language,
               b.cefrLevel as cefrLevel,
               b.levelProvisional as levelProvisional,
               b.adaptsTo as adaptsTo,
               b.editionType as editionType,
               b.literaryRegister as literaryRegister,
               case when ob.id is not null then ob.language else b.language end as originalLanguage,
               case when ob.id is not null then ob.id else b.id end as originalId,
               case when ob.id is not null and ob.title <> b.title then ob.title else null end as originalTitle,
               b.translator as translator,
               b.vocabulary as vocabulary,
               b.spelling as spelling,
               b.spellingUpdated as spellingUpdated,
               (select bp.onShelf from LearnerBookProgress bp
                where bp.book.id = b.id and bp.learner.id = :learnerId) as onShelf,
               (select bp.progressPercentage from LearnerBookProgress bp
                where bp.book.id = b.id and bp.learner.id = :learnerId) as progressPercentage,
               (select bp.currentChapter from LearnerBookProgress bp
                where bp.book.id = b.id and bp.learner.id = :learnerId) as currentChapter,
               b.chapterCount as chapterCount,
               b.outline as outline,
               b.sample as sample,
        """ + EDITION_FLAGS + """
        from Book b
        left join b.originalBook ob
        where b.id = :bookId
    """)
    Optional<BookDetailsProjection> findBookDtoById(UUID bookId, UUID learnerId);

    @Query("""
            select b.id as id, b.editionSlug as editionSlug, b.language as language,
                   b.editionType as editionType, cast(b.cefrLevel as string) as cefrLevel,
                   b.literaryRegister as literaryRegister,
                   source.editionSlug as sourceEditionSlug, b.editionNote as editionNote,
                   b.vocabulary as vocabulary, b.spelling as spelling, b.sample as sample
            from Book b
            left join b.originalBook source
            where b.workSlug = (select selected.workSlug from Book selected where selected.id = :bookId)
            order by b.language, b.cefrLevel, b.editionSlug
        """)
    List<BookMiniProjection> findAvailableLanguagesForBook(UUID bookId);
}
