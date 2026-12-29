package com.almonium.auth.firebase.service;

import com.almonium.infra.email.model.enums.AuthEmailTemplateType;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.time.Duration;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class AuthEmailCooldown {
    private record Recipient(AuthEmailTemplateType type, String email) {}

    private final Cache<Recipient, Boolean> recipients = CacheBuilder.newBuilder()
            .maximumSize(10_000)
            .expireAfterWrite(Duration.ofMinutes(1))
            .build();
    private final Cache<UUID, Boolean> changes = CacheBuilder.newBuilder()
            .maximumSize(10_000)
            .expireAfterWrite(Duration.ofMinutes(1))
            .build();

    // Reserve before calling Firebase, even for unknown addresses. Rejections never extend the window.
    void reserve(AuthEmailTemplateType type, String normalizedEmail) {
        if (recipients.asMap().putIfAbsent(new Recipient(type, normalizedEmail), true) != null) {
            throw new AuthEmailRateLimitException();
        }
    }

    void reserveChange(UUID userId, String normalizedEmail) {
        if (changes.asMap().putIfAbsent(userId, true) != null) {
            throw new AuthEmailRateLimitException();
        }
        reserve(AuthEmailTemplateType.EMAIL_CHANGE, normalizedEmail);
    }
}
