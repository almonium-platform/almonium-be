package com.almonium.learning.fluency;

import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.fluency.FluencyExercises.Profile;
import com.almonium.learning.fluency.FluencyService.Attempt;
import com.almonium.learning.fluency.FluencyService.Feedback;
import com.almonium.learning.fluency.FluencyService.Fix;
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
class FluencyReviewService {
    private final FluencyReviewRepository repo;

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
        String normalized = LearnerGuardrails.normalized(input)
                .toLowerCase(Locale.ROOT)
                .replaceAll("[\\p{P}\\s]+", " ")
                .strip();
        if (normalized.isEmpty()) return;
        UUID fingerprint = UUID.nameUUIDFromBytes((learner + ":" + normalized).getBytes(StandardCharsets.UTF_8));
        result.fixes().stream()
                .filter(fix -> fix.practice() != null
                        && fix.pattern() != null
                        && fix.pattern().matches("[a-z][a-z0-9-]{1,62}[a-z0-9]")
                        && fix.pattern().contains("-")
                        && !fix.pattern().contains("--")
                        && LearnerGuardrails.prose(fix.kind(), 80))
                .sorted(Comparator.comparing(Fix::pattern))
                .forEach(fix -> repo.observe(learner, profile, fix, fingerprint));
    }
}
