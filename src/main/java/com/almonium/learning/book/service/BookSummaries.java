package com.almonium.learning.book.service;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.rights.service.ReadingRights;
import jakarta.persistence.EntityNotFoundException;
import java.io.IOException;
import java.time.Instant;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

/** Studio supplies the approved guides. Only the small discovery index is cached. */
@Slf4j
@Service
public class BookSummaries {
    private final Map<String, Copy> pilots;
    private final StudioClient studio;
    private List<Copy> studioGuides;
    private Map<String, Copy> index;
    private Instant refreshAt = Instant.MIN;
    private final BookRepository books;
    private final ReadingRights rights;

    public BookSummaries(ObjectMapper mapper, BookRepository books, ReadingRights rights, StudioClient studio)
            throws IOException {
        this.studio = studio;
        this.books = books;
        this.rights = rights;
        var resource = new ClassPathResource("book-summaries.json");
        pilots = Arrays.stream(mapper.readValue(resource.getContentAsByteArray(), Copy[].class))
                .collect(Collectors.toUnmodifiableMap(Copy::workSlug, Function.identity()));
    }

    // A sitemap rebuild checks every edition. One index request covers the entire shelf.
    private synchronized Map<String, Copy> index() {
        if (Instant.now().isBefore(refreshAt)) return index;
        var byWork = new HashMap<>(pilots);
        try {
            studioGuides = List.copyOf(studio.summaryIndex());
            for (Copy entry : studioGuides) {
                byWork.put(entry.workSlug(), entry);
            }
        } catch (RestClientException unavailable) {
            log.warn("Studio summary index unavailable: {}", unavailable.getMessage());
            // A Studio that does not answer has not withdrawn its guides: the last list read stands.
            if (index == null) index = pilots;
            refreshAt = Instant.now().plusSeconds(studioGuides == null ? 5 : 60);
            return index;
        }
        index = Map.copyOf(byWork);
        refreshAt = Instant.now().plusSeconds(60);
        return index;
    }

    // Share the same Studio read with local readers. Bundled guides are resolved by each app.
    synchronized List<Copy> publishedIndex() {
        index();
        if (studioGuides == null) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Studio summary index unavailable");
        }
        return studioGuides;
    }

    public boolean hasSummary(Book book) {
        return guide(book).isPresent();
    }

    /** Where this edition's own guide is read: the original's, or a translation's in its language. */
    public Optional<String> path(Book book) {
        return guide(book).map(this::path);
    }

    /**
     * The guide to offer beside this edition. An adapted level tells the same story, so it has the guide of the
     * edition it was adapted from, in its own language. The sitemap asks {@link #path}, which names a page once.
     */
    public Optional<String> pathBeside(Book book) {
        return path(book)
                .or(() -> Optional.ofNullable(book.getWorkSlug())
                        .map(index()::get)
                        .filter(original -> published(original).isPresent())
                        .flatMap(original -> Stream.concat(Stream.of(original), original.renderings())
                                .filter(copy -> published(copy)
                                        .filter(source -> source.getLanguage() == book.getLanguage())
                                        .isPresent())
                                .findFirst())
                        .map(this::path));
    }

    private String path(Copy copy) {
        Copy original = index().get(copy.workSlug());
        return "/summaries/" + copy.workSlug() + (copy == original ? "" : "/" + tag(copy));
    }

    private Optional<Copy> guide(Book book) {
        Copy original = book.getWorkSlug() == null ? null : index().get(book.getWorkSlug());
        if (original == null) return Optional.empty();
        if (matches(original, book)) return Optional.of(original);
        // A translated guide is read beside the original's, never without it.
        return published(original)
                .flatMap(shown -> original.renderings()
                        .filter(copy -> matches(copy, book))
                        .findFirst());
    }

    private static String tag(Copy copy) {
        return copy.language().toLowerCase(Locale.ROOT);
    }

    /** A guide's recaps link to pieces, so its count is of pieces and not of the author's chapters. */
    private static boolean matches(Copy copy, Book book) {
        return copy != null
                && book != null
                && copy.workSlug().equals(book.getWorkSlug())
                && copy.editionSlug().equals(book.getEditionSlug())
                && copy.sourceHash().equals(book.getSourceHash())
                && copy.chapterCount().equals(book.getPieceCount());
    }

    public List<Title> titles() {
        var index = index();
        var editions = index.values().stream()
                .flatMap(copy -> Stream.concat(Stream.of(copy), copy.renderings()))
                .map(Copy::editionSlug)
                .toList();
        Map<String, Book> shelf = rights.readable(books.findByEditionSlugIn(editions), Book::getWorkSlug).stream()
                .collect(Collectors.toMap(Book::getEditionSlug, Function.identity(), (first, second) -> first));
        return index.values().stream()
                .filter(copy -> matches(copy, shelf.get(copy.editionSlug())))
                .map(copy -> Title.of(
                        shelf.get(copy.editionSlug()),
                        copy.renderings()
                                .filter(rendering -> matches(rendering, shelf.get(rendering.editionSlug())))
                                .map(BookSummaries::tag)
                                .toList()))
                .sorted(Comparator.comparing(Title::title))
                .toList();
    }

    /** The nginx check tests existence only. Content always goes through the country gate. */
    public boolean exists(String workSlug, String language) {
        Copy original = index().get(workSlug);
        return published(original).isPresent()
                && (language == null
                        || rendering(original, language)
                                .flatMap(this::published)
                                .isPresent());
    }

    public Summary read(String workSlug, String language) {
        Copy original = index().get(workSlug);
        Book source = published(original).orElseThrow(() -> new EntityNotFoundException("Summary not found"));
        Copy entry = language == null
                ? original
                : rendering(original, language).orElseThrow(() -> new EntityNotFoundException("Summary not found"));
        Book book = language == null
                ? source
                : published(entry).orElseThrow(() -> new EntityNotFoundException("Summary not found"));
        rights.requireReadable(book);
        Copy copy = entry == pilots.get(workSlug)
                ? entry
                : studio.summary(workSlug, language == null ? null : entry.language())
                        .filter(page -> matches(page, book))
                        .orElseThrow(() -> new EntityNotFoundException("Summary not found"));
        return new Summary(
                Title.of(
                        book,
                        original.renderings()
                                .filter(rendering -> published(rendering).isPresent())
                                .map(BookSummaries::tag)
                                .toList()),
                copy.nutshell(),
                copy.chapters(),
                copy.language(),
                tag(original),
                copy.quick(),
                copy.detailed(),
                copy.ending(),
                copy.characters(),
                copy.themes(),
                editions(book));
    }

    /**
     * Where a chapter of this guide can be read: the guide's own edition, then its adapted levels from the hardest to
     * the easiest. A level cut into other pieces is left out, because the guide's links would open the wrong ones.
     */
    private List<Edition> editions(Book book) {
        return Stream.concat(
                        Stream.of(book),
                        books.findByWorkSlug(book.getWorkSlug()).stream()
                                .filter(level -> "adaptation".equals(level.getEditionType())
                                        && level.getLanguage() == book.getLanguage()
                                        && level.getCefrLevel() != null
                                        && Objects.equals(level.getPieceCount(), book.getPieceCount()))
                                .sorted(Comparator.comparing(Book::getCefrLevel).reversed()))
                .map(edition -> new Edition(edition.getEditionSlug(), edition.getCefrLevel()))
                .toList();
    }

    private static Optional<Copy> rendering(Copy original, String language) {
        return original == null
                ? Optional.empty()
                : original.renderings()
                        .filter(copy -> copy.language().equalsIgnoreCase(language))
                        .findFirst();
    }

    private Optional<Book> published(Copy entry) {
        return Optional.ofNullable(entry)
                .flatMap(copy -> books.findByEditionSlug(copy.editionSlug()))
                .filter(book -> matches(entry, book));
    }

    record Copy(
            String workSlug,
            String editionSlug,
            String sourceHash,
            Integer chapterCount,
            String nutshell,
            List<Chapter> chapters,
            String language,
            String quick,
            String detailed,
            String ending,
            List<Note> characters,
            List<Note> themes,
            List<Copy> translations) {
        /** The guides of our translations of this book, each in its language. */
        Stream<Copy> renderings() {
            return translations == null ? Stream.empty() : translations.stream();
        }
    }

    /** One guide's book and its language, with the languages the same guide can be read in besides that one. */
    public record Title(
            String workSlug,
            String editionSlug,
            String title,
            String author,
            int year,
            String coverUrl,
            String language,
            List<String> translations) {
        static Title of(Book book, List<String> translations) {
            return new Title(
                    book.getWorkSlug(),
                    book.getEditionSlug(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublicationYear(),
                    book.getCoverUrl(),
                    book.getLanguage().name().toLowerCase(Locale.ROOT),
                    translations);
        }
    }

    public record Note(String label, String explanation) {}

    public record Summary(
            Title book,
            String nutshell,
            List<Chapter> chapters,
            String language,
            String original,
            String quick,
            String detailed,
            String ending,
            List<Note> characters,
            List<Note> themes,
            List<Edition> editions) {}

    public record Edition(String editionSlug, CEFR cefrLevel) {}

    public record Chapter(int sequence, String heading, String recap) {}
}
