package com.almonium.learning.cover.client;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import java.time.Duration;
import lombok.Getter;

/** Wikimedia, or this service's own line to it, has no room now: the work is asked again after {@link #retryAfter}. */
@Getter
public class WikimediaBusyException extends ApiIntegrationException {
    private final Duration retryAfter;

    public WikimediaBusyException(String message, Duration retryAfter) {
        super(message);
        this.retryAfter = retryAfter;
    }
}
