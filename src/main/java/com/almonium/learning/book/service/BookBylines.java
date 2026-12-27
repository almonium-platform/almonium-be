package com.almonium.learning.book.service;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.BookRepository.Byline;
import com.almonium.learning.book.service.LibraryDirectory.Author;
import com.almonium.learning.catalog.service.WikidataCatalogSource;
import com.almonium.learning.catalog.service.WikidataCatalogSource.AuthorLanguage;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/** The catalogue name identifies the author. An edition credits them in its own language. */
@Service
public class BookBylines {
    private final BookRepository books;
    private final LibraryDirectory directory;
    private final WikidataCatalogSource wikidata;
    private final Map<AuthorLanguage, String> names = new ConcurrentHashMap<>();

    public BookBylines(BookRepository books, LibraryDirectory directory, WikidataCatalogSource wikidata) {
        this.books = books;
        this.directory = directory;
        this.wikidata = wikidata;
        for (String[] row : LibraryDirectory.rows("bylines")) {
            names.put(new AuthorLanguage(row[0], row[1]), row[2]);
        }
    }

    /** Publication never waits on a remote lookup. New names are picked up after commit. */
    void localize(Book book) {
        var writers = directory.writers(Set.of(book.getWorkSlug())).get(book.getWorkSlug());
        book.setAuthor(credit(writers, book.getLanguage(), book.getOriginalLanguage(), book.getAuthor()));
    }

    /** Keep a distinct title-page credit. Replace only a catalogue name or a copied original byline. */
    private String credit(List<Author> writers, Language language, Language original, String author) {
        if (writers.isEmpty()) return author;
        String catalogue = writers.stream().map(Author::name).collect(Collectors.joining(", "));
        if (author.equals(catalogue)) return localized(writers, language, author);
        if (original != null && original != language && author.equals(localized(writers, original, catalogue))) {
            return localized(writers, language, author);
        }
        return author;
    }

    private static AuthorLanguage key(Author writer, Language language) {
        return new AuthorLanguage(writer.wikidataId(), language.name().toLowerCase(Locale.ROOT));
    }

    private String localized(List<Author> writers, Language language, String fallback) {
        var labels =
                writers.stream().map(writer -> names.get(key(writer, language))).toList();
        if (labels.stream().anyMatch(name -> name == null || name.isEmpty())) return fallback;
        String value = String.join(", ", labels);
        return value.length() <= 255 ? value : fallback;
    }

    void refresh() {
        List<Byline> shelf = books.findAllBy();
        if (shelf.isEmpty()) return;
        var writers = directory.writers(shelf.stream().map(Byline::workSlug).collect(Collectors.toSet()));
        Map<Byline, List<Author>> pending = new HashMap<>();
        Set<AuthorLanguage> missing = new HashSet<>();
        for (Byline book : shelf) {
            var authors = writers.get(book.workSlug());
            if (authors.isEmpty()) continue;
            Set<AuthorLanguage> keys = new HashSet<>();
            for (Author author : authors) {
                keys.add(key(author, book.language()));
                if (book.originalLanguage() != null && book.originalLanguage() != book.language()) {
                    keys.add(key(author, book.originalLanguage()));
                }
            }
            if (names.keySet().containsAll(keys)) {
                update(book, authors);
            } else {
                pending.put(book, authors);
                missing.addAll(keys);
            }
        }
        missing.removeAll(names.keySet());
        if (missing.isEmpty()) return;
        var found = wikidata.authorNames(List.copyOf(missing));
        // Remember absent labels too, so one missing language doesn't cause a query on every publication.
        missing.forEach(k -> names.put(k, found.getOrDefault(k, "")));
        pending.forEach(this::update);
    }

    private void update(Byline book, List<Author> authors) {
        String value = credit(authors, book.language(), book.originalLanguage(), book.author());
        if (!value.equals(book.author())) {
            books.replaceAuthor(book.id(), book.workSlug(), book.language(), book.author(), value);
        }
    }
}
