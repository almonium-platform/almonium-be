package com.almonium.infra.stats.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.analyzer.analyzer.repository.DiscoverLookupLog;
import com.almonium.analyzer.analyzer.repository.DiscoverLookupLog.AnsweredBy;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.PostgresContainer;
import com.almonium.infra.stats.repository.LanguagePulseStore.LearnerCounts;
import com.almonium.infra.stats.repository.LanguagePulseStore.LookupCounts;
import com.almonium.infra.stats.repository.LanguagePulseStore.MissRow;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import com.almonium.learning.lexicon.model.enums.LexiconMissKind;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

/** The languages pulse's counts against the real schema: the lookup log as Discover writes it, and learners. */
@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Sql(scripts = "classpath:db/add-users.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class LanguagePulseStoreTest {
    static final UUID JOHN = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1");
    static final UUID JANE = UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf");

    @Autowired
    JdbcTemplate jdbc;

    LanguagePulseStore store;
    DiscoverLookupLog lookupLog;
    final Instant now = Instant.parse("2026-10-26T12:00:00Z");
    final Instant today = Instant.parse("2026-10-26T00:00:00Z");
    final Instant weekAgo = now.minus(Duration.ofDays(7));

    @BeforeEach
    void setUp() {
        store = new LanguagePulseStore(new NamedParameterJdbcTemplate(jdbc));
        lookupLog = new DiscoverLookupLog(jdbc);
    }

    @Test
    void countsLookupsTodayAndInTheWindowWithDistinctLookersAndLexiconAnswers() {
        lookup("Haus", Language.DE, AnsweredBy.LEXICON, "m:" + JOHN, now.minusSeconds(60));
        lookup("Ausgabe", Language.DE, AnsweredBy.PROVIDER, "m:" + JOHN, now.minus(Duration.ofDays(2)));
        lookup("ausgabe", Language.DE, AnsweredBy.NOTHING, "g:abc", now.minus(Duration.ofDays(3)));
        lookup("bloke", Language.EN, AnsweredBy.LEXICON, "g:abc", now.minus(Duration.ofDays(8)));

        assertThat(store.lookups(today, weekAgo)).containsExactly(new LookupCounts("DE", 1, 3, 2, 1));
    }

    @Test
    void ranksMissesByDistinctLookersAndLeavesLexiconAnswersOut() {
        lookup("Ausgabe", Language.DE, AnsweredBy.PROVIDER, "m:" + JOHN, now.minusSeconds(60));
        lookup("Ausgabe", Language.DE, AnsweredBy.PROVIDER, "g:abc", now.minusSeconds(60));
        lookup("Kerl", Language.DE, AnsweredBy.NOTHING, "g:abc", now.minusSeconds(60));
        lookup("Kerl", Language.DE, AnsweredBy.NOTHING, "g:abc", now.minusSeconds(60));
        lookup("Kerl", Language.DE, AnsweredBy.NOTHING, "g:abc", now.minusSeconds(60));
        lookup("Haus", Language.DE, AnsweredBy.LEXICON, "g:abc", now.minusSeconds(60));
        lookup("Brot", Language.DE, AnsweredBy.NOTHING, "g:abc", now.minusSeconds(60));

        assertThat(store.topMisses(weekAgo, 2))
                .containsExactly(new MissRow("DE", "ausgabe", 2, 2), new MissRow("DE", "kerl", 3, 1));
    }

    @Test
    void keepsDailyDemandWhenRawEventsExpireAndDeduplicatesAcrossOutcomes() {
        var indexed =
                new LexiconMiss(LexiconMissKind.NOT_WRITTEN, "look up", List.of(), LexiconMiss.Generation.ON_DEMAND);
        var approved =
                new LexiconMiss(LexiconMissKind.NOT_WRITTEN, "look up", List.of(), LexiconMiss.Generation.APPROVED);
        var yesterday = today.minusSeconds(1);
        lookupLog.log(" Look\u00a0 UP ", Language.EN, Language.DE, AnsweredBy.PROVIDER, indexed, "g:a", yesterday);
        lookupLog.log("look up", Language.EN, Language.FR, AnsweredBy.NOTHING, approved, "g:a", yesterday);
        lookup("look up", Language.EN, AnsweredBy.NOTHING, "g:b", yesterday);
        lookup("look up", Language.EN, AnsweredBy.LEXICON, "g:c", yesterday);
        lookup("look up", Language.EN, AnsweredBy.LEXICON, "g:a", today);
        lookup("look up", Language.DE, AnsweredBy.NOTHING, "g:a", today);
        lookup("a".repeat(101), Language.EN, AnsweredBy.NOTHING, "g:a", now);

        assertThat(jdbc.queryForObject(
                        "select count(*) from discover_lookup where member_id is not null or length(requester) <> 64",
                        Long.class))
                .isZero();
        assertThat(jdbc.queryForObject(
                        "select headword from discover_lookup where generation = 'APPROVED'", String.class))
                .isEqualTo("look up");
        var sql = "select * from discover_demand_daily order by day, language";
        var daily = jdbc.queryForList(sql);
        assertThat(daily).hasSize(3);
        assertThat(daily.getFirst())
                .containsEntry("query", "look up")
                .containsEntry("lookups", 4L)
                .containsEntry("requesters", 3L)
                .containsEntry("miss_requesters", 2L)
                .containsEntry("misses", 3L)
                .containsEntry("served", 1L)
                .containsEntry("provider_answers", 1L)
                .containsEntry("index_only", 1L)
                .containsEntry("on_demand", 1L)
                .containsEntry("approved_unwritten", 1L)
                .containsEntry("unexplained", 1L);
        lookupLog.archiveBefore(LocalDate.parse("2026-10-26"));
        lookupLog.archiveBefore(LocalDate.parse("2026-10-26"));
        assertThat(jdbc.queryForList(sql)).isEqualTo(daily);
        assertThat(jdbc.queryForObject("select count(*) from discover_lookup", Long.class))
                .isEqualTo(2L);
    }

    @Test
    void separatesAutocompleteOnlyWordsFromSpellingMisses() {
        var indexed = new LexiconMiss(LexiconMissKind.UNKNOWN, null, List.of(), null, true);
        var unknown = new LexiconMiss(LexiconMissKind.UNKNOWN, null, List.of());
        lookupLog.log("tukduan", Language.BIK, Language.EN, AnsweredBy.NOTHING, indexed, "g:a", now);
        lookupLog.log("tukduann", Language.BIK, Language.EN, AnsweredBy.NOTHING, unknown, "g:a", now);
        var rows = jdbc.queryForList("select * from discover_demand_daily order by query");
        assertThat(rows.getFirst())
                .containsEntry("index_only", 1L)
                .containsEntry("unknown", 0L)
                .containsEntry("on_demand", 0L);
        assertThat(rows.getLast()).containsEntry("index_only", 0L).containsEntry("unknown", 1L);
    }

    @Test
    void countsActiveLearnersAndThoseSeenRecently() {
        profile(JOHN, now.minusSeconds(60));
        profile(JANE, now.minus(Duration.ofDays(10)));
        learner(JOHN, "DE", true);
        learner(JANE, "DE", true);
        learner(JANE, "EN", false);

        assertThat(store.learners(today, weekAgo)).containsExactly(new LearnerCounts("DE", 2, 1, 1));
    }

    void lookup(String word, Language language, AnsweredBy answeredBy, String requester, Instant at) {
        lookupLog.log(word, language, Language.EN, answeredBy, null, requester, at);
    }

    void profile(UUID user, Instant lastSeen) {
        jdbc.update(
                "insert into profile (id, last_login, last_seen_at) values (?, now(), ?)"
                        + " on conflict (id) do update set last_seen_at = excluded.last_seen_at",
                user,
                Timestamp.from(lastSeen));
    }

    void learner(UUID user, String language, boolean active) {
        jdbc.update(
                "insert into learner (id, user_id, language, self_reported_level, active, created_at)"
                        + " values (?, ?, ?, 'A1', ?, now())",
                UUID.randomUUID(),
                user,
                language,
                active);
    }
}
