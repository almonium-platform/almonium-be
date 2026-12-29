package com.almonium.auth.firebase.service;

import static com.almonium.infra.email.model.enums.AuthEmailTemplateType.EMAIL_VERIFICATION;
import static com.almonium.infra.email.model.enums.AuthEmailTemplateType.PASSWORD_RESET;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

class AuthEmailCooldownTest {
    @Test
    void concurrentRequestsReserveOnlyOneSendPerActionAndRecipient() {
        AuthEmailCooldown cooldown = new AuthEmailCooldown();
        long accepted = IntStream.range(0, 32)
                .parallel()
                .filter(i -> {
                    try {
                        cooldown.reserve(PASSWORD_RESET, "learner@example.com");
                        return true;
                    } catch (AuthEmailRateLimitException ignored) {
                        return false;
                    }
                })
                .count();
        assertThat(accepted).isOne();
        cooldown.reserve(EMAIL_VERIFICATION, "learner@example.com");
        cooldown.reserve(PASSWORD_RESET, "other@example.com");
    }
}
