package com.almonium.learning.lexicon.pronunciation;

import com.almonium.learning.play.spelling.SpellingAligner;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * The syllables of one recorded pronunciation shown in the word's own letters. Only the transcription
 * decides how many there are and where the stress falls. Keep a sound group together unless the spelling calls for a split consonant.
 */
public record WrittenSyllable(String text, String stress) {
    private static final Pattern WORD = Pattern.compile("[a-zA-Z]{2,48}");
    private static final Pattern DOUBLE = Pattern.compile("([bcdfghjklmnpqrstvwxz])\\1");
    private static final Pattern BOUNDARY = Pattern.compile("\\.|(?<=[^.])(?=[ˈˌ])");
    private static final Pattern NUCLEUS = Pattern.compile("aɪ|aʊ|ɔɪ|oʊ|əʊ|eɪ|ɪə|eə|ʊə|ɛə|[aeiouæɑɒɔəɛɜɪʊʌɚɝɐʉ]");

    private static boolean isVowel(char letter) {
        return "aeiouy".indexOf(Character.toLowerCase(letter)) >= 0;
    }

    /** No extra line for a single syllable, uncertain division or missing stress. */
    public static List<WrittenSyllable> of(String language, String word, String ipa) {
        if (!SpellingAligner.supports(language)
                || word == null
                || !WORD.matcher(word).matches()
                || ipa == null
                || ipa.length() > 128
                || ipa.indexOf('ˈ') < 0
                || ipa.indexOf('ˈ') != ipa.lastIndexOf('ˈ')) {
            return null;
        }
        var sounds = BOUNDARY.split(ipa.replaceAll("^[/\\[]|[/\\]]$", ""), -1);
        if (sounds.length < 2 || sounds.length > word.length()) return null;
        for (String sound : sounds) {
            if (NUCLEUS.matcher(sound).results().count() != 1) return null;
        }
        var cells = SpellingAligner.align(word.toLowerCase(Locale.ROOT), ipa).orElse(null);
        if (cells == null) return null;
        var result = new ArrayList<WrittenSyllable>();
        int cell = 0;
        int start = 0;
        int end = 0;
        for (int i = 0; i < sounds.length; i++) {
            String sound = sounds[i];
            int offset = 0;
            while (offset < sound.length()) {
                if (cell == cells.size()) return null;
                var group = cells.get(cell++);
                // A silent group on the join could belong to either side (business, reduced comfortable).
                if (offset == 0 && i > 0 && group.sound().isEmpty()) return null;
                if (!sound.startsWith(group.sound(), offset)) return null;
                offset += group.sound().length();
                end += group.letters().length();
            }
            int cut = i == sounds.length - 1 ? word.length() : end;
            if (cut < word.length()) {
                var last = cells.get(cell - 1);
                String letters = last.letters();
                // Divide a doubled consonant (hap·py), and keep ti/si/ci with the following vowel (na·tion).
                if (DOUBLE.matcher(letters).matches() && isVowel(word.charAt(cut))) cut--;
                else if (isVowel(word.charAt(cut - 1))
                        && cell < cells.size()
                        && DOUBLE.matcher(cells.get(cell).letters()).matches()) cut++;
                if (letters.matches("s?[tsc]i") && last.sound().equals("ʃ")) cut -= 2;
            }
            if (cut <= start
                    || cut > word.length()
                    || !word.substring(start, cut).matches("(?i).*[aeiouy].*")) return null;
            String stress = sound.startsWith("ˈ") ? "primary" : sound.startsWith("ˌ") ? "secondary" : null;
            result.add(new WrittenSyllable(word.substring(start, cut), stress));
            start = cut;
        }
        return List.copyOf(result);
    }
}
