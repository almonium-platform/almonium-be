package com.almonium.learning.fluency;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.fluency.FluencyExercises.Profile;
import com.almonium.learning.fluency.FluencyService.Attempt;
import com.almonium.learning.fluency.FluencyService.Feedback;
import com.almonium.learning.inference.LearnerGuardrails;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@SkipLogging
public class FluencyReviewService {
    private final FluencyReviewRepository repo;

    public record Exercise(String pattern, String kind, String practice) {
        private boolean valid() {
            return pattern != null
                    && pattern.matches("[a-z][a-z0-9-]{1,62}[a-z0-9]")
                    && pattern.contains("-")
                    && !pattern.contains("--")
                    && LearnerGuardrails.prose(kind, 80)
                    && LearnerGuardrails.prose(practice, 400);
        }
    }

    public List<String> patterns(UUID learner) {
        return repo.patterns(learner);
    }

    public List<FluencyService.Review> suggestions(UUID learner, Profile profile) {
        return repo.suggestions(learner, profile);
    }

    public void forget(UUID learner, UUID id) {
        repo.forget(learner, id);
    }

    @Transactional
    public void record(UUID learner, Profile profile, Attempt attempt, Feedback result) {
        if (Boolean.TRUE.equals(result.applied())
                && attempt.focus() != null
                && attempt.source() != null
                && attempt.pattern() != null
                && result.fixes().stream().noneMatch(fix -> attempt.pattern().equals(fix.pattern()))) {
            repo.mastered(learner, attempt.source(), profile.bridge().name(), attempt.pattern());
        }
        // Rewording a translation or imitation still belongs to the same exercise.
        String input = attempt.source() == null || attempt.source().isBlank() ? attempt.text() : attempt.source();
        observe(
                learner,
                profile.bridge(),
                profile.level(),
                input,
                result.fixes().stream()
                        .map(fix -> new Exercise(fix.pattern(), fix.kind(), fix.practice()))
                        .toList());
    }

    public void recordChat(UUID learner, Language bridge, CEFR level, String text, Exercise exercise) {
        observe(learner, bridge, level, text, List.of(exercise));
    }

    private void observe(UUID learner, Language bridge, CEFR level, String input, List<Exercise> exercises) {
        if (exercises.isEmpty()) return;
        String normalized = LearnerGuardrails.normalized(input)
                .toLowerCase(Locale.ROOT)
                .replaceAll("[\\p{P}\\s]+", " ")
                .strip();
        if (normalized.isEmpty()) return;
        UUID fingerprint = UUID.nameUUIDFromBytes((learner + ":" + normalized).getBytes(StandardCharsets.UTF_8));
        exercises.stream()
                .filter(Exercise::valid)
                .sorted(Comparator.comparing(Exercise::pattern))
                .forEach(exercise -> repo.observe(learner, bridge, level, exercise, fingerprint));
    }
}
