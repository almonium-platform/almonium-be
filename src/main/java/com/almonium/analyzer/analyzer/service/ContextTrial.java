package com.almonium.analyzer.analyzer.service;

import com.almonium.analyzer.analyzer.repository.ContextTrialRepository;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.service.StudioClient;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.JsonNode;

@Service
@RequiredArgsConstructor
public class ContextTrial {
    private static final int LIMIT = 3;
    private final ContextTrialRepository trials;
    private final StudioClient studio;
    private final TransactionTemplate transaction;

    public int remaining(UUID user) {
        return Math.max(0, LIMIT - trials.used(user));
    }

    public ResponseEntity<JsonNode> resolve(
            UUID user, Language language, String text, String entry, Integer wordStart) {
        var cached = studio.cachedPassage(language, text, entry, wordStart);
        if ("completed".equals(status(cached))) return cached;

        // Retain only a digest, never the passage. The length disambiguates the word from its context.
        String request = language.name() + ":" + wordStart + ":" + entry.length() + ":" + entry + text;
        // Serialize reservations for this account only. Never hold the lock across a Studio call.
        UUID attempt = transaction.execute(tx -> {
            trials.lockMember(user);
            return trials.recent(user, request).orElseGet(() -> {
                if (remaining(user) == 0) {
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Context trial exhausted");
                }
                return trials.reserve(user, request);
            });
        });
        ResponseEntity<JsonNode> result;
        try {
            result = studio.resolvePassage(language, text, entry, wordStart);
        } catch (RuntimeException failure) {
            trials.release(attempt);
            throw failure;
        }
        if ("failed".equals(status(result))) trials.release(attempt);
        return result;
    }

    private static String status(ResponseEntity<JsonNode> response) {
        var body = response.getBody();
        return body == null ? "" : body.path("status").asString("");
    }
}
