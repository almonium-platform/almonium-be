package com.almonium.learning.book.service;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.dto.response.BookExamplesResponse;
import com.almonium.learning.book.dto.response.BookExamplesResponse.Edition;
import com.almonium.learning.book.dto.response.BookExamplesResponse.Example;
import com.almonium.learning.book.dto.response.BookExamplesResponse.Sense;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.BookRepository.ExampleEdition;
import com.almonium.learning.book.service.StudioClient.BookSentence;
import com.almonium.learning.rights.service.ReadingRights;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

/**
 * Book sentences that show a looked-up word, for Discover and the public dictionary. Studio picks and keeps them; nothing is stored here.
 * This keeps the ones from books this reader may open, puts the best first, and names each book from its own
 * record.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class BookExampleService {
    static final int EXAMPLES_PER_SENSE = 3;
    /** Longer than any headword or phrase the dictionary holds; Studio is not asked about more. */
    static final int LONGEST_ENTRY = 100;

    StudioClient studio;
    BookRepository books;
    ReadingRights rights;

    private enum Audience {
        READER,
        PUBLIC_DICTIONARY
    }

    public BookExamplesResponse examplesFor(Language language, String entry) {
        String word = entry == null ? "" : entry.strip();
        return new BookExamplesResponse(word, language, examples(language, word, Audience.READER));
    }

    /** A new Lexicon language may have no matching book language yet. The dictionary still stands alone. */
    public List<Sense> examplesForDictionary(String code, String headword) {
        Language language;
        try {
            language = Language.valueOf(code.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException unknownLanguage) {
            return List.of();
        }
        try {
            return examples(language, headword, Audience.PUBLIC_DICTIONARY);
        } catch (DataAccessException unavailable) {
            log.warn("Omitting dictionary passages because edition rights could not be checked", unavailable);
            return List.of();
        }
    }

    // No transaction: the one query needs none, and a database connection must not wait on Studio.
    private List<Sense> examples(Language language, String word, Audience audience) {
        if (word.isBlank() || word.length() > LONGEST_ENTRY) return List.of();
        List<BookSentence> sentences = studio.bookSentences(language, word);
        if (sentences.isEmpty()) return List.of();
        Set<String> slugs = sentences.stream().map(BookSentence::editionSlug).collect(Collectors.toSet());
        List<ExampleEdition> eligible =
                switch (audience) {
                    case READER ->
                        rights.readable(books.findExampleEditionsByEditionSlugIn(slugs), ExampleEdition::workSlug);
                    case PUBLIC_DICTIONARY -> books.findWorldwideExampleEditions(slugs, language);
                };
        var open = eligible.stream()
                .collect(Collectors.toMap(ExampleEdition::editionSlug, Function.identity(), (first, same) -> first));
        Map<String, List<BookSentence>> bySense = new LinkedHashMap<>();
        for (BookSentence sentence : sentences) {
            if (open.containsKey(sentence.editionSlug())) {
                bySense.computeIfAbsent(sentence.senseKey(), key -> new ArrayList<>())
                        .add(sentence);
            }
        }
        return bySense.entrySet().stream()
                .map(sense -> new Sense(sense.getKey(), best(sense.getValue(), open, audience)))
                .toList();
    }

    /**
     * Sentences a learner can follow alone first, then editions that are not translations, then Studio's score; one
     * sentence a work, three a sense. On literary pages prefer the original wording among equally clear sentences.
     */
    private List<Example> best(List<BookSentence> sentences, Map<String, ExampleEdition> open, Audience audience) {
        Comparator<BookSentence> order = Comparator.comparing((BookSentence sentence) -> !sentence.clear())
                .thenComparing(sentence -> audience == Audience.PUBLIC_DICTIONARY
                        && !"original".equals(open.get(sentence.editionSlug()).editionType()))
                .thenComparing(sentence -> open.get(sentence.editionSlug()).translation())
                .thenComparing(Comparator.comparingDouble(BookSentence::score).reversed());
        Set<String> works = new HashSet<>();
        List<Example> examples = new ArrayList<>();
        for (BookSentence sentence : sentences.stream().sorted(order).toList()) {
            ExampleEdition edition = open.get(sentence.editionSlug());
            if (!works.add(edition.workSlug() == null ? edition.editionSlug() : edition.workSlug())) continue;
            examples.add(new Example(
                    sentence.text(),
                    sentence.wordStart(),
                    sentence.wordEnd(),
                    sentence.chapterSequence(),
                    new Edition(
                            edition.editionSlug(),
                            edition.title(),
                            edition.author(),
                            edition.cefrLevel(),
                            edition.editionType())));
            if (examples.size() == EXAMPLES_PER_SENSE) break;
        }
        return examples;
    }
}
