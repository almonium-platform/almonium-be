package com.almonium.learning.almo.service;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.properties.AlmoProperties;
import com.almonium.learning.almo.dto.AlmoAllowanceDto;
import com.almonium.learning.almo.dto.AlmoReplyDto;
import com.almonium.learning.almo.model.AlmoTurn;
import com.almonium.learning.almo.repository.AlmoTurnRepository;
import com.almonium.subscription.service.EffectiveAccessService;
import com.almonium.user.core.exception.ResourceConflictException;
import com.almonium.user.core.model.entity.User;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AlmoAllowanceService {
    private static final Duration DAY = Duration.ofDays(1);
    private final EffectiveAccessService access;
    private final AlmoProperties properties;
    private final AlmoTurnRepository turns;

    public AlmoAllowanceDto current(User user) {
        int limit =
                access.isPremium(user) ? properties.getDailyMessageCeiling() : properties.getFreeDailyMessageCeiling();
        return allowance(limit, turns.recent(user.getId()));
    }

    // Newest first. After a downgrade several turns may have to expire before one place opens.
    private static AlmoAllowanceDto allowance(int limit, List<AlmoTurn> recent) {
        var next = recent.stream()
                .filter(turn -> turn.getReplyMessageId() != null)
                .skip(limit - 1L)
                .findFirst()
                .map(turn -> turn.getCreatedAt().plus(DAY))
                .orElse(null);
        return new AlmoAllowanceDto(limit, next);
    }

    /** Serialize only the reservations for this account. Stream and Studio run outside this transaction. */
    @Transactional
    public Optional<AlmoReplyDto> reserve(UUID claim, UUID owner, Language language, String message, int limit) {
        turns.lockAccount(owner);
        int inserted = turns.claim(claim, owner, language.name(), message);
        var recent = turns.recent(owner);
        var allowance = allowance(limit, recent);
        if (inserted == 0) {
            var replyId = turns.findByUserMessageId(message)
                    .filter(turn -> owner.equals(turn.getUserId()) && language == turn.getLanguage())
                    .map(AlmoTurn::getReplyMessageId)
                    .orElse(null);
            return Optional.of(new AlmoReplyDto(replyId, false, allowance));
        }

        if (allowance.nextReplyAt() != null) {
            turns.release(claim);
            return Optional.of(new AlmoReplyDto(null, true, allowance));
        }
        if (recent.size() > limit) {
            // Roll back this claim. An in-flight reply may still fail, so do not promise a 24-hour wait.
            throw new ResourceConflictException("Almo is still finishing another reply");
        }
        return Optional.empty();
    }
}
