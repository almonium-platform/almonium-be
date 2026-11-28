package com.almonium.learning.play.spelling;

import com.almonium.learning.play.repository.SpellTheSoundStore;
import com.almonium.learning.play.repository.SpellTheSoundStore.Reading;
import com.almonium.learning.play.spelling.SpellingAligner.Cell;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Every aligned word of a variety, with the groups that break the usual pattern marked (design Spell the sound).
 *
 * <p>A group is unusual when a speller hearing its sound would rarely write those letters for it: of every /ʃ/ in the
 * variety's lexicon, fewer than {@link #RARE_SPELLING} are written {@code sci}, so the sci of conscience is marked,
 * while the sh of anguish is not. Schwa is never marked (every vowel letter writes it, so no spelling of it is a
 * pattern to break), a silent final e is the pattern itself, and any other silent group is marked. A word's departure
 * is how many groups it marks; a word with none spells the way it sounds and is not asked.
 *
 * <p>Built once per variety from the lexicon on first use and kept for the life of the process: the alignment is
 * deterministic and the lexicon changes only when entries are published, so a restart picks those up.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SoundSpellingIndex {
    static final double RARE_SPELLING = 0.1;
    private static final Set<String> NEVER_MARKED = Set.of("ə", "ər");

    private final SpellTheSoundStore store;
    private final Map<String, Variety> varieties = new ConcurrentHashMap<>();

    /** A word laid over its sound: its cells, which of them are marked, and how many. */
    public record Word(String lemma, String ipa, List<MarkedCell> cells, int departure, double zipf) {}

    public record MarkedCell(String letters, String sound, boolean unusual) {}

    /** The aligned word for a lemma in a variety, if the lexicon has it and the aligner could cover it. */
    public Optional<Word> word(String language, String variety, String lemma) {
        return Optional.ofNullable(variety(language, variety).words.get(lemma));
    }

    /** The other words of the variety said exactly like this one, most frequent first. */
    public List<String> homophones(String language, String variety, String lemma) {
        Variety index = variety(language, variety);
        Word word = index.words.get(lemma);
        if (word == null) {
            return List.of();
        }
        return index.bySound.getOrDefault(soundKey(word.ipa()), List.of()).stream()
                .filter(other -> !other.equals(lemma))
                .toList();
    }

    private Variety variety(String language, String variety) {
        return varieties.computeIfAbsent(language + "|" + variety, key -> build(language, variety));
    }

    private Variety build(String language, String variety) {
        long started = System.currentTimeMillis();
        List<Reading> readings = store.readings(language, variety);
        Map<String, List<Cell>> aligned = new HashMap<>();
        Map<String, Reading> readingByLemma = new HashMap<>();
        Map<String, Integer> soundCount = new HashMap<>();
        Map<String, Integer> pairCount = new HashMap<>();
        for (Reading reading : readings) {
            SpellingAligner.align(reading.lemma(), reading.ipa()).ifPresent(cells -> {
                aligned.put(reading.lemma(), cells);
                readingByLemma.put(reading.lemma(), reading);
                for (Cell cell : cells) {
                    String sound = SpellingAligner.plain(cell.sound());
                    soundCount.merge(sound, 1, Integer::sum);
                    pairCount.merge(cell.letters() + "|" + sound, 1, Integer::sum);
                }
            });
        }
        Map<String, Word> words = new HashMap<>();
        aligned.forEach((lemma, cells) -> {
            List<MarkedCell> marked = new ArrayList<>();
            int departure = 0;
            for (Cell cell : cells) {
                boolean unusual = unusual(cell, soundCount, pairCount);
                departure += unusual ? 1 : 0;
                marked.add(new MarkedCell(cell.letters(), cell.sound(), unusual));
            }
            Reading reading = readingByLemma.get(lemma);
            words.put(lemma, new Word(lemma, reading.ipa(), List.copyOf(marked), departure, reading.zipf()));
        });
        Map<String, List<String>> bySound = words.values().stream()
                .collect(Collectors.groupingBy(
                        word -> soundKey(word.ipa()),
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                group -> group.stream()
                                        .sorted(Comparator.comparingDouble(Word::zipf)
                                                .reversed())
                                        .map(Word::lemma)
                                        .toList())));
        log.info(
                "Spell the sound: aligned {} of {} {} words in {} ms",
                words.size(),
                readings.size(),
                variety,
                System.currentTimeMillis() - started);
        return new Variety(Map.copyOf(words), Map.copyOf(bySound));
    }

    static boolean unusual(Cell cell, Map<String, Integer> soundCount, Map<String, Integer> pairCount) {
        String sound = SpellingAligner.plain(cell.sound());
        if (sound.isEmpty()) {
            return !"e".equals(cell.letters());
        }
        if (NEVER_MARKED.contains(sound)) {
            return false;
        }
        int total = soundCount.getOrDefault(sound, 0);
        int written = pairCount.getOrDefault(cell.letters() + "|" + sound, 0);
        return total > 0 && (double) written / total < RARE_SPELLING;
    }

    /** A transcription as homophones compare: no slashes, dots or stress, one notation per sound. */
    static String soundKey(String ipa) {
        return SpellingAligner.plain(ipa.replaceAll("[/.\\[\\] ]", ""));
    }

    private record Variety(Map<String, Word> words, Map<String, List<String>> bySound) {}
}
