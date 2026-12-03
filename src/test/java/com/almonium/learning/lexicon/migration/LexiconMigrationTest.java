package com.almonium.learning.lexicon.migration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.almonium.config.PostgresContainer;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.core.io.ResourceLoader;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/** The dictionary's changelog against PostgreSQL: where its record is kept, and the one state it refuses. */
@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Transactional(propagation = Propagation.NOT_SUPPORTED)
class LexiconMigrationTest {
    @Autowired
    DataSource dataSource;

    @Autowired
    ResourceLoader resourceLoader;

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void keepsItsRecordInTheLexiconSchemaAndTheEnvironmentsRecordHasNoneOfIt() {
        assertThat(count("select count(*) from lexicon.databasechangelog where id = '20261018-lexicon-tables'"))
                .isEqualTo(1);
        assertThat(count("select count(*) from databasechangelog where id = '20261018-lexicon-tables'"))
                .isZero();
        assertThat(count("select count(*) from lexicon.databasechangelog where id like 'create-user%'"))
                .isZero();
    }

    @Test
    void runningAgainChangesNothing() throws Exception {
        int before = count("select count(*) from lexicon.databasechangelog");
        new LexiconMigration(dataSource, resourceLoader, "test").afterPropertiesSet();
        assertThat(count("select count(*) from lexicon.databasechangelog")).isEqualTo(before);
    }

    @Test
    void refusesADictionaryThatHasTablesAndNoRecordOfWhatMadeThem() {
        jdbc.execute("alter table lexicon.databasechangelog rename to databasechangelog_aside");
        try {
            assertThatThrownBy(() -> new LexiconMigration(dataSource, resourceLoader, "test").afterPropertiesSet())
                    .isInstanceOf(IllegalStateException.class)
                    .hasMessageContaining("must start with this release first");
            assertThat(count("select count(*) from pg_tables where schemaname = 'lexicon'"
                            + " and tablename = 'databasechangelog'"))
                    .isZero();
        } finally {
            jdbc.execute("alter table lexicon.databasechangelog_aside rename to databasechangelog");
        }
    }

    private int count(String sql) {
        return jdbc.queryForObject(sql, Integer.class);
    }
}
