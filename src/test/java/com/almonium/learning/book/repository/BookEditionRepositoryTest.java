package com.almonium.learning.book.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookDetailsProjection;
import com.almonium.learning.book.model.entity.VocabularyProfile;
import com.almonium.learning.book.model.entity.VocabularyProfile.Coverage;
import com.almonium.learning.book.model.enums.EditionSpelling;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
class BookEditionRepositoryTest {
    @Autowired
    BookRepository books;

    @Autowired
    EntityManager entityManager;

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

    private BookDetailsProjection details(Book book, UUID learner) {
        return books.findBookDtoById(book.getId(), learner, List.of(Language.EN))
                .orElseThrow();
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
