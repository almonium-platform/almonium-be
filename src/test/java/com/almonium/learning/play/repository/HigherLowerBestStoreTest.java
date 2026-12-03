package com.almonium.learning.play.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.play.dto.response.HigherLowerBest;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

/** A member's best run of Higher or Lower against the real schema. Which words a batch holds is the dictionary's. */
@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Sql(scripts = "classpath:db/add-users.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class HigherLowerBestStoreTest {
    static final UUID JOHN = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1");

    @Autowired
    JdbcTemplate jdbc;

    HigherLowerBestStore bests;

    @BeforeEach
    void setUp() {
        bests = new HigherLowerBestStore(new NamedParameterJdbcTemplate(jdbc));
    }

    @Test
    void keepsTheLongestRunPerLanguage() {
        assertThat(bests.lockBest(JOHN, Language.DE)).isEmpty();

        bests.keepLonger(JOHN, Language.DE, 6);
        bests.keepLonger(JOHN, Language.DE, 4);
        bests.keepLonger(JOHN, Language.FR, 2);

        assertThat(bests.lockBest(JOHN, Language.DE)).contains(6);
        assertThat(bests.bests(JOHN))
                .containsExactly(new HigherLowerBest(Language.DE, 6), new HigherLowerBest(Language.FR, 2));
    }
}
