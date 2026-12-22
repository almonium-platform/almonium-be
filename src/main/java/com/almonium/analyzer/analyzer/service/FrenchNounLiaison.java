package com.almonium.analyzer.analyzer.service;

import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;

/** Whether a counted plural noun permits liaison with its preceding determiner in fr-FR. */
enum FrenchNounLiaison {
    ALLOWED,
    BLOCKED,
    UNKNOWN;
    private static final String IPA_VOWELS = "aeiouyɑɐɒæɛəɘɜɞɤɨɪɔɵœøʊʌʏɶɯɚ";

    static FrenchNounLiaison before(Dictionary dictionary, String surface) {
        var candidates = dictionary.lookup("fr", surface).stream()
                .flatMap(e -> e.lexemes().stream())
                .filter(l -> pluralNoun(l, surface))
                .toList();
        // The spelling index is consulted only after exact forms. A verb form can hide a regular plural.
        if (candidates.isEmpty() && surface.endsWith("s") && surface.length() > 1) {
            String singular = surface.substring(0, surface.length() - 1);
            candidates = dictionary.lookup("fr", singular).stream()
                    .flatMap(e -> e.lexemes().stream())
                    .filter(l -> singular.equals(l.lemma()) && pluralNoun(l, surface))
                    .toList();
        }
        var decisions =
                candidates.stream().map(l -> classify(l, surface)).distinct().toList();
        return decisions.size() == 1 ? decisions.getFirst() : UNKNOWN;
    }

    private static boolean pluralNoun(LexemeView word, String surface) {
        if (!"NOUN".equals(word.pos())) return false;
        Object number = word.grammar() == null ? null : word.grammar().get("number");
        if ("Sing".equals(number)) return false;
        var form = word.matchedForm();
        if (form != null
                && surface.equals(form.form())
                && form.features() != null
                && form.features().containsKey("Number"))
            return form.features().get("Number").toString().contains("Plur");
        if (surface.equals(word.lemma())) return "Plur".equals(number) || surface.matches(".*[sxz]");
        if (form != null && surface.equals(form.form())) return surface.matches(".*[sxz]");
        if (!surface.equals(word.lemma() + "s")) return false;
        var plurals = word.forms().stream()
                .filter(f -> f.features() != null && "Plur".equals(f.features().get("Number")))
                .toList();
        return plurals.isEmpty() || plurals.stream().anyMatch(f -> surface.equals(f.form()));
    }

    private static FrenchNounLiaison classify(LexemeView word, String surface) {
        // The entry says how the word before treats a start its first sound does not decide (grammar "initial"):
        // l'oiseau and le ouistiti share a sound, le onze begins with a vowel. It speaks for the lemma's own start.
        Object stated = word.grammar() == null ? null : word.grammar().get("initial");
        boolean sameStart = surface.regionMatches(true, 0, word.lemma(), 0, 1);
        if (stated != null && sameStart) {
            return "Vowel".equals(stated) ? ALLOWED : "Cons".equals(stated) ? BLOCKED : UNKNOWN;
        }
        var form = word.matchedForm();
        var formId = form != null && surface.equals(form.form()) ? form.id() : null;
        var sounds = word.pronunciations().stream()
                .filter(p -> "fr-FR".equals(p.variety()))
                .toList();
        var variants = sounds.stream()
                .filter(p -> formId != null && formId.equals(p.formId()))
                .toList();
        if (variants.isEmpty()) {
            if (!sameStart) return UNKNOWN;
            variants = sounds.stream()
                    .filter(p -> p.formId() == null
                            && (p.spelling() == null || p.spelling().equals(word.lemma())))
                    .toList();
        }
        var onsets = variants.stream().map(p -> onset(p.phonemic())).distinct().toList();
        if (onsets.size() != 1 || onsets.getFirst() == Onset.UNKNOWN) return UNKNOWN;
        // An h and a glide decide nothing by themselves, and the entry has not said.
        if (surface.regionMatches(true, 0, "h", 0, 1) || onsets.getFirst() == Onset.GLIDE) return UNKNOWN;
        return onsets.getFirst() == Onset.VOWEL ? ALLOWED : BLOCKED;
    }

    private enum Onset {
        VOWEL,
        CONSONANT,
        GLIDE,
        UNKNOWN
    }

    private static Onset onset(String ipa) {
        if (ipa == null) return Onset.UNKNOWN;
        String bare = ipa.replaceFirst("^[/\\[ˈˌ.\\s]+", "");
        if (bare.isEmpty()) return Onset.UNKNOWN;
        char first = bare.charAt(0);
        if (IPA_VOWELS.indexOf(first) >= 0) return Onset.VOWEL;
        if ("wjɥ".indexOf(first) >= 0) return Onset.GLIDE;
        return "pbtdkɡgfvszʃʒmnɲŋlʁʀrθð".indexOf(first) >= 0 ? Onset.CONSONANT : Onset.UNKNOWN;
    }
}
