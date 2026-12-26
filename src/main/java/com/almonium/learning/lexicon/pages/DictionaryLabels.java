package com.almonium.learning.lexicon.pages;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * An entry's keys in the words a reader knows: "en-GB" is British, the case "Dat,Loc" is dative or locative. The
 * words are those of the Discover sheet (the web client's {@code entry-shape.ts} and {@code language-varieties.ts}).
 * A grammar key that means nothing to a reader, such as the number of a declension, is not printed.
 */
final class DictionaryLabels {
    private static final Map<String, String> VARIETIES = Map.of(
            "en-GB", "British",
            "en-US", "American",
            "en-AU", "Australian",
            "en-IN", "Indian");

    private static final Set<String> SAID_SEVERAL_WAYS = Set.of("en", "de", "es", "fr", "pt", "nl");

    private static final Map<String, String> PARTS_OF_SPEECH = Map.ofEntries(
            Map.entry("NOUN", "noun"),
            Map.entry("PROPN", "proper noun"),
            Map.entry("VERB", "verb"),
            Map.entry("ADJ", "adjective"),
            Map.entry("ADV", "adverb"),
            Map.entry("ADP", "preposition"),
            Map.entry("AUX", "auxiliary verb"),
            Map.entry("DET", "determiner"),
            Map.entry("INTJ", "interjection"),
            Map.entry("NUM", "numeral"),
            Map.entry("PART", "particle"),
            Map.entry("PRON", "pronoun"),
            Map.entry("CONJ", "conjunction"),
            Map.entry("CCONJ", "conjunction"),
            Map.entry("SCONJ", "conjunction"));

    private static final List<String> GRAMMAR_ORDER =
            List.of("gender", "animacy", "number", "countability", "aspect", "valency", "position");

    private static final Map<String, Map<String, String>> GRAMMAR = Map.of(
            "gender", Map.of("Masc", "masculine", "Fem", "feminine", "Neut", "neuter", "Com", "common gender"),
            "animacy", Map.of("Hum", "personal", "Anim", "animate", "Inan", "inanimate"),
            "number", Map.of("Sing", "singular only", "Plur", "plural only"),
            "countability", Map.of("Count", "countable", "Mass", "uncountable", "Both", "countable or uncountable"),
            "aspect", Map.of("Imp", "imperfective", "Perf", "perfective", "Both", "imperfective and perfective"),
            "valency",
                    Map.of(
                            "Tr", "transitive",
                            "Intr", "intransitive",
                            "Both", "transitive or intransitive",
                            "Refl", "reflexive",
                            "Impers", "impersonal"),
            "position", Map.of("Attr", "only before a noun", "Pred", "not before a noun"));

    /** Where the entry says how far a value holds: "often" on number Plur is "often plural". */
    private static final Map<String, String> HOW_FAR =
            Map.of("mainly", "usually ", "often", "often ", "sometimes", "sometimes ");

    private static final List<String> FORM_ORDER = List.of(
            "Style", "Variant", "Person", "Gender", "Case", "Number", "Animacy", "Degree", "Mood", "Tense", "Definite");

    private static final Map<String, Map<String, String>> FORM = Map.ofEntries(
            Map.entry("Number", Map.of("Sing", "singular", "Plur", "plural", "Dual", "dual", "Count", "after numbers")),
            Map.entry(
                    "Case",
                    Map.of(
                            "Nom", "nominative",
                            "Gen", "genitive",
                            "Dat", "dative",
                            "Acc", "accusative",
                            "Ins", "instrumental",
                            "Loc", "locative",
                            "Loc2", "second locative",
                            "Par", "partitive",
                            "Voc", "vocative",
                            "Abl", "ablative")),
            Map.entry(
                    "Gender",
                    Map.of(
                            "Masc", "masculine",
                            "Fem", "feminine",
                            "Neut", "neuter",
                            "Com", "common gender",
                            "Vir", "masculine personal",
                            "Nvir", "not masculine personal")),
            Map.entry("Animacy", Map.of("Hum", "personal", "Anim", "animate", "Inan", "inanimate")),
            Map.entry("Definite", Map.of("Def", "definite", "Ind", "indefinite", "Cons", "construct state")),
            Map.entry("Degree", Map.of("Cmp", "comparative", "Sup", "superlative", "Dim", "diminutive")),
            Map.entry(
                    "Style",
                    Map.of(
                            "Coll", "colloquial",
                            "Form", "formal",
                            "Arch", "dated",
                            "Vrnc", "dialect",
                            "Nstd", "nonstandard")),
            Map.entry(
                    "Mood",
                    Map.of("Ind", "indicative", "Sub", "subjunctive", "Imp", "imperative", "Cnd", "conditional")),
            Map.entry(
                    "Tense",
                    Map.of(
                            "Past",
                            "past",
                            "Pres",
                            "present",
                            "Fut",
                            "future",
                            "Imp",
                            "imperfect",
                            "Pqp",
                            "pluperfect")),
            Map.entry("Person", Map.of("1", "1st person", "2", "2nd person", "3", "3rd person")),
            Map.entry("Variant", Map.of("Short", "short form")));

    private DictionaryLabels() {}

    /** Empty for a language said one way: "Ukraine" beside a Ukrainian word tells a reader nothing. */
    static String variety(String tag) {
        if (tag == null) return "";
        String named = VARIETIES.get(tag);
        if (named != null) return named;
        Locale locale = Locale.forLanguageTag(tag);
        if (!SAID_SEVERAL_WAYS.contains(locale.getLanguage())) return "";
        String place = locale.getDisplayCountry(Locale.ENGLISH);
        return place.isEmpty() ? tag : place;
    }

    static String partOfSpeech(String code) {
        return PARTS_OF_SPEECH.getOrDefault(code, code.toLowerCase(Locale.ROOT));
    }

    static String grammar(Map<String, Object> grammar) {
        if (grammar == null) return "";
        return GRAMMAR_ORDER.stream()
                .map(key -> grammarValue(grammar, key))
                .filter(Objects::nonNull)
                .collect(Collectors.joining(" · "));
    }

    private static String grammarValue(Map<String, Object> grammar, String key) {
        String value = Objects.toString(grammar.get(key), "");
        for (var level : HOW_FAR.entrySet()) {
            if (grammar.get(level.getKey()) instanceof List<?> keys && keys.contains(key)) {
                String said = GRAMMAR.get(key).get(value);
                // "often singular", not "often singular only"
                return said == null
                        ? null
                        : level.getValue() + said.replace(" only", "").replace("only ", "");
            }
        }
        return GRAMMAR.get(key).get(value);
    }

    static String form(Map<String, Object> features, String language) {
        if (features == null) return "";
        Stream<String> named = FORM_ORDER.stream()
                .filter(features::containsKey)
                .map(key -> Arrays.stream(features.get(key).toString().split(","))
                        .map(value -> formValue(key, value, language))
                        .collect(Collectors.joining(" / ")));
        String said = named.collect(Collectors.joining(" "));
        List<String> verbForms =
                List.of(Objects.toString(features.get("VerbForm"), "").split(","));
        if (verbForms.contains("Part")) return participle(said, verbForms.contains("Fin"));
        if (verbForms.contains("Inf")) return join(said, "infinitive");
        if (verbForms.contains("Ger")) return join(said, "gerund");
        if (verbForms.contains("Sup")) return join(said, "supine");
        return said;
    }

    private static String formValue(String key, String value, String language) {
        // Russian grammar calls its locative the prepositional case
        if (key.equals("Case") && value.equals("Loc") && language.equals("ru")) return "prepositional";
        return FORM.get(key).getOrDefault(value, value.replace('_', ' '));
    }

    /** "Fin,Part" is one form doing both jobs: "walked" is the past and the past participle. */
    private static String participle(String said, boolean finiteToo) {
        if (finiteToo && !said.isEmpty()) return said + " and " + said + " participle";
        return join(said, "participle");
    }

    private static String join(String said, String what) {
        return said.isEmpty() ? what : said + " " + what;
    }
}
