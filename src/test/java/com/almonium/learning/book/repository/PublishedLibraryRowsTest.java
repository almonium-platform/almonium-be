package com.almonium.learning.book.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.config.PostgresContainer;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.jdbc.core.simple.JdbcClient;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
class PublishedLibraryRowsTest {
    @Autowired
    JdbcClient jdbc;

    @Test
    void sendsOnlyShelfAndRequestedWorksWithTheirSeries() {
        var rows = new PublishedLibraryRows(jdbc);
        UUID id = UUID.randomUUID();
        jdbc.sql("""
          insert into catalog_work (id,title,wikidata_id,series_wikidata_id,production_status,updated_at)
          values (?, 'First', 'Q1','Q123','FREE',now()),(gen_random_uuid(),'Second','Q2','Q123','FREE',now()),
          (gen_random_uuid(),'Unrelated','Q3',null,'FREE',now())
          """).param(id).update();
        var shelf = rows.shelf(List.of("Q1"));
        assertThat(shelf.works()).contains("First", "Second").doesNotContain("Unrelated");
        assertThat(shelf.works()).isEqualTo(rows.works(List.of(id)));
        assertThat(rows.sources(List.of(id))).isEqualTo("[]");
    }
}
