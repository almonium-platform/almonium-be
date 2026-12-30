package com.almonium.learning.daily;

import static com.almonium.analyzer.translator.model.enums.Language.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.daily.repository.DailyReadStore;
import com.almonium.learning.daily.service.*;
import com.almonium.learning.inference.InferenceClient;
import com.almonium.user.core.model.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import java.time.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

@DataJpaTest(showSql = false)
@ImportTestcontainers(PostgresContainer.class)
@Import({DailyReadStore.class, DailyReadService.class, DailyReadWriter.class, LearnerFinder.class})
@Sql("classpath:db/add-users.sql")
@Sql(
        statements = {
            "insert into learner(id,user_id,language,self_reported_level,active,created_at) values (gen_random_uuid(),'01956ce2-34fa-71f2-97b1-dacd41dbaba1','EN','B1',true,now())",
            "insert into user_interest(user_id,interest_id) select '01956ce2-34fa-71f2-97b1-dacd41dbaba1',id from interest where name = 'Travel' on conflict do nothing"
        })
class DailyReadTest {
    @TestConfiguration
    static class Config {
        @Bean
        ObjectMapper json() {
            return new ObjectMapper();
        }
    }

    private static final UUID JOHN = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1");
    private static final UUID JANE = UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf");

    @Autowired
    EntityManager em;

    @Autowired
    DailyReadService reads;

    @Autowired
    DailyReadStore store;

    @MockitoBean
    InferenceClient model;

    private InferenceClient.Completion story() {
        return new InferenceClient.Completion("""
            {"title":"Last stop","interest":"Travel","paragraphs":["Scarce rain kept the bus moving.","We watched the train pass."]}
            """, "sample", 30, 45);
    }

    @Test
    void oneIssueAcrossDevicesWithPrivateHistoryAndVerifiedWords() {
        var john = em.find(User.class, JOHN);
        var jane = em.find(User.class, JANE);
        em.createNativeQuery("""
           insert into card(id,public_id,owner_id,learner_id,language,entry,normalized_form,created_at,updated_at,due_at)
           select gen_random_uuid(),gen_random_uuid(),user_id,id,'EN',word,word,now(),now(),now() from learner
           cross join (values ('scarce'),('rain'),('bus'),('ain')) words(word) where user_id = :john and language='EN'
           """).setParameter("john", JOHN).executeUpdate();
        assertThat(reads.shelf(john, EN, 0).today()).isNull();
        verifyNoInteractions(model);
        when(model.complete(any(), any(), any(), any())).thenReturn(story());
        var issue = reads.create(john, EN, 0, true);
        assertThat(issue.passage().words()).containsExactlyInAnyOrder("scarce", "rain", "bus");
        assertThat(issue.passage().interest()).isEqualTo("Travel");
        assertThat(reads.create(john, EN, 0, false)).isEqualTo(issue);
        verify(model)
                .complete(
                        any(),
                        any(),
                        contains("B1"),
                        argThat(input -> input.getFirst().content().contains("scarce")));
        assertThat(reads.history(john, EN, true, null).items()).isEmpty();
        reads.bookmark(john, EN, issue.id(), true);
        assertThat(reads.history(john, EN, true, null).items()).hasSize(1);
        assertThat(reads.open(john, EN, issue.id()).bookmarked()).isTrue();
        assertThat(reads.history(jane, EN, false, null).items()).isEmpty();
        assertThatThrownBy(() -> reads.open(jane, EN, issue.id())).isInstanceOf(EntityNotFoundException.class);
        assertThatThrownBy(() -> reads.bookmark(john, FR, issue.id(), false))
                .isInstanceOf(EntityNotFoundException.class);
        assertThat(store.spendBetween(Instant.EPOCH, Instant.now().plusSeconds(10)))
                .hasSize(1);
    }

    @Test
    void malformedAnswerIsMeteredAndRetryUsesOnlyInterests() {
        var john = em.find(User.class, JOHN);
        when(model.complete(any(), any(), any(), any()))
                .thenReturn(new InferenceClient.Completion("{}", "sample", 10, 2), story());
        assertThatThrownBy(() -> reads.create(john, EN, 0, false)).isInstanceOf(ResponseStatusException.class);
        assertThat(reads.history(john, EN, false, null).items()).isEmpty();
        var result = reads.create(john, EN, 0, false);
        assertThat(result.passage().queueRequested()).isFalse();
        assertThat(result.passage().words()).isEmpty();
        assertThat(store.spendBetween(Instant.EPOCH, Instant.now().plusSeconds(10))
                        .getFirst()
                        .requests())
                .isEqualTo(2);
    }

    @Test
    void noInterestsOrQueueStillGiveALevelledStory() {
        em.createNativeQuery("delete from user_interest where user_id = :john")
                .setParameter("john", JOHN)
                .executeUpdate();
        var john = em.find(User.class, JOHN);
        when(model.complete(any(), any(), any(), any())).thenReturn(story());
        var result = reads.create(john, EN, 0, true).passage();
        assertThat(result.interest()).isNull();
        assertThat(result.queueRequested()).isTrue();
        assertThat(result.words()).isEmpty();
        assertThat(result.level().name()).isEqualTo("B1");
    }

    @Test
    void providerOutageDoesNotSpendTheLastAttemptOrCreateAStory() {
        var john = em.find(User.class, JOHN);
        var rejected = new ApiIntegrationException("429 credit_balance_exhausted");
        var invalid = new InferenceClient.Completion("{}", "sample", 10, 2);
        when(model.complete(any(), any(), any(), any()))
                .thenReturn(invalid, invalid)
                .thenThrow(rejected, rejected)
                .thenReturn(story());
        for (int status : List.of(502, 502, 503, 503)) {
            assertThatThrownBy(() -> reads.create(john, EN, 0, true))
                    .isInstanceOf(ResponseStatusException.class)
                    .hasMessageContaining(String.valueOf(status));
        }
        assertThat(reads.history(john, EN, false, null).items()).isEmpty();
        assertThat(reads.create(john, EN, 0, true).passage().title()).isEqualTo("Last stop");
        assertThat(store.spendBetween(Instant.EPOCH, Instant.now().plusSeconds(10))
                        .getFirst()
                        .requests())
                .isEqualTo(3);
    }

    @Test
    void inFlightRequestCannotBeDuplicatedAndFailuresAreBounded() {
        var john = em.find(User.class, JOHN);
        var day = reads.shelf(john, EN, 0).day();
        for (int i = 0; i < 3; i++) {
            var id = UUID.randomUUID();
            assertThat(store.claim(id, JOHN, EN, day)).isPresent();
            assertThatThrownBy(() -> reads.create(john, EN, 0, true))
                    .isInstanceOf(ResponseStatusException.class)
                    .hasMessageContaining("409");
            store.meter(id, story());
            store.release(id);
        }
        assertThatThrownBy(() -> reads.create(john, EN, 0, true))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("429");
        verifyNoInteractions(model);
    }
}
