package com.almonium.learning.play.spelling;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Lays a word's spelling over its IPA, letter group by sound (design Spell the sound, the reveal): {@code conscience}
 * over {@code /ˈkɒn.ʃəns/} reads c·k o·ɒ n·n sci·ʃ e·ə n·n ce·s. Rule-based and deterministic: each language has a
 * table of the letter groups it writes and the sounds each may stand for, and a shortest-path search picks the cheapest
 * way to cover both strings, preferring a listed reading over a merely plausible one. A word the table cannot cover
 * (mostly loans: cello, chalet) has no alignment and so never enters the game. English only for now.
 */
public final class SpellingAligner {
    /** One letter group and the sound it stands for here; {@code sound} keeps stress marks, empty when silent. */
    public record Cell(String letters, String sound) {}

    private static final Set<String> UNITS =
            Set.of("eɪ", "aɪ", "ɔɪ", "oʊ", "əʊ", "aʊ", "tʃ", "dʒ", "ɪə", "eə", "ʊə", "ɛə");
    private static final Pattern ATTACHES = Pattern.compile("[\\p{M}ːˑʰʷʲ˞]");
    private static final String VOWELS = "aeiouæɑɒɔəɛɜɪʊʌɚɝɐʉ";
    private static final int LONGEST_GROUP = 4;
    private static final int MOST_SOUNDS = 3;

    private static final Map<String, List<String>> CONSONANTS = table(new String[] {
        "b",
        "b",
        "bb",
        "b",
        "c",
        "k s ʃ",
        "cc",
        "k ks",
        "ch",
        "tʃ k ʃ",
        "ck",
        "k",
        "cq",
        "k",
        "cqu",
        "k",
        "d",
        "d dʒ t",
        "dd",
        "d",
        "dg",
        "dʒ",
        "dge",
        "dʒ",
        "dj",
        "dʒ",
        "du",
        "dʒ",
        "f",
        "f v",
        "ff",
        "f",
        "g",
        "g dʒ ʒ",
        "gg",
        "g dʒ",
        "gh",
        "g f -",
        "gi",
        "dʒ",
        "gn",
        "n nj",
        "gu",
        "g gw",
        "gue",
        "g",
        "ge",
        "ʒ dʒ",
        "h",
        "h -",
        "j",
        "dʒ j ʒ h",
        "k",
        "k",
        "kn",
        "n",
        "l",
        "l əl",
        "ll",
        "l",
        "le",
        "əl l",
        "lk",
        "k",
        "lm",
        "m",
        "m",
        "m əm",
        "mb",
        "m",
        "mm",
        "m",
        "mn",
        "m",
        "n",
        "n ŋ ən",
        "nn",
        "n",
        "ng",
        "ŋ ŋg",
        "p",
        "p",
        "pp",
        "p",
        "ph",
        "f",
        "ps",
        "s",
        "pn",
        "n",
        "qu",
        "kw k",
        "que",
        "k",
        "r",
        "r -",
        "rr",
        "r",
        "rh",
        "r",
        "s",
        "s z ʃ ʒ",
        "ss",
        "s z ʃ",
        "ssi",
        "ʃ",
        "sc",
        "s sk",
        "sch",
        "sk ʃ",
        "sci",
        "ʃ ʃi ʃiː",
        "ci",
        "ʃ ʃi ʃiː",
        "ti",
        "ʃ ʃi ʃiː",
        "si",
        "ʃ ʒ",
        "sh",
        "ʃ",
        "st",
        "s",
        "bt",
        "t",
        "t",
        "t ʃ tʃ d",
        "tt",
        "t",
        "tch",
        "tʃ",
        "th",
        "θ ð t",
        "tu",
        "tʃ",
        "ce",
        "s",
        "v",
        "v",
        "w",
        "w",
        "wh",
        "w h",
        "wr",
        "r",
        "wo",
        "wʊ",
        "x",
        "ks gz z kʃ",
        "xc",
        "ks",
        "xi",
        "kʃ",
        "y",
        "j",
        "z",
        "z s ʒ ts",
        "zz",
        "z",
        "u",
        "w",
        "i",
        "j",
        "o",
        "w wʌ",
        "e",
        "-",
        "ue",
        "-"
    });

    private static final Set<String> VOWEL_GROUPS = Set.of(
            "a",
            "e",
            "i",
            "o",
            "u",
            "y",
            "ai",
            "ay",
            "au",
            "aw",
            "ea",
            "ee",
            "ei",
            "ey",
            "eu",
            "ew",
            "ie",
            "oa",
            "oe",
            "oi",
            "oy",
            "oo",
            "ou",
            "ow",
            "ue",
            "ui",
            "uy",
            "igh",
            "eigh",
            "augh",
            "ough",
            "eau",
            "ae",
            "ye",
            "eo",
            "ia",
            "io",
            "iou",
            "eou",
            "uou",
            "ar",
            "er",
            "ir",
            "or",
            "ur",
            "yr",
            "ear",
            "eer",
            "ier",
            "oar",
            "oor",
            "our",
            "air",
            "are",
            "ere",
            "ire",
            "ore",
            "ure",
            "eir",
            "aire",
            "ayer",
            "eye",
            "uoy",
            // Only where the l is silent (calm, could); a sounded l is a letter of its own.
            "oul",
            "al");

    private static final Map<String, List<String>> TYPICAL_VOWELS = table(new String[] {
        "a",
        "æ eɪ ə ɑː a",
        "e",
        "e ə iː ɪ",
        "i",
        "ɪ aɪ ə iː",
        "o",
        "ɒ əʊ oʊ ə ʌ ɑː",
        "u",
        "ʌ juː uː ə ʊ ju",
        "y",
        "i ɪ aɪ",
        "ai",
        "eɪ",
        "ay",
        "eɪ",
        "au",
        "ɔː",
        "aw",
        "ɔː",
        "ea",
        "iː e",
        "ee",
        "iː",
        "ei",
        "eɪ iː",
        "ey",
        "i eɪ",
        "ew",
        "juː uː",
        "ie",
        "iː aɪ",
        "oa",
        "əʊ oʊ",
        "oi",
        "ɔɪ",
        "oy",
        "ɔɪ",
        "oo",
        "uː ʊ",
        "ou",
        "aʊ",
        "ow",
        "aʊ əʊ oʊ",
        "ue",
        "uː juː",
        "igh",
        "aɪ",
        "ar",
        "ɑː ɑːr ər ə",
        "er",
        "ə ər ɜː ɜːr",
        "ir",
        "ɜː ɜːr",
        "or",
        "ɔː ɔːr ər ə",
        "ur",
        "ɜː ɜːr",
        "air",
        "eə er",
        "ear",
        "ɪə ɪr",
        "eer",
        "ɪə ɪr",
        "ure",
        "ʊə jʊə ər",
        "are",
        "eə er"
    });

    /** Single vowel letters that never stand for two vowel sounds at once. */
    private static final Set<String> SINGLE_VOWELS = Set.of("a", "e", "i", "o", "y");
    /** Letters a word may leave unsaid: the -a- of -ically, the -o- of -ory. */
    private static final Set<String> MAY_BE_SILENT = Set.of("a", "e", "i", "o", "u", "or", "ar", "er");

    private static final Set<String> SYLLABIC = Set.of("əl", "əm", "ən");
    private static final Set<String> GLIDE_VOWELS = Set.of("u", "eu", "ew", "ue", "ui");

    private SpellingAligner() {}

    /** Whether the aligner has a table for this lexicon language (lower-case, as the lexicon spells it). */
    public static boolean supports(String language) {
        return "en".equals(language);
    }

    /** The cells of {@code word} over {@code ipa}, or empty when the table cannot cover them. */
    public static Optional<List<Cell>> align(String word, String ipa) {
        List<String> sounds = sounds(ipa);
        int letters = word.length();
        int count = sounds.size();
        if (letters == 0 || count == 0) {
            return Optional.empty();
        }
        double[][] best = new double[letters + 1][count + 1];
        int[][] fromLetter = new int[letters + 1][count + 1];
        int[][] fromSound = new int[letters + 1][count + 1];
        for (double[] row : best) {
            Arrays.fill(row, Double.POSITIVE_INFINITY);
        }
        best[0][0] = 0;
        for (int i = 0; i <= letters; i++) {
            for (int j = 0; j <= count; j++) {
                double here = best[i][j];
                if (Double.isInfinite(here)) {
                    continue;
                }
                for (int k = 1; k <= LONGEST_GROUP && i + k <= letters; k++) {
                    String group = word.substring(i, i + k);
                    for (int l = 0; l <= MOST_SOUNDS && j + l <= count; l++) {
                        String next = j + l < count ? sounds.get(j + l) : null;
                        Double cost = cost(group, sounds.subList(j, j + l), next);
                        if (cost != null && here + cost < best[i + k][j + l]) {
                            best[i + k][j + l] = here + cost;
                            fromLetter[i + k][j + l] = i;
                            fromSound[i + k][j + l] = j;
                        }
                    }
                }
            }
        }
        if (Double.isInfinite(best[letters][count])) {
            return Optional.empty();
        }
        List<Cell> cells = new ArrayList<>();
        int i = letters;
        int j = count;
        while (i > 0 || j > 0) {
            int previousLetter = fromLetter[i][j];
            int previousSound = fromSound[i][j];
            cells.add(new Cell(word.substring(previousLetter, i), String.join("", sounds.subList(previousSound, j))));
            i = previousLetter;
            j = previousSound;
        }
        Collections.reverse(cells);
        return Optional.of(cells);
    }

    /** A sound as the tables compare it: no stress, one symbol per notation (ɹ is r, ɚ is ər). */
    public static String plain(String sound) {
        return sound.replace("ˈ", "")
                .replace("ˌ", "")
                .replace("ɹ", "r")
                .replace("ɡ", "g")
                .replace("ɚ", "ər")
                .replace("ɝː", "ɜːr")
                .replace("ɝ", "ɜːr")
                .replace("ɛ", "e");
    }

    /** The sounds of a transcription, each carrying the stress mark that precedes it; slashes and dots dropped. */
    static List<String> sounds(String ipa) {
        List<String> symbols = new ArrayList<>();
        ipa.codePoints().mapToObj(Character::toString).forEach(symbol -> {
            if ("/.[] ".contains(symbol)) {
                return;
            }
            int last = symbols.size() - 1;
            if (last >= 0 && ATTACHES.matcher(symbol).matches() && !isStress(symbols.get(last))) {
                symbols.set(last, symbols.get(last) + symbol);
            } else {
                symbols.add(symbol);
            }
        });
        List<String> sounds = new ArrayList<>();
        StringBuilder stress = new StringBuilder();
        for (int index = 0; index < symbols.size(); index++) {
            String symbol = symbols.get(index);
            if (isStress(symbol)) {
                stress.append(symbol);
                continue;
            }
            String next = index + 1 < symbols.size() ? symbols.get(index + 1) : null;
            if (next != null && UNITS.contains(symbol + next)) {
                symbol += next;
                index++;
            }
            sounds.add(stress + symbol);
            stress.setLength(0);
        }
        return sounds;
    }

    private static boolean isStress(String symbol) {
        return "ˈ".equals(symbol) || "ˌ".equals(symbol);
    }

    private static boolean isVowel(String sound) {
        String plain = plain(sound);
        return !plain.isEmpty() && VOWELS.indexOf(plain.charAt(0)) >= 0;
    }

    /** What it costs to read {@code group} as {@code chunk}, or null when the tables do not allow it. */
    private static Double cost(String group, List<String> chunk, String next) {
        String joined = chunk.stream().map(SpellingAligner::plain).reduce("", String::concat);
        Double cost = null;
        List<String> consonant = CONSONANTS.get(group);
        if (consonant != null && consonant.contains(joined)) {
            // A syllabic reading (the -m of -ism as əm) is the last resort: a vowel letter beside it takes the schwa.
            cost = joined.isEmpty() ? 1.2 : SYLLABIC.contains(joined) ? 2.5 : 1.0;
        }
        if (VOWEL_GROUPS.contains(group) && !chunk.isEmpty()) {
            List<String> vowelPart = chunk;
            boolean rGroup = group.endsWith("r") || group.endsWith("re");
            if (rGroup && chunk.size() > 1 && "r".equals(plain(chunk.getLast()))) {
                if (next != null && isVowel(next)) {
                    // The r opens the next syllable (cha-pe-rone), so it is a letter of its own.
                    return null;
                }
                vowelPart = chunk.subList(0, chunk.size() - 1);
            }
            boolean allVowels = vowelPart.stream().allMatch(SpellingAligner::isVowel);
            if (allVowels && vowelPart.size() <= 2 && (vowelPart.size() == 1 || !SINGLE_VOWELS.contains(group))) {
                double vowel = TYPICAL_VOWELS.getOrDefault(group, List.of()).contains(joined)
                        ? 1.0
                        : vowelPart.size() == 1 ? 1.8 : 2.2;
                if (GLIDE_VOWELS.contains(group) && joined.startsWith("j")) {
                    vowel = 1.0;
                }
                cost = cost == null ? vowel : Math.min(cost, vowel);
            } else if (GLIDE_VOWELS.contains(group)
                    && chunk.size() == 2
                    && "j".equals(plain(chunk.getFirst()))
                    && isVowel(chunk.get(1))) {
                cost = cost == null ? 1.0 : Math.min(cost, 1.0);
            }
        }
        if (chunk.isEmpty() && MAY_BE_SILENT.contains(group)) {
            cost = cost == null ? 1.6 : Math.min(cost, 1.6);
        }
        return cost;
    }

    private static Map<String, List<String>> table(String[] pairs) {
        Map<String, List<String>> table = new HashMap<>();
        for (int index = 0; index < pairs.length; index += 2) {
            List<String> readings = Arrays.stream(pairs[index + 1].split(" "))
                    .map(reading -> "-".equals(reading) ? "" : reading)
                    .toList();
            table.put(pairs[index], readings);
        }
        return Map.copyOf(table);
    }
}
