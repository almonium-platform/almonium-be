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
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

/**
 * Book sentences that show a looked-up word, for Discover. Studio picks and keeps them; nothing is stored here.
 * This keeps the ones from books this reader may open, puts the best first, and names each book from its own
 * record.
 */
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

    // No transaction: the one query needs none, and a database connection must not wait on Studio.
    public BookExamplesResponse examplesFor(Language language, String entry) {
        String word = entry == null ? "" : entry.strip();
        if (word.isEmpty() || word.length() > LONGEST_ENTRY) {
            return new BookExamplesResponse(word, language, List.of());
        }
        List<BookSentence> sentences = studio.bookSentences(language, word);
        if (sentences.isEmpty()) {
            return new BookExamplesResponse(word, language, List.of());
        }
        Map<String, ExampleEdition> open = openEditions(sentences);
        Map<String, List<BookSentence>> bySense = new LinkedHashMap<>();
        for (BookSentence sentence : sentences) {
            if (open.containsKey(sentence.editionSlug())) {
                bySense.computeIfAbsent(sentence.senseKey(), key -> new ArrayList<>())
                        .add(sentence);
            }
        }
        List<Sense> senses = bySense.entrySet().stream()
                .map(sense -> new Sense(sense.getKey(), best(sense.getValue(), open)))
                .toList();
        return new BookExamplesResponse(word, language, senses);
    }

    /** The published editions among the sentences' books that the reader's country may read, by edition slug. */
    private Map<String, ExampleEdition> openEditions(List<BookSentence> sentences) {
        Set<String> slugs = sentences.stream().map(BookSentence::editionSlug).collect(Collectors.toSet());
        return rights.readable(books.findExampleEditionsByEditionSlugIn(slugs), ExampleEdition::workSlug).stream()
                .collect(Collectors.toMap(ExampleEdition::editionSlug, Function.identity(), (first, same) -> first));
    }

    /**
     * Sentences a learner can follow alone first, then editions that are not translations, then Studio's score; one
     * sentence a work, three a sense.
     */
    private List<Example> best(List<BookSentence> sentences, Map<String, ExampleEdition> open) {
        Comparator<BookSentence> order = Comparator.comparing((BookSentence sentence) -> !sentence.clear())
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
