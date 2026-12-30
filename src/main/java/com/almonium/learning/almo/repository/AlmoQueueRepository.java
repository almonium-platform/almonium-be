package com.almonium.learning.almo.repository;

import com.almonium.card.core.model.entity.LearningItem;
import com.almonium.user.core.model.entity.Learner;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.transaction.annotation.Transactional;

public interface AlmoQueueRepository extends Repository<LearningItem, UUID> {
    /** Limit the words before joining their translations so a word with several meanings takes one slot. */
    @Transactional(readOnly = true)
    default List<LearningItem> words(Learner owner, Instant now, int cap) {
        List<UUID> ids = firstIds(owner, now, Limit.of(cap));
        if (ids.isEmpty()) return List.of();
        var byId = withTranslations(owner, ids).stream()
                .collect(Collectors.toMap(LearningItem::getId, Function.identity()));
        return ids.stream().filter(byId::containsKey).map(byId::get).toList();
    }

    /** Due first, then the most recently saved, including words with no scheduled review yet. */
    @Query("""
            select i.id from LearningItem i
            where i.owner = :owner and i.leech = false
            order by case when i.dueAt <= :now then i.dueAt else null end asc nulls last,
                     i.createdAt desc, i.id
            """)
    List<UUID> firstIds(Learner owner, Instant now, Limit limit);

    @Query("""
            select i from LearningItem i left join fetch i.translations
            where i.owner = :owner and i.id in :ids
            """)
    List<LearningItem> withTranslations(Learner owner, List<UUID> ids);
}
