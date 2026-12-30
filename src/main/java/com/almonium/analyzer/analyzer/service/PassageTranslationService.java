package com.almonium.analyzer.analyzer.service;

import com.almonium.analyzer.analyzer.repository.PassageTranslationRepository;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.analyzer.translator.service.GooglePassageTranslator;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class PassageTranslationService {
    static final int DAILY_CHARACTERS = 10_000;
    private final PassageTranslationRepository store;
    private final GooglePassageTranslator translator;
    private final ObjectMapper json;
    private final TransactionTemplate transaction;

    public record Translation(List<String> lines) {}

    /** A public lookup has no requester and can only read the cache. */
    public Translation translate(Language source, Language target, List<String> sentences, UUID requester) {
        if (source == target || sentences.isEmpty() || sentences.size() > 2000) throw invalid();
        int length = sentences.size() - 1;
        for (String sentence : sentences) {
            if (sentence == null || sentence.isBlank()) throw invalid();
            length += sentence.codePointCount(0, sentence.length());
            if (length > 2000) throw invalid();
        }
        var input = sentences.stream().map(String::strip).toList();
        String key = "google-v1/" + source + "/" + target + "/" + json.writeValueAsString(input);
        var cached = store.answer(key);
        if (cached.isPresent()) return json.readValue(cached.get(), Translation.class);
        if (requester == null) return new Translation(List.of());

        UUID request = UUID.randomUUID();
        int characters = input.stream()
                .mapToInt(line -> line.codePointCount(0, line.length()))
                .sum();
        // Commit the reservation before calling Google. Quota failures roll it back.
        boolean reserved = Boolean.TRUE.equals(transaction.execute(tx -> {
            store.lockMember(requester);
            if (!store.reserve(key, request, requester, characters)) return false;
            if (store.charactersToday(requester) > DAILY_CHARACTERS)
                throw new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS, "Daily translation limit reached");
            return true;
        }));
        if (!reserved) {
            return store.answer(key)
                    .map(answer -> json.readValue(answer, Translation.class))
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.CONFLICT, "Translation in progress"));
        }
        try {
            var result = translator.translate(source, target, input);
            Translation translation = new Translation(result.lines());
            store.save(request, json.writeValueAsString(translation), result.model());
            return translation;
        } catch (RuntimeException error) {
            store.release(request);
            throw error;
        }
    }

    private static ResponseStatusException invalid() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid passage or translation language");
    }
}
