package com.almonium.analyzer.analyzer.service;

import com.almonium.analyzer.analyzer.dto.DiscoverPronunciationResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverSenseResponse;
import com.almonium.analyzer.translator.model.enums.Language;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

/** Passage rules for the cardinal six in metropolitan French. The written explanations are display copy. */
final class FrenchSixPronunciation {
    private FrenchSixPronunciation() {}

    private static final Pattern SIX = Pattern.compile("(?U)\\bsix\\b");
    private static final Pattern NEXT = Pattern.compile("(?U)^\\s+([\\p{L}\\p{M}]+)\\b");
    // A known counted noun establishes both the grammatical use and its liaison class.
    private static final Set<String> LIAISON =
            Set.of("amis", "amies", "ans", "arbres", "élèves", "enfants", "euros", "heures", "hommes", "oiseaux");
    private static final Set<String> NO_LIAISON = Set.of(
            "chats",
            "chiens",
            "femmes",
            "filles",
            "garçons",
            "héros",
            "jours",
            "livres",
            "maisons",
            "mois",
            "personnes",
            "semaines");

    static List<DiscoverPronunciationResponse> mark(
            Language language,
            String entry,
            String context,
            UUID senseId,
            List<DiscoverSenseResponse> senses,
            List<DiscoverPronunciationResponse> readings) {
        if (language != Language.FR || !"six".equalsIgnoreCase(entry) || context == null) return readings;
        String ipa = expectedIpa(context);
        if (ipa == null) return readings;
        var numeral = senses.stream()
                .filter(s -> "NUM".equals(s.partOfSpeech()) && (senseId == null || senseId.equals(s.key())))
                .map(DiscoverSenseResponse::index)
                .toList();
        var matches = readings.stream()
                .filter(r -> "fr-FR".equalsIgnoreCase(r.variety())
                        && r.ipa() != null
                        && ipa.equals(r.ipa().replace("/", "").replace("ˈ", ""))
                        && r.senses().stream().anyMatch(numeral::contains))
                .toList();
        if (matches.size() != 1) return readings;
        return readings.stream()
                .map(r -> r == matches.getFirst() ? r.matchedInContext() : r)
                .toList();
    }

    private static String expectedIpa(String passage) {
        String sentence = Normalizer.normalize(passage, Normalizer.Form.NFC).toLowerCase(Locale.ROOT);
        var word = SIX.matcher(sentence);
        if (!word.find()) return null;
        String before = sentence.substring(0, word.start());
        String after = sentence.substring(word.end());
        if (word.find() || before.endsWith("-") || before.endsWith("‑") || before.endsWith("‐")) return null;
        var next = NEXT.matcher(after);
        if (next.find()) {
            String noun = next.group(1);
            if (LIAISON.contains(noun)) return "siz";
            if (NO_LIAISON.contains(noun)) return "si";
        }
        if ((!before.isBlank() || !after.isBlank()) && after.stripLeading().matches("(?s)(?:[.,;:!?»”…)].*)?"))
            return "sis";
        return null;
    }
}
