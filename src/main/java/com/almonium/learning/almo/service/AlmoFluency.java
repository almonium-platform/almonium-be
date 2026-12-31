package com.almonium.learning.almo.service;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.fluency.FluencyReviewService;
import com.almonium.learning.inference.InferenceClient.Turn;
import com.almonium.learning.inference.LearnerGuardrails;
import com.almonium.learning.inference.WordMatch;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.repository.UserRepository;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/** Optional learning evidence. Failure here must never undo a delivered message or buy a second reply. */
@Component
@SkipLogging
@RequiredArgsConstructor
@Slf4j
class AlmoFluency {
    private static final Pattern QUOTE = Pattern.compile("[“”«»„「」\"‘]|(?:^|\\s)'[^']+'");
    // A lone label or a schema field name is not an exercise. Some scripts do not separate words.
    private static final Pattern SENTENCE = Pattern.compile(
            "\\p{L}\\S*\\s+\\S*\\p{L}|[\\p{IsHan}\\p{IsHiragana}\\p{IsKatakana}\\p{IsThai}\\p{IsLao}\\p{IsKhmer}\\p{IsMyanmar}]{2}");
    private final UserRepository users;
    private final FluencyReviewService reviews;

    record Context(UUID learner, Language bridge, CEFR level, List<String> patterns) {}

    Context prepare(UUID owner, Learner learner, Language requested) {
        try {
            var languages = users.findFluentLangsById(owner);
            Language target = learner.getLanguage();
            Language bridge = requested != null && languages.contains(requested) && requested != target
                    ? requested
                    : languages.stream().filter(l -> l != target).findFirst().orElse(target);
            return new Context(
                    learner.getId(),
                    bridge,
                    Objects.requireNonNullElse(learner.getSelfReportedLevel(), CEFR.B1),
                    reviews.patterns(learner.getId()));
        } catch (RuntimeException unavailable) {
            log.warn(
                    "Could not load fluency patterns for Almo ({})",
                    unavailable.getClass().getSimpleName());
            return null;
        }
    }

    void record(Context context, String text, List<Turn> history, AlmoDraft.Mistake mistake) {
        if (!AlmoMemoryService.safeText(text, 1200)
                || QUOTE.matcher(text).find()
                || !LearnerGuardrails.prose(mistake.before(), 120)
                || !text.contains(mistake.before())
                || !WordMatch.contains(text, mistake.before())
                || mistake.after() == null
                || (!mistake.after().isEmpty() && !LearnerGuardrails.prose(mistake.after(), 120))
                || mistake.before().strip().equalsIgnoreCase(mistake.after().strip())
                || !AlmoMemoryService.safeText(mistake.kind(), 80)
                || !AlmoMemoryService.safeText(mistake.practice(), 400)
                || !SENTENCE.matcher(mistake.practice()).find()
                || mistake.practice().codePoints().anyMatch(Character::isDigit)
                || WordMatch.contains(mistake.practice(), text)
                || WordMatch.contains(mistake.kind(), text)
                || history.stream()
                        .anyMatch(turn ->
                                turn.content().contains(mistake.practice().strip())
                                        || ("assistant".equals(turn.role())
                                                && turn.content().equalsIgnoreCase(text)))) return;
        try {
            reviews.recordChat(
                    context.learner(),
                    context.bridge(),
                    context.level(),
                    text,
                    new FluencyReviewService.Exercise(
                            mistake.pattern(),
                            mistake.kind().strip(),
                            mistake.practice().strip()));
        } catch (RuntimeException unavailable) {
            log.warn(
                    "Could not save fluency evidence from Almo ({})",
                    unavailable.getClass().getSimpleName());
        }
    }
}
