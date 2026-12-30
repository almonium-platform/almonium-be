package com.almonium.card.deck.repository;

import com.almonium.card.deck.dto.StudyDecks.Draft;
import com.almonium.card.deck.dto.StudyDecks.Saved;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Repository
@RequiredArgsConstructor
public class StudyDeckRepository {
    private final JdbcTemplate jdbc;
    private final ObjectMapper mapper;

    public List<Saved> list(UUID learner) {
        return jdbc.query(
                "select id,title,rules from study_deck where learner_id=? order by updated_at desc, id",
                (row, i) -> new Saved(
                        row.getObject("id", UUID.class),
                        row.getString("title"),
                        mapper.readValue(row.getString("rules"), new TypeReference<Map<String, List<String>>>() {})),
                learner);
    }

    public Saved create(UUID learner, Draft draft) {
        UUID id = UUID.randomUUID();
        jdbc.update(
                "insert into study_deck(id,learner_id,title,rules) values (?,?,?,?::jsonb)",
                id,
                learner,
                draft.title().strip(),
                mapper.writeValueAsString(draft.rules()));
        return new Saved(id, draft.title().strip(), draft.rules());
    }

    public boolean update(UUID learner, UUID id, Draft draft) {
        return jdbc.update(
                        "update study_deck set title=?,rules=?::jsonb,updated_at=now() where id=? and learner_id=?",
                        draft.title().strip(),
                        mapper.writeValueAsString(draft.rules()),
                        id,
                        learner)
                == 1;
    }

    public boolean delete(UUID learner, UUID id) {
        return jdbc.update("delete from study_deck where id=? and learner_id=?", id, learner) == 1;
    }
}
