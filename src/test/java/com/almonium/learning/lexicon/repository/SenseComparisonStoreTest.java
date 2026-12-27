package com.almonium.learning.lexicon.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.config.PostgresContainer;
import com.almonium.learning.lexicon.dto.SenseComparisonSpendLine;
import com.almonium.learning.lexicon.repository.SenseComparisonStore.NewComparison;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.context.jdbc.Sql;

/** The comparison ledger against the real schema: one row per content, and the ceiling's count. */
@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Sql(scripts = "classpath:db/add-users.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class SenseComparisonStoreTest {
    static final UUID JOHN = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1");
    static final UUID JANE = UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf");

    @Autowired
    JdbcTemplate jdbc;

    SenseComparisonStore store;
    final Instant now = Instant.parse("2026-11-25T12:00:00Z");

    @BeforeEach
    void setUp() {
        store = new SenseComparisonStore(new NamedParameterJdbcTemplate(jdbc), Optional.empty());
    }

    @Test
    void stagingReusesAProductionAnswerWithoutChargingOrCopyingIt() {
        jdbc.execute("create temporary table published_sense_comparison(content_hash text, summary text)");
        jdbc.update("insert into published_sense_comparison values ('same', 'Shared'), ('local', 'Other')");
        var staging = new SenseComparisonStore(
                new NamedParameterJdbcTemplate(jdbc), Optional.of(new PublishedComparisons(JdbcClient.create(jdbc))));
        assertThat(staging.summary("same")).contains("Shared");
        assertThat(store.summary("same")).isEmpty();
        assertThat(staging.summary("missing")).isEmpty();
        assertThat(staging.boughtSince(JOHN, now.minusSeconds(60))).isZero();
        staging.insert(comparison("local", "Mine", JOHN, 30, 4), now);
        assertThat(staging.summary("local")).contains("Mine");
    }

    @Test
    void keepsOneRowPerContentAndCountsWhatAMemberBoughtInTheWindow() {
        store.insert(comparison("hash-1", "First.", JOHN, 300, 40), now.minusSeconds(3600));
        store.insert(comparison("hash-1", "Second, dropped.", JANE, 300, 40), now);
        store.insert(comparison("hash-2", "Another.", JOHN, 200, 30), now.minusSeconds(2 * 86_400));

        assertThat(store.summary("hash-1")).contains("First.");
        assertThat(store.summary("nope")).isEmpty();
        assertThat(store.boughtSince(JOHN, now.minusSeconds(86_400))).isEqualTo(1);
        assertThat(store.boughtSince(JANE, now.minusSeconds(86_400))).isZero();
        assertThat(store.spendBetween(now.minusSeconds(3 * 86_400), now.plusSeconds(1)))
                .isEqualTo(List.of(new SenseComparisonSpendLine("gpt-4.1-mini", 2, 500, 70)));
    }

    @Test
    void aComparisonOutlivesTheAccountThatAskedForItAndWhoAskedGoesWithTheAccount() {
        store.insert(comparison("hash-1", "First.", JOHN, 300, 40), now);

        assertThat(store.boughtSince(JOHN, now.minusSeconds(60))).isEqualTo(1);

        jdbc.update("delete from user_core where id = ?", JOHN);

        assertThat(jdbc.queryForObject("select count(*) from sense_comparison_request", Integer.class))
                .isZero();
        assertThat(store.summary("hash-1")).contains("First.");
    }

    private static NewComparison comparison(String hash, String summary, UUID user, int prompt, int completion) {
        return new NewComparison(
                hash, UUID.randomUUID(), UUID.randomUUID(), "uk", summary, "gpt-4.1-mini", prompt, completion, user);
    }
}
