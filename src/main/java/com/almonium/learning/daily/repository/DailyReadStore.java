package com.almonium.learning.daily.repository;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.almo.client.OpenAiChatClient.Completion;
import com.almonium.learning.daily.dto.DailyRead.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.*;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

@Repository
@SkipLogging
@RequiredArgsConstructor
public class DailyReadStore {
    private final JdbcClient jdbc;
    private final ObjectMapper json;

    public List<String> interests(UUID owner) {
        return jdbc.sql("""
            select i.name from interest i join user_interest ui on ui.interest_id = i.id
            where ui.user_id = ? order by i.name
            """).param(owner).query(String.class).list();
    }

    public List<Candidate> queue(UUID owner, Language language) {
        return jdbc.sql("""
            select entry, left(selected_sense, 120) as meaning from card
            where owner_id = ? and language = ? and not leech and length(trim(entry)) between 1 and 60
            order by (due_at <= now()) desc nulls last, consecutive_failures desc, due_at, created_at desc
            limit 16
            """)
                .params(owner, language.name())
                .query(Candidate.class)
                .list();
    }

    public Optional<Issue> find(UUID owner, Language language, LocalDate day, UUID id) {
        return jdbc.sql("""
            select id, day, bookmarked, passage from daily_read
            where user_id = ? and language = ? and passage is not null and
            """ + (id == null ? "day = ?" : "id = ?"))
                .params(owner, language.name(), id == null ? day : id)
                .query((rs, n) -> new Issue(
                        rs.getObject("id", UUID.class),
                        rs.getObject("day", LocalDate.class),
                        rs.getBoolean("bookmarked"),
                        json.readValue(rs.getString("passage"), Passage.class)))
                .optional();
    }

    public List<Summary> history(UUID owner, Language language, boolean saved, LocalDate before, int limit) {
        return jdbc.sql("""
            select id, day, title, bookmarked from daily_read
            where user_id = ? and language = ? and passage is not null and (not ? or bookmarked)
            and day < ? order by day desc limit ?
            """)
                .params(owner, language.name(), saved, before, limit)
                .query(Summary.class)
                .list();
    }

    // Claim the day atomically with no connection held while the model writes. A stale writer cannot replace a retry.
    // A released claim without a metered answer can reuse its attempt, even on the last try.
    // Expired claims still count because a writer may have died after the provider charged it.
    public Optional<Integer> claim(UUID id, UUID owner, Language language, LocalDate day) {
        return jdbc.sql("""
            insert into daily_read (id, user_id, language, day, started_at) values (?, ?, ?, ?, now())
            on conflict (user_id, language, day) do update
            set id = excluded.id, started_at = now(), attempts = daily_read.attempts +
                case when daily_read.started_at is null and not exists
                    (select from daily_read_usage where id = daily_read.id) then 0 else 1 end
            where daily_read.passage is null and (daily_read.attempts < 3 or
                (daily_read.started_at is null and not exists (select from daily_read_usage where id = daily_read.id)))
              and (daily_read.started_at is null or daily_read.started_at < now() - interval '2 minutes')
            returning attempts
            """)
                .params(id, owner, language.name(), day)
                .query(Integer.class)
                .optional();
    }

    public boolean exhausted(UUID owner, Language language, LocalDate day) {
        return jdbc.sql("""
            select exists(select from daily_read where user_id = ? and language = ? and day = ?
                and attempts >= 3 and (started_at is null or started_at < now() - interval '2 minutes'))
            """)
                .params(owner, language.name(), day)
                .query(Boolean.class)
                .single();
    }

    public void release(UUID id) {
        jdbc.sql("update daily_read set started_at = null where id = ? and passage is null")
                .param(id)
                .update();
    }

    public boolean publish(UUID id, Passage passage) {
        return jdbc.sql("update daily_read set title = ?, passage = cast(? as jsonb) where id = ? and passage is null")
                        .params(passage.title(), json.writeValueAsString(passage), id)
                        .update()
                == 1;
    }

    public boolean bookmark(UUID owner, Language language, UUID id, boolean saved) {
        return jdbc.sql("""
            update daily_read set bookmarked = ? where user_id = ? and language = ? and id = ? and passage is not null
            """).params(saved, owner, language.name(), id).update() == 1;
    }

    public void meter(UUID id, Completion answer) {
        jdbc.sql("insert into daily_read_usage (id, model, prompt_tokens, completion_tokens) values (?, ?, ?, ?)")
                .params(id, answer.model(), answer.promptTokens(), answer.completionTokens())
                .update();
    }

    public List<Usage> spendBetween(Instant since, Instant until) {
        return jdbc.sql("""
            select model, count(*) requests, sum(prompt_tokens) as input, sum(completion_tokens) as output
            from daily_read_usage where created_at >= ? and created_at < ? group by model
            """)
                .params(java.sql.Timestamp.from(since), java.sql.Timestamp.from(until))
                .query(Usage.class)
                .list();
    }
}
