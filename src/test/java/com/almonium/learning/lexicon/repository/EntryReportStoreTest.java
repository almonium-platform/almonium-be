package com.almonium.learning.lexicon.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.almonium.config.PostgresContainer;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.door.Dictionary.Reported;
import com.almonium.learning.lexicon.door.Dictionary.Standing;
import com.almonium.learning.lexicon.dto.response.EntryReportGroup;
import com.almonium.learning.lexicon.model.enums.EntryReportReason;
import com.almonium.learning.lexicon.repository.EntryReportStore.NewReport;
import com.almonium.learning.lexicon.repository.EntryReportStore.Target;
import com.almonium.learning.lexicon.service.EntryReportService;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

/** The dictionary reports against the real schema: how the queue groups and orders them, and resolving. */
@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Sql(scripts = "classpath:db/add-users.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class EntryReportStoreTest {
    static final UUID JOHN = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1");
    static final UUID JANE = UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf");

    @Autowired
    JdbcTemplate jdbc;

    EntryReportStore store;
    final Map<Reported, Standing> standings = new HashMap<>();
    final Instant now = Instant.parse("2026-11-17T12:00:00Z");

    @BeforeEach
    void setUp() {
        store = new EntryReportStore(new NamedParameterJdbcTemplate(jdbc));
    }

    @Test
    void groupsOpenReportsBySenseAndReasonWithTheMostCommonWordFirst() {
        UUID rare = UUID.randomUUID();
        UUID common = UUID.randomUUID();
        UUID rareSense = UUID.randomUUID();
        UUID commonSense = UUID.randomUUID();
        standings.put(new Reported("de", "Kerl", rareSense), new Standing("a bloke", new BigDecimal("3.00"), 1));
        Standing house = new Standing("a building to live in", new BigDecimal("5.50"), 2);
        standings.put(new Reported("de", "Haus", commonSense), house);
        standings.put(new Reported("de", "Haus", null), new Standing(null, new BigDecimal("5.50"), 2));

        report("de", new Target(rare, "Kerl", 1), rareSense, EntryReportReason.WRONG_DEFINITION, JOHN, now);
        report("de", new Target(common, "Haus", 2), commonSense, EntryReportReason.BAD_EXAMPLE, JOHN, now);
        report(
                "de",
                new Target(common, "Haus", 2),
                commonSense,
                EntryReportReason.BAD_EXAMPLE,
                JANE,
                now.plusSeconds(5));
        report("de", new Target(common, "Haus", 2), null, EntryReportReason.WRONG_SOUND, JANE, now);

        List<EntryReportGroup> groups = queue();

        assertThat(groups)
                .extracting(EntryReportGroup::headword, EntryReportGroup::reason, EntryReportGroup::reports)
                .containsExactly(
                        org.assertj.core.groups.Tuple.tuple("Haus", EntryReportReason.BAD_EXAMPLE, 2L),
                        org.assertj.core.groups.Tuple.tuple("Haus", EntryReportReason.WRONG_SOUND, 1L),
                        org.assertj.core.groups.Tuple.tuple("Kerl", EntryReportReason.WRONG_DEFINITION, 1L));
        EntryReportGroup first = groups.getFirst();
        assertThat(first.language()).isEqualTo("DE");
        assertThat(first.definition()).isEqualTo("a building to live in");
        assertThat(first.reporters()).isEqualTo(2);
        assertThat(first.zipf()).isEqualByComparingTo(new BigDecimal("5.50"));
        assertThat(first.currentVersion()).isEqualTo(2);
        assertThat(groups.get(1).senseKey()).isNull();
        assertThat(store.openReports()).hasSize(4);
    }

    @Test
    void resolvesOneGroupIncludingAWordLevelOne() {
        UUID lexeme = UUID.randomUUID();
        UUID key = UUID.randomUUID();
        Target target = new Target(lexeme, "Haus", 1);
        report("de", target, null, EntryReportReason.WRONG_SOUND, JOHN, now);
        report("de", target, key, EntryReportReason.WRONG_SOUND, JOHN, now);

        assertThat(store.resolve("de", "Haus", null, EntryReportReason.WRONG_SOUND, now))
                .isEqualTo(1);
        assertThat(store.openGroups())
                .singleElement()
                .extracting(EntryReportGroup::senseKey)
                .isEqualTo(key);
        assertThat(store.resolve("de", "Haus", key, EntryReportReason.WRONG_SOUND, now))
                .isEqualTo(1);
        assertThat(store.openGroups()).isEmpty();
    }

    @Test
    void aReportIsKeptBesideTheAccountsAndOutlivesItsReporterWithoutTheirId() {
        UUID lexeme = UUID.randomUUID();
        report("de", new Target(lexeme, "Haus", 1), null, EntryReportReason.WRONG_SOUND, JOHN, now);
        report("de", new Target(lexeme, "Haus", 1), null, EntryReportReason.WRONG_SOUND, JANE, now);

        jdbc.update("delete from user_core where id = ?", JOHN);

        assertThat(jdbc.queryForList("select reporter_id from entry_report", UUID.class))
                .containsExactlyInAnyOrder(JANE, null);
        assertThat(store.openGroups()).hasSize(1);
    }

    /** The queue as an operator reads it: the store's groups with what the dictionary says of each now. */
    List<EntryReportGroup> queue() {
        Dictionary dictionary = mock(Dictionary.class);
        when(dictionary.standing(anyList()))
                .thenAnswer(asked -> asked.<List<Reported>>getArgument(0).stream()
                        .map(standings::get)
                        .toList());
        return new EntryReportService(store, dictionary, Clock.fixed(now, ZoneOffset.UTC)).queue();
    }

    void report(String language, Target target, UUID key, EntryReportReason reason, UUID reporter, Instant at) {
        store.insert(new NewReport(language, target, key, reason, null, "Das Haus ist alt.", "kafka-de", reporter), at);
    }
}
