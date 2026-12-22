package com.almonium.analyzer.analyzer.service;

import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.PronunciationView;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * How a word begins for the word before it: with a vowel sound, with a consonant sound, or its entry does not say.
 * The entry's {@code initial} decides where it states one (French l'homme and le héros, l'oiseau and le ouistiti;
 * Italian l'hotel and la hall); otherwise the first sound of the word's transcription does. In French and Italian a
 * written h and a first sound of /j/, /w/ or /ɥ/ decide nothing by themselves, which is why those entries state it;
 * elsewhere such a sound is a consonant (a university, the one).
 */
enum WordStart {
    VOWEL,
    CONSONANT,
    UNKNOWN;

    private static final String VOWELS = "aeiouyɑɐɒæɛəɘɜɞɤɨɪɔɵœøʊʌʏɶɯɚɝ";
    private static final String GLIDES = "wjɥ";
    /** Where the first sound is not enough for a word in h or one that begins with a glide. */
    private static final Set<String> STATED_FOR_H_AND_GLIDES = Set.of("fr", "it");

    /**
     * The word that follows: every part of speech its spelling may be, and how it begins in each variety that says
     * it. {@code start} is how it begins where the varieties agree.
     */
    record Following(Set<String> partsOfSpeech, WordStart start, Map<String, WordStart> byVariety) {
        static final Following NOT_KNOWN = new Following(Set.of(), UNKNOWN, Map.of());

        WordStart in(String variety) {
            return byVariety.getOrDefault(variety, start);
        }
    }

    /**
     * What the dictionary says of {@code word} as it stands in a passage. A word with an apostrophe inside goes by
     * the part before it where that is a word (l'homme begins with l'), and as a whole otherwise (aujourd'hui).
     */
    static Following of(Dictionary dictionary, String language, String word) {
        int apostrophe = word.indexOf('\'');
        if (apostrophe > 0 && apostrophe < word.length() - 1) {
            Following head = read(dictionary, language, word.substring(0, apostrophe + 1));
            if (!head.partsOfSpeech().isEmpty()) return head;
        }
        Following whole = read(dictionary, language, word);
        int hyphen = word.indexOf('-');
        // A joined word the dictionary does not have begins as its first part does (porte-avions).
        return whole.partsOfSpeech().isEmpty() && hyphen > 0
                ? read(dictionary, language, word.substring(0, hyphen))
                : whole;
    }

    private static Following read(Dictionary dictionary, String language, String word) {
        List<LexemeView> lexemes =
                dictionary.lookup(language, word).map(entry -> entry.lexemes()).orElse(List.of());
        if (lexemes.isEmpty()) return Following.NOT_KNOWN;
        List<Map<String, WordStart>> starts =
                lexemes.stream().map(lexeme -> starts(language, lexeme, word)).toList();
        Set<String> varieties =
                starts.stream().flatMap(each -> each.keySet().stream()).collect(Collectors.toSet());
        Map<String, WordStart> byVariety = new LinkedHashMap<>();
        for (String variety : varieties) {
            Set<WordStart> said = new HashSet<>();
            for (var each : starts) {
                WordStart start = each.containsKey(variety) ? each.get(variety) : each.get("");
                if (start != null) said.add(start);
            }
            byVariety.put(variety, said.size() == 1 ? said.iterator().next() : UNKNOWN);
        }
        Set<WordStart> all = new HashSet<>(byVariety.values());
        byVariety.remove("");
        return new Following(
                lexemes.stream().map(LexemeView::pos).filter(Objects::nonNull).collect(Collectors.toSet()),
                all.size() == 1 ? all.iterator().next() : UNKNOWN,
                Map.copyOf(byVariety));
    }

    /** How one lexeme's word begins, by variety; under "" what its entry states for all of them. */
    private static Map<String, WordStart> starts(String language, LexemeView word, String surface) {
        boolean sameStart = word.lemma() != null && surface.regionMatches(true, 0, word.lemma(), 0, 1);
        Object stated = word.grammar() == null ? null : word.grammar().get("initial");
        // The entry speaks for its lemma's own start: yeux of œil goes by its own sound.
        if (stated != null && sameStart) {
            return Map.of(
                    "",
                    "Vowel".equals(stated)
                            ? VOWEL
                            : "Cons".equals(stated) || "Impure".equals(stated) ? CONSONANT : UNKNOWN);
        }
        var form = word.matchedForm();
        var formId = form != null && surface.equalsIgnoreCase(form.form()) ? form.id() : null;
        List<PronunciationView> sounds = word.pronunciations() == null
                ? List.of()
                : word.pronunciations().stream()
                        .filter(said -> said.phonemic() != null && said.variety() != null)
                        .toList();
        var own = sounds.stream()
                .filter(said -> formId != null && formId.equals(said.formId()))
                .toList();
        if (own.isEmpty()) {
            if (!sameStart) return Map.of("", UNKNOWN);
            own = sounds.stream()
                    .filter(said -> said.formId() == null
                            && (said.spelling() == null || said.spelling().equals(word.lemma())))
                    .toList();
        }
        if (own.isEmpty()) return Map.of("", UNKNOWN);
        boolean stating = STATED_FOR_H_AND_GLIDES.contains(language);
        boolean inH = surface.regionMatches(true, 0, "h", 0, 1);
        Map<String, Set<WordStart>> heard = new LinkedHashMap<>();
        for (var said : own) {
            heard.computeIfAbsent(said.variety(), variety -> new HashSet<>())
                    .add(stating && inH ? UNKNOWN : onset(said.phonemic(), stating));
        }
        Map<String, WordStart> starts = new LinkedHashMap<>();
        heard.forEach((variety, said) ->
                starts.put(variety, said.size() == 1 ? said.iterator().next() : UNKNOWN));
        return starts;
    }

    private static WordStart onset(String ipa, boolean glideDecidesNothing) {
        String bare = ipa.replaceFirst("^[/\\[(ˈˌ.‿\\s]+", "");
        if (bare.isEmpty() || !Character.isLetter(bare.codePointAt(0))) return UNKNOWN;
        char first = bare.charAt(0);
        if (VOWELS.indexOf(first) >= 0) return VOWEL;
        if (GLIDES.indexOf(first) >= 0) return glideDecidesNothing ? UNKNOWN : CONSONANT;
        return CONSONANT;
    }
}
