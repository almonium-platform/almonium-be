package com.almonium.learning.almo.service;

import com.almonium.card.core.model.entity.LearningItem;
import com.almonium.learning.inference.LearnerGuardrails;
import com.almonium.learning.inference.WordMatch;
import com.almonium.learning.review.model.ConfusionEdge;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

/** A model's draft must be checked before sending text, marking words or changing the review schedule. */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record AlmoDraft(
        String intent,
        String reply,
        String translation,
        List<WordUse> replyWords,
        List<WordUse> learnerWords,
        List<String> contrast,
        Confusion confusion,
        String memorySuggestion,
        String memoryScope,
        Mistake mistake) {

    public record Mistake(String before, String after, String pattern, String kind, String practice) {}

    public record WordUse(String entry, String surface) {}

    public record Confusion(String misused, String intended, String surface) {}

    static AlmoDraft redirect(String question) {
        return new AlmoDraft("redirect", question, "", List.of(), List.of(), List.of(), null, null, null, null);
    }

    static boolean canShow(String intent, String reply) {
        return ("conversation".equals(intent) || "practice".equals(intent)) && LearnerGuardrails.prose(reply, 500);
    }

    AlmoDraft checked(String learnerText, List<LearningItem> queue, List<ConfusionEdge> pairs, String fallback) {
        if (!canShow(intent, reply)
                || (translation != null && !translation.isBlank() && !LearnerGuardrails.prose(translation, 700))) {
            return redirect(fallback);
        }

        Set<String> entries = queue.stream().map(LearningItem::getEntry).collect(Collectors.toSet());
        var used = clean(learnerWords, learnerText, entries);
        boolean validPair = confusion != null
                && entries.contains(confusion.misused())
                && entries.contains(confusion.intended())
                && !confusion.misused().equals(confusion.intended())
                && isSurface(confusion.surface(), learnerText)
                && pairs.stream()
                        .anyMatch(edge -> edge.getSourceItem().getEntry().equals(confusion.intended())
                                && edge.getTargetItem().getEntry().equals(confusion.misused()));
        boolean marked =
                contrast != null && contrast.size() == 2 && contrast.stream().allMatch(form -> isSurface(form, reply));

        return new AlmoDraft(
                intent,
                reply.strip(),
                translation == null ? "" : translation.strip(),
                clean(replyWords, reply, entries),
                used,
                marked ? contrast : List.of(),
                validPair ? confusion : null,
                memorySuggestion,
                memoryScope,
                mistake);
    }

    private static List<WordUse> clean(List<WordUse> uses, String text, Set<String> entries) {
        if (uses == null) return List.of();
        return uses.stream()
                .filter(use -> use != null && entries.contains(use.entry()) && isSurface(use.surface(), text))
                .distinct()
                .limit(12)
                .toList();
    }

    private static boolean isSurface(String surface, String text) {
        return LearnerGuardrails.prose(surface, 80) && WordMatch.contains(text, surface);
    }
}
