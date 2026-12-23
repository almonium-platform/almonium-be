package com.almonium.infra.stats.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.almonium.config.PostgresContainer;
import com.almonium.infra.stats.controller.DiscoverDemandController;
import com.almonium.infra.stats.service.DiscoverDemandService;
import com.almonium.learning.book.controller.internal.StudioSignature;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
class DiscoverDemandTest {
    @Autowired
    JdbcTemplate jdbc;

    final StudioSignature signature = new StudioSignature("test");
    final long now = Instant.now().getEpochSecond();
    final String json = """
        {"days":7,"language":"EN","outcome":"ALL","repeated":true,"page":1}
        """;

    DiscoverDemandController controller() {
        var clock = Clock.fixed(Instant.parse("2026-12-24T01:00:00Z"), ZoneOffset.UTC);
        return new DiscoverDemandController(
                new DiscoverDemandService(new DiscoverDemandStore(jdbc), clock), signature, new ObjectMapper());
    }

    @Test
    void rejectsTamperingAndUnboundedWindows() {
        var controller = controller();
        byte[] body = json.replace("7", "91").getBytes();
        assertThatThrownBy(() -> controller.report(now, "bad", body))
                .isInstanceOfSatisfying(
                        ResponseStatusException.class,
                        e -> assertThat(e.getStatusCode().value()).isEqualTo(401));
        assertThatThrownBy(() -> controller.report(now, signature.sign(now, body), body))
                .isInstanceOfSatisfying(
                        ResponseStatusException.class,
                        e -> assertThat(e.getStatusCode().value()).isEqualTo(400));
    }

    @Test
    void ranksDistinctMissesAcrossDaysWithLatestOutcomeAndAllLanguagesInOverview() {
        jdbc.update("""
                insert into discover_lookup(language, translation_language, query, requester, created_at, answered_by, miss_kind, suggestion_indexed) values
                ('EN','FR','look up','a','2026-12-18 00:00Z','NOTHING','UNKNOWN',true),
                ('EN','FR','look up','a','2026-12-23 00:00Z','PROVIDER','UNKNOWN',true),
                ('EN','FR','look up','b','2026-12-24 00:00Z','NOTHING','UNKNOWN',true),
                ('EN','FR','later','a','2026-12-17 23:59Z','NOTHING','UNKNOWN',false),
                ('EN','FR','later','b','2026-12-23 00:00Z','NOTHING','UNKNOWN',false),
                ('EN','FR','later','c','2026-12-24 00:00Z','LEXICON',null,null),
                ('FR','EN','look up','b','2026-12-24 00:00Z','NOTHING','UNKNOWN',false)
                """);
        var controller = controller();
        var body = json.getBytes();
        var demand = controller.report(now, signature.sign(now, body), body).getBody();
        assertThat(demand.daily()).hasSize(4);
        assertThat(demand.rows()).singleElement().satisfies(row -> {
            assertThat(row.query()).isEqualTo("look up");
            assertThat(row.requesters()).isEqualTo(2);
            assertThat(row.misses()).isEqualTo(3);
            assertThat(row.outcome()).isEqualTo("INDEX_ONLY");
        });
        body = json.replace("true", "false").replace("ALL", "SERVED").getBytes();
        assertThat(controller
                        .report(now, signature.sign(now, body), body)
                        .getBody()
                        .rows())
                .singleElement()
                .satisfies(row -> {
                    assertThat(row.query()).isEqualTo("later");
                    assertThat(row.requesters()).isOne();
                });
    }
}
