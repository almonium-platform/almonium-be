package com.almonium.analyzer.analyzer.mapper;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.core.io.ClassPathResource;

/**
 * A transcription written out in the letters the reader already knows, for a reader who does not read the phonetic
 * alphabet: {@code /ʃɪ.ˈbuː.kə/} is {@code shih-BOO-kuh} for an English reader and {@code ши-БУ-ке} for a Ukrainian
 * one. Syllables are parted by hyphens and the stressed one is in capitals; a word of one syllable has none to mark.
 *
 * <p>It is made by rule from the transcription, never written into an entry: a syllable is read sound by sound, the
 * longest sound the reader's table names first, and each sound becomes its letters. A table is
 * {@code respelling/<reader's language>.json}. A sound's value is its letters, or its letters by place in the
 * syllable, the first that holds: {@code alone} (nothing stands before it), {@code final} (nothing after it),
 * {@code vowel} (a vowel follows), {@code other}. {@code in} says a sound otherwise for words of one language
 * (Russian /tɕ/ is ч for a Ukrainian reader, Polish /tɕ/ is ць), and {@code joins} respells letters where they meet
 * (ьа is я; ge would be read as in gem, so it is ghe).
 *
 * <p>A respelling is an approximation: English letters have no way to say /x/ or /y/, and the table gives the
 * nearest thing a reader would say. The transcription stays the exact form. There is none for a reader whose
 * language has no table, for a word of the reader's own language, or for a transcription with a sound the table
 * does not name.
 */
public final class Respelling {
    /** How a sound is written, not a sound: tie bars, the non-syllabic mark, a zero-width space, brackets. */
    private static final String NOT_SOUNDS = "\u0361\u035C\u032F\u200B()";

    private static final String VOWELS = "iyɨʉɯuɪʏʊeøɘɵɤoəɛœɜɞʌɔæɐaɶɑɒɚɝ";
    private static final char PRIMARY = 'ˈ';
    private static final char SECONDARY = 'ˌ';
    private static final char LONG = 'ː';
    private static final List<String> READERS = List.of("en", "uk");

    private static final Map<String, Table> TABLES = read();
    private static final Map<String, Sounds> BY_READER_AND_LANGUAGE = new ConcurrentHashMap<>();

    private Respelling() {}

    private record Table(Map<String, Object> sounds, Map<String, Map<String, Object>> in, Map<String, String> joins) {}

    private record Sounds(Map<String, Object> letters, int longest, Map<String, String> joins) {}

    private record Syllable(boolean stressed, String text) {}

    /** Null when there is nothing to show: see the class comment. */
    public static String of(String transcription, String language, String reader) {
        if (transcription == null || language == null || reader == null) return null;
        String from = language.toLowerCase(Locale.ROOT);
        String to = reader.toLowerCase(Locale.ROOT);
        if (from.equals(to) || !TABLES.containsKey(to)) return null;
        Sounds sounds = BY_READER_AND_LANGUAGE.computeIfAbsent(to + ">" + from, key -> sounds(TABLES.get(to), from));

        List<String> words = new ArrayList<>();
        for (String word : plain(transcription).split("\\s+")) {
            if (word.isEmpty()) continue;
            List<Syllable> syllables = syllables(word);
            List<String> said = new ArrayList<>();
            for (Syllable syllable : syllables) {
                String letters = letters(syllable.text(), sounds);
                if (letters == null || letters.isEmpty()) return null;
                said.add(syllable.stressed() && syllables.size() > 1 ? letters.toUpperCase(Locale.ROOT) : letters);
            }
            if (said.isEmpty()) return null;
            words.add(String.join("-", said));
        }
        return words.isEmpty() ? null : String.join(" ", words);
    }

    /** The transcription without its slashes and without what is notation only, in decomposed letters. */
    private static String plain(String transcription) {
        String text = Normalizer.normalize(transcription.strip(), Normalizer.Form.NFD);
        StringBuilder plain = new StringBuilder();
        for (char symbol : text.toCharArray()) {
            if (symbol == '/' || symbol == '[' || symbol == ']' || NOT_SOUNDS.indexOf(symbol) >= 0) continue;
            plain.append(symbol == 'g' ? 'ɡ' : symbol == '‿' ? ' ' : symbol);
        }
        return plain.toString();
    }

    /** One word cut at its dots and stress marks. */
    private static List<Syllable> syllables(String word) {
        List<Syllable> syllables = new ArrayList<>();
        StringBuilder text = new StringBuilder();
        boolean stressed = false;
        for (char symbol : word.toCharArray()) {
            if (symbol == '.' || symbol == PRIMARY || symbol == SECONDARY) {
                if (!text.isEmpty()) syllables.add(new Syllable(stressed, text.toString()));
                text.setLength(0);
                stressed = symbol == PRIMARY;
            } else {
                text.append(symbol);
            }
        }
        if (!text.isEmpty()) syllables.add(new Syllable(stressed, text.toString()));
        return syllables;
    }

    /** One syllable in the reader's letters; null when it holds a sound the table does not name. */
    private static String letters(String syllable, Sounds sounds) {
        StringBuilder said = new StringBuilder();
        int at = 0;
        while (at < syllable.length()) {
            Object value = null;
            int size = Math.min(sounds.longest(), syllable.length() - at);
            for (; size > 0; size--) {
                value = sounds.letters().get(syllable.substring(at, at + size));
                if (value != null) break;
            }
            if (value == null) return null;
            said.append(
                    value instanceof Map<?, ?> byPlace
                            ? placed(byPlace, said.isEmpty(), rest(syllable, at + size))
                            : value);
            at += size;
        }
        String letters = said.toString();
        for (Map.Entry<String, String> join : sounds.joins().entrySet()) {
            letters = letters.replace(join.getKey(), join.getValue());
        }
        return letters;
    }

    private static String rest(String syllable, int from) {
        return syllable.substring(from).replace(String.valueOf(LONG), "");
    }

    private static Object placed(Map<?, ?> byPlace, boolean first, String rest) {
        if (first && byPlace.containsKey("alone")) return byPlace.get("alone");
        if (rest.isEmpty() && byPlace.containsKey("final")) return byPlace.get("final");
        if (!rest.isEmpty() && VOWELS.indexOf(rest.charAt(0)) >= 0 && byPlace.containsKey("vowel")) {
            return byPlace.get("vowel");
        }
        return byPlace.get("other");
    }

    private static Sounds sounds(Table table, String language) {
        Map<String, Object> letters = new HashMap<>();
        table.sounds().forEach((sound, value) -> letters.put(decomposed(sound), value));
        if (table.in() != null && table.in().get(language) != null) {
            table.in().get(language).forEach((sound, value) -> letters.put(decomposed(sound), value));
        }
        int longest = letters.keySet().stream().mapToInt(String::length).max().orElse(1);
        return new Sounds(Map.copyOf(letters), longest, table.joins() == null ? Map.of() : table.joins());
    }

    private static String decomposed(String sound) {
        return Normalizer.normalize(sound, Normalizer.Form.NFD);
    }

    private static Map<String, Table> read() {
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Table> tables = new HashMap<>();
        for (String reader : READERS) {
            String location = "respelling/" + reader + ".json";
            try (var input = new ClassPathResource(location).getInputStream()) {
                Map<String, Object> file = mapper.readValue(input, new TypeReference<Map<String, Object>>() {});
                tables.put(
                        reader,
                        new Table(
                                mapper.convertValue(file.get("sounds"), new TypeReference<Map<String, Object>>() {}),
                                mapper.convertValue(
                                        file.get("in"), new TypeReference<Map<String, Map<String, Object>>>() {}),
                                mapper.convertValue(
                                        file.get("joins"),
                                        new TypeReference<java.util.LinkedHashMap<String, String>>() {})));
            } catch (IOException exception) {
                throw new UncheckedIOException("Cannot read " + location, exception);
            }
        }
        return Map.copyOf(tables);
    }
}
