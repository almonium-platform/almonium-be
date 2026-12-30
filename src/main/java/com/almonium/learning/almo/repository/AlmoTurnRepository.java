package com.almonium.learning.almo.repository;

import com.almonium.learning.almo.dto.AlmoSpendLine;
import com.almonium.learning.almo.model.AlmoTurn;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface AlmoTurnRepository extends JpaRepository<AlmoTurn, UUID> {
    Optional<AlmoTurn> findByUserMessageId(String userMessageId);

    // One writer across tabs and deployment slots. A crashed writer's claim can be replaced,
    // but its old token can no longer finish or release its successor's turn.
    @Transactional
    @Modifying
    @Query(value = """
        insert into almo_turn(id, user_id, language, user_message_id, model, created_at)
        values (:id, :owner, :language, :message, 'pending', now())
        on conflict (user_message_id) do update set id = excluded.id, created_at = now()
        where almo_turn.user_id = excluded.user_id and almo_turn.language = excluded.language
          and almo_turn.reply_message_id is null and almo_turn.created_at < now() - interval '2 minutes'
        """, nativeQuery = true)
    int claim(UUID id, UUID owner, String language, String message);

    @Transactional
    @Modifying
    @Query("delete from AlmoTurn t where t.id = :id and t.replyMessageId is null")
    void release(UUID id);

    @Transactional
    @Modifying
    @Query("""
        update AlmoTurn t set t.replyMessageId = :reply, t.model = :model,
            t.promptTokens = :promptTokens, t.completionTokens = :completionTokens
        where t.id = :id and t.replyMessageId is null
        """)
    int finish(UUID id, String reply, String model, int promptTokens, int completionTokens);

    @Query(value = "select id from user_core where id = :owner for no key update", nativeQuery = true)
    UUID lockAccount(UUID owner);

    // The same two-minute lease as claim(). Read completed and pending turns in one snapshot.
    @Query(value = """
        select * from almo_turn where user_id = :owner and created_at > now() - interval '24 hours'
        and (reply_message_id is not null or created_at >= now() - interval '2 minutes')
        order by created_at desc
        """, nativeQuery = true)
    List<AlmoTurn> recent(UUID owner);

    @Query("""
            select new com.almonium.learning.almo.dto.AlmoSpendLine(
                t.model, count(t), coalesce(sum(t.promptTokens), 0L), coalesce(sum(t.completionTokens), 0L))
            from AlmoTurn t
            where t.replyMessageId is not null and t.createdAt >= :since and t.createdAt < :until
            group by t.model
            order by t.model
            """)
    List<AlmoSpendLine> spendBetween(Instant since, Instant until);
}
