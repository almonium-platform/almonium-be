package com.almonium.learning.lexicon.migration;

import javax.sql.DataSource;
import liquibase.exception.LiquibaseException;
import liquibase.integration.spring.SpringLiquibase;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.core.io.ResourceLoader;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Runs the dictionary's changelog. The lexicon schema may be read by more than one environment, each with its own
 * accounts and cards beside it, so its change sets are recorded in the schema itself and not in an environment's
 * table: the first backend to start with a new change set applies it, the others find it done. Liquibase's lock,
 * kept in the same schema, makes two that start together take turns.
 *
 * <p>No default schema is set: the tables of the changelog name the lexicon themselves, and setting one would have
 * Liquibase change the search path of a connection the pooler hands to the next query.
 */
@RequiredArgsConstructor
public class LexiconMigration implements InitializingBean {
    public static final String CHANGELOG = "classpath:db/changelog/db.changelog-lexicon.yaml";
    public static final String SCHEMA = "lexicon";

    private final DataSource dataSource;
    private final ResourceLoader resourceLoader;
    private final String contexts;

    @Override
    public void afterPropertiesSet() throws LiquibaseException {
        refuseADictionaryWithoutItsRecord();
        SpringLiquibase liquibase = new SpringLiquibase();
        liquibase.setDataSource(dataSource);
        liquibase.setResourceLoader(resourceLoader);
        liquibase.setChangeLog(CHANGELOG);
        liquibase.setLiquibaseSchema(SCHEMA);
        liquibase.setContexts(contexts);
        liquibase.afterPropertiesSet();
    }

    /**
     * A lexicon schema that has its tables and no record of the change sets that made them would have every one of
     * them run again. That is the state of a dictionary made before it had a changelog of its own, seen by a backend
     * that did not make it: the one that did hands the record over when it starts (20261203-lexicon-history), so it
     * has to start with this release first. Nothing is touched before this is known.
     */
    private void refuseADictionaryWithoutItsRecord() {
        Boolean unrecorded = new JdbcTemplate(dataSource)
                .queryForObject(
                        "select to_regclass('lexicon.lexeme') is not null"
                                + " and to_regclass('lexicon.databasechangelog') is null",
                        Boolean.class);
        if (Boolean.TRUE.equals(unrecorded)) {
            throw new IllegalStateException(
                    "The lexicon schema has tables and no lexicon.databasechangelog. The backend whose changelog"
                            + " created them must start with this release first, to hand their record over.");
        }
    }
}
