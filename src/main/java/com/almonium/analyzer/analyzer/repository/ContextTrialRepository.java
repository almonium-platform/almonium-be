package com.almonium.analyzer.analyzer.repository;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ContextTrialRepository {
    private final JdbcTemplate jdbc;

    public void lockMember(UUID user) {
        jdbc.queryForObject("select id from user_core where id = ? for update", UUID.class, user);
    }

    public int used(UUID user) {
        return Objects.requireNonNull(
                jdbc.queryForObject("select count(*) from context_trial where user_id = ?", Integer.class, user));
    }

    // Clients poll for two minutes. Studio won't restart a job until five minutes have elapsed.
    public Optional<UUID> recent(UUID user, String request) {
        return jdbc.queryForList("""
                select id from context_trial where user_id = ? and request_digest = sha256(convert_to(?, 'UTF8'))
                  and started_at > now() - interval '3 minutes'
                """, UUID.class, user, request).stream().findFirst();
    }

    public UUID reserve(UUID user, String request) {
        UUID id = UUID.randomUUID();
        jdbc.update("""
                insert into context_trial (id, user_id, request_digest) values (?, ?, sha256(convert_to(?, 'UTF8')))
                """, id, user, request);
        return id;
    }

    public void release(UUID id) {
        jdbc.update("delete from context_trial where id = ?", id);
    }
}
