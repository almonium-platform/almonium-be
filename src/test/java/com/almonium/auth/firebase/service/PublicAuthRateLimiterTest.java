package com.almonium.auth.firebase.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import org.junit.jupiter.api.Test;

class PublicAuthRateLimiterTest {
    private final PublicAuthRateLimiter limiter = new PublicAuthRateLimiter();

    @Test
    void emailRequestsHaveAnIndependentClientBudget() {
        for (int attempt = 0; attempt < PublicAuthRateLimiter.MAX_ATTEMPTS; attempt++) {
            limiter.checkEmailRequests("192.0.2.1");
        }
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> limiter.checkEmailRequests("192.0.2.1"))
                .isInstanceOf(AuthEmailRateLimitException.class);
        limiter.checkEmailRequests("192.0.2.2");
        assertThat(limiter.tryAcquire("192.0.2.1")).isTrue();
    }

    @Test
    void limitsEachClientWithinSlidingWindow() {
        Instant now = Instant.parse("2026-08-29T12:00:00Z");

        for (int attempt = 0; attempt < PublicAuthRateLimiter.MAX_ATTEMPTS; attempt++) {
            assertThat(limiter.tryAcquire("192.0.2.1", now)).isTrue();
        }

        assertThat(limiter.tryAcquire("192.0.2.1", now)).isFalse();
        assertThat(limiter.tryAcquire("192.0.2.2", now)).isTrue();
        assertThat(limiter.tryAcquire("192.0.2.1", now.plus(PublicAuthRateLimiter.WINDOW)))
                .isTrue();
    }
}
