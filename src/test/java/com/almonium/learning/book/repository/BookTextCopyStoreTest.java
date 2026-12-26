package com.almonium.learning.book.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.book.dto.response.BookText;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookTextCopyStore.Key;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

/** The kept pages against the real schema. */
@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
class BookTextCopyStoreTest {
    static final Instant NOON = Instant.parse("2026-12-24T12:00:00Z");
    static final Key ALONE = new Key("kidnapped-en");
    static final Key PAIR = new Key("kidnapped-de", "kidnapped-en");

    @Autowired
    JdbcTemplate jdbc;

    @Autowired
    TestEntityManager entities;

    BookTextCopyStore store;

    @BeforeEach
    void setUp() {
        store = new BookTextCopyStore(new NamedParameterJdbcTemplate(jdbc));
        jdbc.update("update book set withdrawn_at = now()");
    }

    @Test
    void aPageStudioSaidToKeepStaysAndIsNotAskedForAgainAtOnce() {
        assertThat(store.holds(ALONE)).isFalse();
        store.save(ALONE, page("let out"), NOON.minusSeconds(600));
        assertThat(store.holds(ALONE)).isTrue();
        assertThat(store.holds(PAIR)).isFalse();

        store.kept(ALONE, NOON);

        var kept = store.find(ALONE).orElseThrow();
        assertThat(new String(kept.text().html(), StandardCharsets.UTF_8)).isEqualTo("let out");
        assertThat(kept.checkedAt()).isEqualTo(NOON);
        assertThat(store.changedAt().get("kidnapped-en")).isEqualTo(NOON.minusSeconds(600));
    }

    @Test
    void keepsTheLatestPageOfEachEditionAndPair() {
        store.save(ALONE, page("old"), NOON.minusSeconds(60));
        store.save(ALONE, page("„neu“"), NOON);
        store.save(PAIR, page("both"), NOON);

        var kept = store.find(ALONE).orElseThrow();
        assertThat(new String(kept.text().html(), StandardCharsets.UTF_8)).isEqualTo("„neu“");
        assertThat(kept.text().etag()).isEqualTo(page("„neu“").etag());
        assertThat(kept.checkedAt()).isEqualTo(NOON);
        assertThat(store.find(new Key("kidnapped-de"))).isEmpty();

        store.delete(PAIR);
        assertThat(store.find(PAIR)).isEmpty();
        assertThat(store.find(ALONE)).isPresent();
    }

    @Test
    void aChangedEditionIsDueOnEveryPageItAppearsOnAndAWithdrawnOneIsGoneFromAll() {
        Key other = new Key("emma-en");
        store.save(ALONE, page("one"), NOON);
        store.save(PAIR, page("both"), NOON);
        store.save(other, page("emma"), NOON);

        assertThat(store.markDue("kidnapped-en")).containsExactlyInAnyOrder(ALONE, PAIR);
        assertThat(store.find(PAIR).orElseThrow().checkedAt()).isEqualTo(Instant.EPOCH);
        assertThat(store.find(other).orElseThrow().checkedAt()).isEqualTo(NOON);

        store.deleteAllOf("kidnapped-en");
        assertThat(store.find(ALONE)).isEmpty();
        assertThat(store.find(PAIR)).isEmpty();
        assertThat(store.find(other)).isPresent();
    }

    @Test
    void datesAnEditionByWhenItsTextLastDifferedAndNotByWhenItWasAsked() {
        store.save(ALONE, page("one"), NOON);
        store.save(ALONE, page("one"), NOON.plusSeconds(60));
        store.save(PAIR, page("both"), NOON);
        assertThat(store.changedAt()).containsExactly(java.util.Map.entry("kidnapped-en", NOON));

        store.save(ALONE, page("two"), NOON.plusSeconds(120));
        assertThat(store.changedAt()).containsExactly(java.util.Map.entry("kidnapped-en", NOON.plusSeconds(120)));
    }

    @Test
    void asksForMissingPagesFirstThenOldOnesAndNeverForWithdrawnBooks() {
        publish("old");
        publish("fresh");
        publish("missing");
        publish("withdrawn").setWithdrawnAt(NOON);
        entities.flush();
        store.save(new Key("old"), page("x"), NOON.minusSeconds(60));
        store.save(new Key("fresh"), page("x"), NOON);

        assertThat(store.nextDue(NOON)).contains(new Key("missing"));
        store.save(new Key("missing"), page("x"), NOON);
        assertThat(store.nextDue(NOON)).contains(new Key("old"));
        store.save(new Key("old"), page("x"), NOON);
        assertThat(store.nextDue(NOON)).isEmpty();
    }

    private Book publish(String slug) {
        Book book = new Book();
        book.setEditionSlug(slug);
        book.setWorkSlug(slug);
        book.setTitle(slug);
        book.setAuthor("Author");
        book.setSourceHash("a".repeat(64));
        book.setPublicationYear(1886);
        book.setLanguage(Language.EN);
        book.setOriginalLanguage(Language.EN);
        book.setCefrLevel(CEFR.B2);
        book.setEditionType("original");
        return entities.persist(book);
    }

    private static BookText page(String html) {
        return BookText.of(html.getBytes(StandardCharsets.UTF_8));
    }
}
