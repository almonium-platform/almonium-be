package com.almonium.learning.almo.repository;

import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.almo.dto.AlmoMemory;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

@Repository
@SkipLogging
@RequiredArgsConstructor
public class AlmoMemoryStore {
    private final JdbcClient jdbc;
    private final ObjectMapper json;

    public AlmoMemory read(UUID learner) {
        return jdbc.sql("""
                select coalesce(m.revision, 0), coalesce(m.enabled, true), coalesce(m.notes, '[]'),
                       coalesce(p.revision, 0), coalesce(p.notes, '[]')
                from learner l
                left join almo_memory m on m.learner_id = l.id
                left join almo_personal_memory p on p.user_id = l.user_id
                where l.id = ?
                """)
                .param(learner)
                .query((rs, row) -> new AlmoMemory(
                        rs.getLong(1),
                        rs.getBoolean(2),
                        List.of(json.readValue(rs.getString(3), String[].class)),
                        rs.getLong(4),
                        List.of(json.readValue(rs.getString(5), String[].class))))
                .single();
    }

    /** Keep the revision even when the last note is removed. */
    public boolean replace(UUID learner, AlmoMemory memory) {
        String notes = json.writeValueAsString(memory.notes());
        if (memory.revision() == 0) {
            return jdbc.sql("""
                    insert into almo_memory (learner_id, revision, enabled, notes)
                    values (?, 1, ?, cast(? as jsonb)) on conflict (learner_id) do nothing
                    """).params(learner, memory.enabled(), notes).update() == 1;
        }
        return jdbc.sql("""
                update almo_memory set revision = revision + 1, enabled = ?, notes = cast(? as jsonb)
                where learner_id = ? and revision = ?
                """)
                        .params(memory.enabled(), notes, learner, memory.revision())
                        .update()
                == 1;
    }

    public boolean replacePersonal(UUID user, long revision, List<String> notes) {
        String data = json.writeValueAsString(notes);
        if (revision == 0) {
            return jdbc.sql("""
                    insert into almo_personal_memory (user_id, revision, notes)
                    values (?, 1, cast(? as jsonb)) on conflict (user_id) do nothing
                    """).params(user, data).update() == 1;
        }
        return jdbc.sql("""
                update almo_personal_memory set revision = revision + 1, notes = cast(? as jsonb)
                where user_id = ? and revision = ?
                """).params(data, user, revision).update() == 1;
    }
}
