package com.almonium.learning.encounter.repository;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.encounter.dto.Encounter.*;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
@SkipLogging
@RequiredArgsConstructor
public class EncounterStore {
    private final JdbcClient jdbc;

    public void add(UUID userId, Observation observation, String entry, String normalized) {
        jdbc.sql("""
                insert into word_encounter(user_id, language, entry, normalized_form, source, kind,
                                           context, book_title, chapter, visit)
                select ?, ?, ?, ?, ?, ?, ?, ?, ?, ?
                where ? <> 'DISPLAYED' or exists (
                    select 1 from card where owner_id = ? and language = ? and normalized_form = ?)
                on conflict (user_id, visit, language, normalized_form, kind) do nothing
                """)
                .params(
                        userId,
                        observation.language().name(),
                        entry,
                        normalized,
                        observation.source().name(),
                        observation.kind().name(),
                        observation.context(),
                        observation.bookTitle(),
                        observation.chapter(),
                        observation.visit(),
                        observation.kind().name(),
                        userId,
                        observation.language().name(),
                        normalized)
                .update();
    }

    // Reading the evidence in place includes earlier sessions and honours card deletion. A game has no session.
    public List<Event> history(UUID owner, Language language, String word, int offset, int limit) {
        return jdbc.sql("""
                with kept as (
                    select id, entry, created_at, source_context, source_book_title, source_book_id,
                           source_place, source_chapter from card where owner_id = :owner and language = :language and (:word = '' or normalized_form = :word)
                )
                select id, happened_at as at, entry, source, kind, context, book_title, chapter,
                       null::text as outcome, null::text as intent, null::text as confused_with
                  from word_encounter
                 where user_id = :owner and language = :language and (:word = '' or normalized_form = :word)
                union all
                select id, created_at at time zone 'UTC', entry,
                       case when source_book_title is not null or source_book_id is not null then 'READER' else 'COLLECTION' end,
                       'SAVED', source_context, source_book_title,
                       coalesce(cast(source_place ->> 'chapter' as integer), source_chapter), null, null, null
                  from kept
                union all
                select r.id, r.reviewed_at, k.entry, 'REVIEW', 'REVIEWED', null, null, null,
                       r.outcome, r.intent, other.entry
                  from kept k join review_event r on r.learning_item_id = k.id
                  left join card other on other.id = r.confused_with_item_id and other.owner_id = :owner
                 where r.owner_id = :owner and r.session_id is not null
                order by 2 desc, 1 desc limit :limit offset :offset
                """)
                .param("owner", owner)
                .param("language", language.name())
                .param("word", word)
                .param("offset", offset)
                .param("limit", limit)
                .query(Event.class)
                .list();
    }
}
