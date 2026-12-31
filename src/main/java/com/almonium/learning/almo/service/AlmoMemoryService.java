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
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.stream.Stream;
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
        var notes = clean(request.notes());
        var personal = clean(request.personalNotes());
        var current = store.read(learner.getId());
        if (!current.revision().equals(request.revision())
                || !current.personalRevision().equals(request.personalRevision())) {
            throw conflict();
        }
        if (!learner.isActive()
                && (!current.notes().containsAll(notes)
                        || !current.personalNotes().containsAll(personal)
                        || (request.enabled() && !current.enabled()))) {
            learners.requireActive(learner);
        }

        // Moving a note between scopes must succeed or roll back as a unit.
        long personalRevision = current.personalRevision();
        if (!personal.equals(current.personalNotes())) {
            if (!store.replacePersonal(user.getId(), personalRevision, personal)) throw conflict();
            personalRevision++;
        }
        var memory = new AlmoMemory(current.revision(), request.enabled(), notes, personalRevision, personal);
        if (!store.replace(learner.getId(), memory)) throw conflict();
        return new AlmoMemory(current.revision() + 1, request.enabled(), notes, personalRevision, personal);
    }

    private static ResourceConflictException conflict() {
        return new ResourceConflictException("Almo’s memory changed. Reload it before saving.");
    }

    private static List<String> clean(List<String> input) {
        var notes = input.stream().map(String::strip).toList();
        if (notes.stream().anyMatch(note -> !allowed(note))
                || notes.stream().map(AlmoMemoryService::key).distinct().count() != notes.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Use distinct short notes without contact details, links or instructions.");
        }
        return notes;
    }

    /** A suggestion is ephemeral. It must come directly from this learner's latest words. */
    static String suggestion(AlmoMemory memory, AlmoDraft draft, String learnerText) {
        String quote = draft.memorySuggestion();
        if (!memory.canSuggest() || !"conversation".equals(draft.intent()) || quote == null) return null;
        var target =
                switch (draft.memoryScope()) {
                    case "personal" -> memory.personalNotes();
                    case "language" -> memory.notes();
                    case null, default -> null;
                };
        if (target == null || target.size() >= AlmoMemory.MAX_NOTES) return null;
        String note = quote.strip();
        if (!allowed(note) || !learnerText.contains(note) || !WordMatch.contains(learnerText, note)) return null;
        return Stream.concat(memory.notes().stream(), memory.personalNotes().stream())
                        .anyMatch(saved -> key(saved).equals(key(note)))
                ? null
                : note;
    }

    private static boolean allowed(String note) {
        return safeText(note, AlmoMemory.MAX_LENGTH);
    }

    static boolean safeText(String note, int limit) {
        return LearnerGuardrails.prose(note, limit)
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
