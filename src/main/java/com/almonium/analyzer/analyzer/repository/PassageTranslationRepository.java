package com.almonium.analyzer.analyzer.repository;

import com.almonium.learning.almo.client.OpenAiChatClient.Completion;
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

    // One buyer across both application slots. A crashed request can be replaced after two minutes.
    public boolean reserve(String key, UUID request) {
        return jdbc.update("""
                insert into passage_translation (digest, request_id) values (sha256(convert_to(?, 'UTF8')), ?)
                on conflict (digest) do update set request_id = excluded.request_id, started_at = now()
                where passage_translation.answer is null and passage_translation.started_at < now() - interval '2 minutes'
                """, key, request) == 1;
    }

    public void release(UUID request) {
        jdbc.update("delete from passage_translation where request_id = ? and answer is null", request);
    }

    public void save(UUID request, String answer, Completion completion) {
        jdbc.update("""
                update passage_translation set answer = ?, model = ?, prompt_tokens = ?, completion_tokens = ?
                where request_id = ?
                """, answer, completion.model(), completion.promptTokens(), completion.completionTokens(), request);
    }

    public record Spend(String model, long requests, long input, long output) {}

    public List<Spend> spendBetween(Instant since, Instant until) {
        return jdbc.query(
                """
                select model, count(*), sum(prompt_tokens), sum(completion_tokens)
                from passage_translation where started_at >= ? and started_at < ? and answer is not null
                group by model order by model
                """,
                (row, index) -> new Spend(row.getString(1), row.getLong(2), row.getLong(3), row.getLong(4)),
                Timestamp.from(since),
                Timestamp.from(until));
    }
}
