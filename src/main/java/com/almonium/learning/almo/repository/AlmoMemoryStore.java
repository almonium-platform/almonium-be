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
        return jdbc.sql("select revision, enabled, notes from almo_memory where learner_id = ?")
                .param(learner)
                .query((rs, row) -> new AlmoMemory(
                        rs.getLong("revision"),
                        rs.getBoolean("enabled"),
                        List.of(json.readValue(rs.getString("notes"), String[].class))))
                .optional()
                .orElse(AlmoMemory.EMPTY);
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
}
