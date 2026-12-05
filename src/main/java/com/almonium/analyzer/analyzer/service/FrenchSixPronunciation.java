package com.almonium.analyzer.analyzer.service;

import com.almonium.analyzer.analyzer.dto.DiscoverPronunciationResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverSenseResponse;
import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.lexicon.door.Dictionary;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/** Passage rules for the cardinal six in metropolitan French. The written explanations are display copy. */
final class FrenchSixPronunciation {
    private FrenchSixPronunciation() {}

    private static final Pattern SIX = Pattern.compile("(?U)\\bsix\\b");
    private static final Pattern NEXT = Pattern.compile("(?U)^\\s++([\\p{L}\\p{M}’'‐‑-]++)");

    static List<DiscoverPronunciationResponse> mark(
            Dictionary dictionary,
            Language language,
            String entry,
            String context,
            UUID senseId,
            List<DiscoverSenseResponse> senses,
            List<DiscoverPronunciationResponse> readings) {
        if (language != Language.FR || !"six".equalsIgnoreCase(entry) || context == null) return readings;
        var numeral = senses.stream()
                .filter(s -> "NUM".equals(s.partOfSpeech()) && (senseId == null || senseId.equals(s.key())))
                .map(DiscoverSenseResponse::index)
                .toList();
        if (numeral.isEmpty()) return readings;
        String ipa = expectedIpa(context, dictionary);
        if (ipa == null) return readings;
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

    private static String expectedIpa(String passage, Dictionary dictionary) {
        String sentence = Normalizer.normalize(passage, Normalizer.Form.NFC).toLowerCase(Locale.ROOT);
        var word = SIX.matcher(sentence);
        if (!word.find()) return null;
        String before = sentence.substring(0, word.start());
        String after = sentence.substring(word.end());
        if (word.find() || before.endsWith("-") || before.endsWith("‑") || before.endsWith("‐")) return null;
        var next = NEXT.matcher(after);
        if (next.find()) {
            String following = next.group(1);
            try {
                // In e.g. “ils sont six à venir” the numeral stands independently before an infinitive.
                if (following.equals("à")) {
                    var complement = NEXT.matcher(after.substring(next.end()));
                    if (!complement.find()) return null;
                    String verb = complement.group(1);
                    boolean infinitive = dictionary.lookup("fr", verb).stream()
                            .flatMap(e -> e.lexemes().stream())
                            .anyMatch(l -> "VERB".equals(l.pos()) && verb.equals(l.lemma()));
                    return infinitive ? "sis" : null;
                }
                return switch (FrenchNounLiaison.before(dictionary, following)) {
                    case ALLOWED -> "siz";
                    case BLOCKED -> "si";
                    case UNKNOWN -> null;
                };
            } catch (ApiIntegrationException unavailable) {
                // An optional neighbor lookup should not discard the word sheet we already have.
                return null;
            }
        }
        if ((!before.isBlank() || !after.isBlank()) && after.stripLeading().matches("(?s)(?:[.,;:!?»”…)].*)?"))
            return "sis";
        return null;
    }
}
