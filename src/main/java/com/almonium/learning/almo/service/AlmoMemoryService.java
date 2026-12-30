package com.almonium.learning.almo.service;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.almo.dto.AlmoMemory;
import com.almonium.learning.almo.repository.AlmoMemoryStore;
import com.almonium.learning.inference.LearnerGuardrails;
import com.almonium.learning.inference.WordMatch;
import com.almonium.user.core.exception.ResourceConflictException;
import com.almonium.user.core.model.entity.User;
import java.util.Locale;
import java.util.regex.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@SkipLogging
@RequiredArgsConstructor
public class AlmoMemoryService {
    private static final Pattern CONTACT = Pattern.compile("@|://|www\\.", Pattern.CASE_INSENSITIVE);
    private final LearnerFinder learners;
    private final AlmoMemoryStore store;

    public AlmoMemory read(User user, Language language) {
        return store.read(learners.findLearner(user, language).getId());
    }

    @Transactional
    public AlmoMemory save(User user, Language language, AlmoMemory request) {
        var learner = learners.findLearner(user, language);
        var notes = request.notes().stream().map(String::strip).toList();
        if (notes.stream().anyMatch(note -> !allowed(note))
                || notes.stream().map(AlmoMemoryService::key).distinct().count() != notes.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Use distinct short notes without contact details, links or instructions.");
        }
        if (!learner.isActive()) {
            var current = store.read(learner.getId());
            if (!current.notes().containsAll(notes) || (request.enabled() && !current.enabled())) {
                learners.requireActive(learner);
            }
        }
        var memory = new AlmoMemory(request.revision(), request.enabled(), notes);
        if (!store.replace(learner.getId(), memory)) {
            throw new ResourceConflictException("Almo’s memory changed. Reload it before saving.");
        }
        return new AlmoMemory(request.revision() + 1, request.enabled(), notes);
    }

    /** A suggestion is ephemeral. It must come directly from this learner's latest words. */
    static String suggestion(AlmoMemory memory, AlmoDraft draft, String learnerText) {
        String quote = draft.memorySuggestion();
        if (!memory.canSuggest() || !"conversation".equals(draft.intent()) || quote == null) return null;
        String note = quote.strip();
        if (!allowed(note) || !learnerText.contains(note) || !WordMatch.contains(learnerText, note)) return null;
        return memory.notes().stream().anyMatch(saved -> key(saved).equals(key(note))) ? null : note;
    }

    private static boolean allowed(String note) {
        return LearnerGuardrails.prose(note, AlmoMemory.MAX_LENGTH)
                && !AlmoScope.redirect(note)
                && note.codePoints().filter(Character::isDigit).count() < 7
                && !CONTACT.matcher(LearnerGuardrails.normalized(note)).find();
    }

    private static String key(String note) {
        return LearnerGuardrails.normalized(note)
                .toLowerCase(Locale.ROOT)
                .replaceAll("\\s+", " ")
                .strip();
    }
}
