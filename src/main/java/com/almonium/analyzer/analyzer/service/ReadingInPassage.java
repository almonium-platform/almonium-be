package com.almonium.analyzer.analyzer.service;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.PronunciationView;
import java.text.Normalizer;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * Which of an entry's ways of saying its word the passage calls for. One rule for every word and language: it reads
 * what each reading says of itself in code and looks at what follows the word in the passage.
 *
 * <ul>
 *   <li>{@code before} Vowel or Cons: the next word begins that way ({@link WordStart}). French six is /siz/ in six
 *       amis and /si/ in six livres, grand is /ɡʁɑ̃t/ in grand homme, English the is /ði/ in the apple.
 *   <li>{@code before} Pause: nothing follows the word in its phrase. Page six. is /sis/.
 *   <li>{@code weak}: another word follows. I can swim has /kən/; Yes, I can. does not.
 * </ul>
 *
 * A reading that states nothing is never marked, and nothing is marked where the passage does not tell: the word
 * stands in it twice or inside a hyphenated word, the next word's start is not known, or the next word is not one
 * this word goes with ({@link #GOES_WITH}).
 */
final class ReadingInPassage {
    private ReadingInPassage() {}

    private static final String LETTERS = "\\p{L}\\p{M}\\p{N}";
    private static final String HYPHENS = "‐‑-";
    private static final Pattern NEXT_WORD = Pattern.compile("^([" + LETTERS + "'" + HYPHENS + "]+)");
    private static final Pattern PAUSE = Pattern.compile("^\\s*(?:$|[.,;:!?…»”\")\\]—–])", Pattern.DOTALL);

    /**
     * A numeral or an adjective changes only before the word it counts or describes (six ans, grand homme; not six
     * et demi, grand et fort), a pronoun before its verb (vous êtes; not avec vous et moi), an adverb before what it
     * modifies (très utile). Any other word changes before whatever follows it (the, to, dans).
     */
    private static final Map<String, Set<String>> GOES_WITH = Map.of(
            "NUM", Set.of("NOUN", "PROPN", "ADJ", "NUM"),
            "ADJ", Set.of("NOUN", "PROPN"),
            "PRON", Set.of("VERB", "AUX", "PRON"),
            "ADV", Set.of("ADJ", "ADV"));

    private enum Then {
        WORD,
        PAUSE,
        NOT_TOLD
    }

    private record After(Then then, String word) {
        static final After NOT_TOLD = new After(Then.NOT_TOLD, null);
    }

    /**
     * The ids of the readings said where {@code surface} stands in {@code passage}. {@code senseId} is the sense
     * the reader chose, when one is known: without it a weak form is marked only if every lexeme of the word has it,
     * since the passage does not say which of them it holds (can the verb, can the tin).
     */
    static Set<UUID> said(
            Dictionary dictionary, LexiconEntryResponse found, String surface, String passage, UUID senseId) {
        if (passage == null || surface == null || found == null) return Set.of();
        String word = plain(surface);
        List<LexemeView> standing = found.lexemes().stream()
                .filter(lexeme -> standsAs(lexeme, word))
                .toList();
        List<LexemeView> meant = senseId == null
                ? standing
                : standing.stream()
                        .filter(lexeme -> lexeme.senses().stream().anyMatch(sense -> senseId.equals(sense.key())))
                        .toList();
        if (meant.stream().noneMatch(lexeme -> coded(lexeme).findAny().isPresent())) return Set.of();
        After after = after(plain(passage), word);
        if (after.then() == Then.NOT_TOLD) return Set.of();

        WordStart.Following following = WordStart.Following.NOT_KNOWN;
        boolean asksTheNextSound = meant.stream()
                .flatMap(ReadingInPassage::coded)
                .anyMatch(said -> "Vowel".equals(said.before()) || "Cons".equals(said.before()));
        if (after.then() == Then.WORD && asksTheNextSound) {
            try {
                following = WordStart.of(dictionary, found.language(), after.word());
            } catch (ApiIntegrationException unavailable) {
                // The neighbour's entry is an extra: without it the sheet stands as it is.
            }
        }

        Set<UUID> said = new HashSet<>();
        for (LexemeView lexeme : meant) {
            for (PronunciationView reading : coded(lexeme).toList()) {
                boolean weak = Boolean.TRUE.equals(reading.weak());
                if (weak && after.then() != Then.WORD) continue;
                if (reading.before() == null
                        ? senseId != null || standing.stream().allMatch(other -> hasWeak(other, reading))
                        : holds(reading, lexeme.pos(), after, following)) {
                    said.add(reading.id());
                }
            }
        }
        return said;
    }

    private static boolean holds(PronunciationView reading, String pos, After after, WordStart.Following following) {
        return switch (reading.before()) {
            case "Pause" -> after.then() == Then.PAUSE;
            case "Vowel", "Cons" -> {
                Set<String> company = GOES_WITH.get(pos);
                boolean together =
                        company == null || following.partsOfSpeech().stream().anyMatch(company::contains);
                WordStart wanted = "Vowel".equals(reading.before()) ? WordStart.VOWEL : WordStart.CONSONANT;
                yield after.then() == Then.WORD && together && following.in(reading.variety()) == wanted;
            }
            default -> false;
        };
    }

    /** The lexeme's own readings that say in code when they are the one said. */
    private static Stream<PronunciationView> coded(LexemeView lexeme) {
        return lexeme.pronunciations() == null
                ? Stream.empty()
                : lexeme.pronunciations().stream()
                        .filter(said -> said.formId() == null
                                && said.id() != null
                                && (said.before() != null || Boolean.TRUE.equals(said.weak())));
    }

    private static boolean hasWeak(LexemeView lexeme, PronunciationView reading) {
        return coded(lexeme)
                .anyMatch(other -> Boolean.TRUE.equals(other.weak())
                        && Objects.equals(other.variety(), reading.variety())
                        && Objects.equals(other.phonemic(), reading.phonemic()));
    }

    /**
     * Whether the reader's word is the lexeme's lemma as it stands, and not one of its forms, whose sound is its own
     * (grands, not grand): the lemma itself, or the lemma with its last letter cut by an apostrophe (l', qu').
     */
    private static boolean standsAs(LexemeView lexeme, String word) {
        String lemma = lexeme.lemma() == null ? "" : plain(lexeme.lemma());
        if (lemma.equalsIgnoreCase(word) || word.equalsIgnoreCase(lexeme.headword())) return true;
        return word.endsWith("'")
                && word.length() == lemma.length()
                && lemma.regionMatches(true, 0, word, 0, word.length() - 1);
    }

    /** What follows the one place {@code word} stands at in {@code passage}. */
    private static After after(String passage, String word) {
        if (passage.strip().equalsIgnoreCase(word)) return After.NOT_TOLD; // the word alone is no passage
        boolean cut = word.endsWith("'");
        var place = Pattern.compile(
                        "(?<![" + LETTERS + HYPHENS + "])" + Pattern.quote(word)
                                + (cut ? "" : "(?![" + LETTERS + "'" + HYPHENS + "])"),
                        Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE)
                .matcher(passage);
        if (!place.find()) return After.NOT_TOLD;
        String rest = passage.substring(place.end());
        if (place.find()) return After.NOT_TOLD;
        String ahead = cut ? rest : rest.stripLeading();
        var next = NEXT_WORD.matcher(ahead);
        if ((cut || ahead.length() < rest.length()) && next.find()) {
            String following =
                    next.group(1).replaceFirst("^['" + HYPHENS + "]+", "").replaceFirst("['" + HYPHENS + "]+$", "");
            return following.isEmpty() ? After.NOT_TOLD : new After(Then.WORD, following);
        }
        return PAUSE.matcher(rest).find() ? new After(Then.PAUSE, null) : After.NOT_TOLD;
    }

    private static String plain(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFC)
                .replace('’', '\'')
                .strip();
    }
}
