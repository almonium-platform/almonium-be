package com.almonium.analyzer.analyzer.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.analyzer.repository.ContextTrialRepository;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.book.service.StudioClient;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Import({ContextTrial.class, ContextTrialRepository.class})
class ContextTrialTest {
    private static final UUID USER = UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ec01");

    @Autowired
    ContextTrial trial;

    @MockitoBean
    StudioClient studio;

    private ResponseEntity<JsonNode> result(String status) {
        return ResponseEntity.ok(new ObjectMapper().readTree("{\"status\":\"" + status + "\"}"));
    }

    @Test
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    void concurrentRequestsCannotOverspend(@Autowired JdbcTemplate jdbc) throws Exception {
        UUID user = UUID.randomUUID();
        jdbc.update("""
                insert into user_core (id, email, email_verified, username, registered, setup_step)
                values (?, 'trial@example.com', true, 'trial', now(), 'COMPLETED')
                """, user);
        when(studio.cachedPassage(any(), any(), any(), any())).thenReturn(result("unresolved"));
        when(studio.resolvePassage(any(), any(), any(), any())).thenReturn(result("pending"));
        try (var executor = Executors.newFixedThreadPool(6)) {
            var requests = IntStream.range(0, 6)
                    .mapToObj(i -> executor.submit(() -> {
                        try {
                            trial.resolve(user, Language.EN, "Read number " + i, "Read", null);
                            return 1;
                        } catch (ResponseStatusException exhausted) {
                            assertThat(exhausted.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
                            return 0;
                        }
                    }))
                    .toList();
            int accepted = 0;
            for (var request : requests) accepted += request.get();
            assertThat(accepted).isEqualTo(3);
            assertThat(trial.remaining(user)).isZero();
        } finally {
            jdbc.update("delete from user_core where id = ?", user);
        }
    }

    @Test
    @Sql("classpath:db/add-relationships.sql")
    void limitsFreshWordsAcrossLanguagesButNotPollsOrCachedResults() {
        when(studio.cachedPassage(any(), any(), any(), any())).thenReturn(result("unresolved"));
        when(studio.resolvePassage(any(), any(), any(), any())).thenReturn(result("pending"));
        trial.resolve(USER, Language.EN, "Read it.", "Read", null);
        trial.resolve(USER, Language.EN, "Read it.", "it", null);
        trial.resolve(USER, Language.ES, "Hola mundo.", "Hola", null);
        trial.resolve(USER, Language.ES, "Hola mundo.", "Hola", null);
        assertThat(trial.remaining(USER)).isZero();
        assertThat(trial.remaining(UUID.randomUUID())).isEqualTo(3);
        assertThatThrownBy(() -> trial.resolve(USER, Language.EN, "See it.", "See", null))
                .isInstanceOfSatisfying(
                        ResponseStatusException.class,
                        e -> assertThat(e.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN));
        var hit = result("completed");
        when(studio.cachedPassage(Language.EN, "See it.", "See", null)).thenReturn(hit);
        assertThat(trial.resolve(USER, Language.EN, "See it.", "See", null)).isEqualTo(hit);
        verify(studio, never()).resolvePassage(Language.EN, "See it.", "See", null);
    }

    @Test
    @Sql("classpath:db/add-relationships.sql")
    void repeatedWordsCountIndependentlyButPollsAreFree() {
        when(studio.cachedPassage(any(), any(), any(), any())).thenReturn(result("unresolved"));
        when(studio.resolvePassage(any(), any(), any(), any())).thenReturn(result("pending"));
        for (int position : new int[] {0, 5, 5}) {
            trial.resolve(USER, Language.EN, "bank bank", "bank", position);
        }
        assertThat(trial.remaining(USER)).isEqualTo(1);
    }

    @Test
    @Sql("classpath:db/add-relationships.sql")
    void releasesFailedAttempts() {
        when(studio.cachedPassage(any(), any(), any(), any())).thenReturn(result("unresolved"));
        when(studio.resolvePassage(any(), any(), any(), any()))
                .thenReturn(result("failed"))
                .thenThrow(new IllegalStateException());
        trial.resolve(USER, Language.EN, "Read it.", "Read", null);
        assertThatThrownBy(() -> trial.resolve(USER, Language.EN, "Read it.", "it", null))
                .isInstanceOf(IllegalStateException.class);
        assertThat(trial.remaining(USER)).isEqualTo(3);
    }
}
