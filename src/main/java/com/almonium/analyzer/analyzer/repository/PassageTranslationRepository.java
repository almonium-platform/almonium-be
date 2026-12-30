package com.almonium.analyzer.analyzer.repository;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PassageTranslationRepository {
    private final JdbcTemplate jdbc;

    public Optional<String> answer(String key) {
        return jdbc.queryForList("""
                select answer from passage_translation
                where digest = sha256(convert_to(?, 'UTF8')) and answer is not null
                """, String.class, key).stream().findFirst();
    }

    public void lockMember(UUID member) {
        jdbc.queryForObject("select id from user_core where id = ? for update", UUID.class, member);
    }

    public int charactersToday(UUID member) {
        return java.util.Objects.requireNonNull(jdbc.queryForObject("""
                select coalesce(sum(character_count), 0) from passage_translation
                where requested_by = ? and started_at > now() - interval '24 hours'
                  and (answer is not null or started_at > now() - interval '2 minutes')
                """, Integer.class, member));
    }

    // Only one caller pays, even across application slots. A crashed request expires after two minutes.
    public boolean reserve(String key, UUID request, UUID member, int characters) {
        return jdbc.update("""
                insert into passage_translation (digest, request_id, requested_by, character_count)
                values (sha256(convert_to(?, 'UTF8')), ?, ?, ?)
                on conflict (digest) do update set request_id = excluded.request_id, started_at = now(),
                    requested_by = excluded.requested_by, character_count = excluded.character_count
                where passage_translation.answer is null and passage_translation.started_at < now() - interval '2 minutes'
                """, key, request, member, characters) == 1;
    }

    public void release(UUID request) {
        jdbc.update("delete from passage_translation where request_id = ? and answer is null", request);
    }

    public void save(UUID request, String answer, String model) {
        jdbc.update(
                "update passage_translation set answer = ?, model = ? where request_id = ?", answer, model, request);
    }

    public record Spend(String model, long requests, long input, long output) {}

    public List<Spend> spendBetween(Instant since, Instant until) {
        return jdbc.query(
                """
                select model, count(*), sum(prompt_tokens), sum(completion_tokens)
                from passage_translation where started_at >= ? and started_at < ? and answer is not null
                  and prompt_tokens is not null
                group by model order by model
                """,
                (row, index) -> new Spend(row.getString(1), row.getLong(2), row.getLong(3), row.getLong(4)),
                Timestamp.from(since),
                Timestamp.from(until));
    }
}
