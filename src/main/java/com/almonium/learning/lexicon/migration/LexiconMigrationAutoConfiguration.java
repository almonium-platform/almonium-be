package com.almonium.learning.lexicon.migration;

import javax.sql.DataSource;
import liquibase.integration.spring.SpringLiquibase;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.liquibase.autoconfigure.LiquibaseAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ResourceLoader;

/**
 * The dictionary's changelog runs after the environment's own: that one makes the lexicon schema where there is
 * none, and a database that ran the dictionary's change sets from it hands their record over there. Whatever reads
 * the database waits for both ({@link LexiconMigrationDetector}).
 *
 * <p>It is an auto-configuration, named under META-INF/spring beside Liquibase's own, so that it comes wherever
 * Liquibase does: the application, and every test that starts only the database layer.
 */
@AutoConfiguration(after = LiquibaseAutoConfiguration.class)
@ConditionalOnBean(SpringLiquibase.class)
public class LexiconMigrationAutoConfiguration {

    @Bean
    LexiconMigration lexiconMigration(
            SpringLiquibase liquibase,
            DataSource dataSource,
            ResourceLoader resourceLoader,
            @Value("${spring.liquibase.contexts:}") String contexts) {
        return new LexiconMigration(dataSource, resourceLoader, contexts);
    }
}
