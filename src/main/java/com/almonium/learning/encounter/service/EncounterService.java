package com.almonium.learning.encounter.service;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.encounter.dto.Encounter.*;
import com.almonium.learning.encounter.repository.EncounterStore;
import com.almonium.user.core.exception.BadUserRequestActionException;
import java.util.HashSet;
import java.util.Locale;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@SkipLogging
@RequiredArgsConstructor
public class EncounterService {
    private static final int PAGE_SIZE = 20;
    private final EncounterStore store;

    @Transactional
    public void record(UUID owner, Observation observation) {
        boolean display = observation.kind() == Kind.DISPLAYED;
        if (display && (observation.source() != Source.READER || observation.visit() == null)
                || !display
                        && (observation.visit() != null || observation.entries().size() != 1)) {
            throw new BadUserRequestActionException("Only visible reader words use a reading visit.");
        }
        var seen = new HashSet<String>();
        for (String entry : observation.entries()) {
            String normalized = normalize(entry);
            if (seen.add(normalized)) store.add(owner, observation, entry.strip(), normalized);
        }
    }

    @Transactional(readOnly = true)
    public Page history(UUID owner, Language language, String entry, int offset) {
        var rows = store.history(owner, language, entry == null ? "" : normalize(entry), offset, PAGE_SIZE + 1);
        return new Page(rows.stream().limit(PAGE_SIZE).toList(), rows.size() > PAGE_SIZE);
    }

    private String normalize(String entry) {
        String word = entry.strip().toLowerCase(Locale.ROOT);
        if (word.isBlank() || word.length() > 255) throw new BadUserRequestActionException("Invalid word length.");
        return word;
    }
}
