package com.almonium.learning.lexicon.migration;

import java.util.Set;
import org.springframework.boot.sql.init.dependency.AbstractBeansOfTypeDatabaseInitializerDetector;

/**
 * Tells Spring Boot that {@link LexiconMigration} prepares the database, so the entity manager and every JDBC
 * template are created after it, as they are after Liquibase's own bean. Its order puts it behind that bean. It is
 * named in META-INF/spring.factories.
 */
public class LexiconMigrationDetector extends AbstractBeansOfTypeDatabaseInitializerDetector {

    @Override
    protected Set<Class<?>> getDatabaseInitializerBeanTypes() {
        return Set.of(LexiconMigration.class);
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
