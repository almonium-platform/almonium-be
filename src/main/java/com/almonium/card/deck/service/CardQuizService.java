package com.almonium.card.deck.service;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.deck.dto.response.SharedWordDto;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.SenseView;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.SplittableRandom;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/** A round contains only a public card id and a shuffle seed. The card itself is opened after the guess. */
@Service
@RequiredArgsConstructor
public class CardQuizService {
    private final SharedLinkService shares;
    private final Dictionary dictionary;

    public record Question(Language language, String prompt, boolean reverse, List<String> choices) {}

    public Optional<Question> question(UUID publicId, long round) {
        var card = shares.viewCard(publicId);
        var word = card.word();
        var translation = word.translations().stream()
                .map(String::strip)
                .filter(value -> !value.isEmpty() && !key(value).equals(key(word.entry())))
                .findFirst();
        if (word.entry().isBlank()) return Optional.empty();

        var language = card.language().name().toLowerCase(Locale.ROOT);
        var lexemes = dictionary.lookup(language, word.entry()).stream()
                .flatMap(entry -> entry.lexemes().stream())
                .toList();
        var senses =
                lexemes.stream().flatMap(lexeme -> lexeme.senses().stream()).toList();
        String meaning = translation.orElseGet(() -> {
            if (word.selectedSense() != null && !word.selectedSense().isBlank()) {
                return word.selectedSense().strip().replaceFirst("^\\d+:\\s+", "");
            }
            return senses.stream()
                    .map(SenseView::definition)
                    .filter(d -> d != null && !d.isBlank())
                    .findFirst()
                    .orElse("");
        });
        if (meaning.isBlank() || key(meaning).equals(key(word.entry()))) return Optional.empty();
        // A saved translation has no language tag. Only mix in other translations when we know its language.
        var languages = senses.stream()
                .flatMap(sense -> sense.glosses().entrySet().stream())
                .filter(row -> row.getValue().stream()
                        .anyMatch(gloss -> key(gloss.text()).equals(key(meaning))))
                .map(Map.Entry::getKey)
                .distinct()
                .toList();
        String fluent = languages.size() == 1 && translation.isPresent() ? languages.getFirst() : null;
        var rules = filters(lexemes, word, meaning);
        String target = fluent == null ? language : fluent;
        var page = dictionary.deck(language, target, Map.copyOf(rules), 0, 50);
        if (page.items().size() < 8 && rules.remove("level") != null) {
            page = dictionary.deck(language, target, rules, 0, 50);
        }
        var random =
                new SplittableRandom(round ^ publicId.getMostSignificantBits() ^ publicId.getLeastSignificantBits());
        // Each level starts with the most frequent headwords, even for rare senses of common words.
        if (page.total() > 100) {
            int offset = random.nextInt(50, Math.toIntExact(page.total()) - 49);
            page = dictionary.deck(language, target, rules, offset, 50);
        }
        var candidates = new ArrayList<>(page.items());
        Collections.shuffle(candidates, random);
        if (fluent != null && meaning.length() <= 80) {
            var options = choices(word, senses, candidates, meaning, false, random);
            if (!options.isEmpty()) return Optional.of(new Question(card.language(), word.entry(), false, options));
        }
        var options = choices(word, senses, candidates, word.entry(), true, random);
        return options.isEmpty()
                ? Optional.empty()
                : Optional.of(new Question(card.language(), meaning, true, options));
    }

    /** Cards kept before lookup, for example from a book, may carry only the word. */
    private static Map<String, List<String>> filters(List<LexemeView> lexemes, SharedWordDto word, String meaning) {
        var rules = new HashMap<String, List<String>>();
        if (word.partOfSpeech() != null && !word.partOfSpeech().isBlank()) {
            rules.put("pos", List.of(word.partOfSpeech().toUpperCase(Locale.ROOT)));
        }
        for (var lexeme : lexemes) {
            if (lexeme.pos() != null) rules.putIfAbsent("pos", List.of(lexeme.pos()));
            for (var sense : lexeme.senses()) {
                if (meaning.equals(sense.definition())
                        || sense.glosses().values().stream()
                                .flatMap(List::stream)
                                .anyMatch(gloss -> key(gloss.text()).equals(key(meaning)))) {
                    if (lexeme.pos() != null) rules.put("pos", List.of(lexeme.pos()));
                    if ("word".equals(lexeme.kind())) rules.put("kind", List.of("word"));
                    if (sense.cefr() != null) rules.put("level", List.of(sense.cefr()));
                    return rules;
                }
            }
        }
        return rules;
    }

    private static List<String> choices(
            SharedWordDto word,
            List<SenseView> senses,
            List<Dictionary.DeckSense> pool,
            String answer,
            boolean reverse,
            SplittableRandom random) {
        Set<String> excluded = new HashSet<>();
        excluded.add(key(word.entry()));
        word.translations().forEach(text -> excluded.add(key(text)));
        // A translation of a different sense of this same word would also be a defensible answer.
        for (var sense : senses) {
            sense.glosses().values().forEach(glosses -> glosses.forEach(gloss -> excluded.add(key(gloss.text()))));
        }
        var options = new ArrayList<>(List.of(answer));
        for (var candidate : pool) {
            if (excluded.contains(key(candidate.word()))) continue;
            String gloss = candidate.translation();
            if (gloss != null && Arrays.stream(gloss.split(", ")).anyMatch(t -> excluded.contains(key(t)))) {
                continue;
            }
            String option = reverse ? candidate.word() : gloss == null ? "" : gloss.split(", ", 2)[0];
            option = option.strip();
            if (option.isEmpty() || option.length() > 80 || !excluded.add(key(option))) continue;
            options.add(option);
            if (options.size() == 4) {
                Collections.shuffle(options, random);
                return options;
            }
        }
        return List.of();
    }

    private static String key(String value) {
        return Normalizer.normalize(value.strip(), Normalizer.Form.NFKC).toLowerCase(Locale.ROOT);
    }
}
