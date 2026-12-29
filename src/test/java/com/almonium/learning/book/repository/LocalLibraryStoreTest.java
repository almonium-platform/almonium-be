package com.almonium.learning.book.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.config.PostgresContainer;
import com.almonium.learning.book.library.LibraryRead.Matches;
import com.almonium.learning.book.library.LibraryRead.Shelf;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.JdbcClient;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
class LocalLibraryStoreTest {
    @Autowired
    JdbcTemplate jdbc;

    @Test
    void readsPublishedIdsAndReplacesMetadataAndRightsWithoutRemovingWithdrawnIds() {
        var publisher = new PublishedLibraryRows(JdbcClient.create(jdbc));
        var store = new LocalLibraryStore(jdbc);
        var id = UUID.randomUUID();
        jdbc.update("""
            insert into book(id,title,author,publication_year,language,word_count,edition_slug,work_slug,
                source_hash,original_language,cefr_level,edition_type,sample)
            values(?, 'Emma','Jane Austen',1815,'EN',100,'emma-en','emma','abc','EN','B2','original',
                '{"chapters":1,"of":55,"next":2}')
            """, id);
        jdbc.update("insert into work_rights_block values ('emma','DE','OVERRIDE')");
        jdbc.update("insert into author_profile(person,name,dates,biography) values ('Q1','Jane Austen','','Writer')");
        Shelf shelf = publisher.shelf(List.of("Q1"));
        jdbc.update("delete from book where id=?", id);
        jdbc.update("delete from work_rights_block");
        store.replace(shelf);
        jdbc.update("update book set title='wrong' where id=?", id);
        store.replace(shelf);
        assertThat(jdbc.queryForObject("select title from book where id=?", String.class, id))
                .isEqualTo("Emma");
        assertThat(jdbc.queryForObject("select sample->>'of' from book where id=?", String.class, id))
                .isEqualTo("55");
        assertThat(jdbc.queryForObject("select country from work_rights_block where work_slug='emma'", String.class))
                .isEqualTo("DE");
        assertThat(jdbc.queryForObject("select biography from author_profile where person='Q1'", String.class))
                .isEqualTo("Writer");
        store.replace(new Shelf("[]", "[]", "[]", "[]", "[]", "[]", "[]"));
        assertThat(jdbc.queryForObject("select withdrawn_at is not null from book where id=?", Boolean.class, id))
                .isTrue();
    }

    @Test
    void catalogueCacheUsesThePublisherWorkAndSourceIds() {
        var publisher = new PublishedLibraryRows(JdbcClient.create(jdbc));
        var store = new LocalLibraryStore(jdbc);
        UUID work = UUID.randomUUID();
        UUID source = UUID.randomUUID();
        jdbc.update(
                "insert into catalog_work(id,title,production_status,updated_at) values (?,'Emma','FREE',now())", work);
        jdbc.update(
                "insert into catalog_text_source(id,catalog_work_id,kind,reference,translation) values (?,?,'GUTENBERG','1',false)",
                source,
                work);
        Matches page = new Matches(List.of(), publisher.works(List.of(work)), publisher.sources(List.of(work)));
        jdbc.update("delete from catalog_work where id=?", work);
        store.remember(page, work);
        store.remember(page, null);
        assertThat(jdbc.queryForObject(
                        "select catalog_work_id from catalog_text_source where id=?", UUID.class, source))
                .isEqualTo(work);
    }
}
