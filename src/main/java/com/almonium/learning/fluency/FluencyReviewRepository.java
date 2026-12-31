package com.almonium.learning.fluency;

import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.fluency.FluencyExercises.Profile;
import com.almonium.learning.fluency.FluencyService.Fix;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
@SkipLogging
class FluencyReviewRepository {
    private final JdbcClient jdbc;

    public List<String> patterns(UUID learner) {
        return jdbc.sql("""
                select pattern from fluency_review where learner_id = ?
                order by last_seen desc limit 24
                """).param(learner).query(String.class).list();
    }

    public List<FluencyService.Review> suggestions(UUID learner, Profile profile) {
        return jdbc.sql("""
                select id, kind, practice, pattern from fluency_review
                where learner_id = ? and bridge = ? and level = ? and cardinality(attempts) >= 2
                order by cardinality(attempts) desc, last_seen desc, id limit 3
                """)
                .params(learner, profile.bridge().name(), profile.level().name())
                .query((rs, row) -> new FluencyService.Review(
                        rs.getObject(1, UUID.class), rs.getString(2), rs.getString(3), rs.getString(4)))
                .list();
    }

    // The conflict check runs under the row lock. Retries and two tabs cannot promote a single example.
    public void observe(UUID learner, Profile profile, Fix fix, UUID attempt) {
        jdbc.sql("""
                insert into fluency_review as r (learner_id, pattern, bridge, level, kind, practice, attempts)
                values (?, ?, ?, ?, ?, ?, array[cast(? as uuid)])
                on conflict (learner_id, pattern) do update set
                    attempts = excluded.attempts || r.attempts[1:7], last_seen = now(),
                    bridge = excluded.bridge, level = excluded.level,
                    kind = excluded.kind, practice = excluded.practice
                where not (excluded.attempts[1] = any(r.attempts))
                """)
                .params(
                        learner,
                        fix.pattern(),
                        profile.bridge().name(),
                        profile.level().name(),
                        fix.kind(),
                        fix.practice(),
                        attempt)
                .update();
    }

    public void forget(UUID learner, UUID id) {
        jdbc.sql("delete from fluency_review where learner_id = ? and id = ?")
                .params(learner, id)
                .update();
    }

    public void mastered(UUID learner, String practice, String bridge, String pattern) {
        jdbc.sql("delete from fluency_review where learner_id = ? and practice = ? and bridge = ? and pattern = ?")
                .params(learner, practice, bridge, pattern)
                .update();
    }
}
