package com.almonium.learning.book.service;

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
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import tools.jackson.databind.ObjectMapper;

/** Studio supplies the approved guides. Only the small discovery index is cached. */
@Slf4j
@Service
public class BookSummaries {
    private final Map<String, Copy> pilots;
    private final StudioClient studio;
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
            for (Copy entry : studio.summaryIndex()) {
                byWork.put(entry.workSlug(), entry);
            }
        } catch (RestClientException unavailable) {
            log.warn("Studio summary index unavailable: {}", unavailable.getMessage());
        }
        index = Map.copyOf(byWork);
        refreshAt = Instant.now().plusSeconds(60);
        return index;
    }

    public boolean hasSummary(Book book) {
        return book.getWorkSlug() != null && matches(index().get(book.getWorkSlug()), book);
    }

    private static boolean matches(Copy copy, Book book) {
        return copy != null
                && copy.workSlug().equals(book.getWorkSlug())
                && copy.editionSlug().equals(book.getEditionSlug())
                && copy.sourceHash().equals(book.getSourceHash())
                && copy.chapterCount().equals(book.getChapterCount());
    }

    public List<Title> titles() {
        var index = index();
        var editions = index.values().stream().map(Copy::editionSlug).toList();
        return rights.readable(books.findByEditionSlugIn(editions), Book::getWorkSlug).stream()
                .filter(book -> matches(index.get(book.getWorkSlug()), book))
                .map(Title::of)
                .sorted(Comparator.comparing(Title::title))
                .toList();
    }

    /** The nginx check tests existence only. Content always goes through the country gate. */
    public boolean exists(String workSlug) {
        return published(index().get(workSlug)).isPresent();
    }

    public Summary read(String workSlug) {
        Copy entry = index().get(workSlug);
        Book book = published(entry).orElseThrow(() -> new EntityNotFoundException("Summary not found"));
        rights.requireReadable(book);
        Copy copy = entry == pilots.get(workSlug)
                ? entry
                : studio.summary(workSlug)
                        .filter(page -> matches(page, book))
                        .orElseThrow(() -> new EntityNotFoundException("Summary not found"));
        return new Summary(
                Title.of(book),
                copy.nutshell(),
                copy.chapters(),
                copy.language(),
                copy.quick(),
                copy.detailed(),
                copy.ending(),
                copy.characters(),
                copy.themes());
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
            List<Note> themes) {}

    public record Title(String workSlug, String editionSlug, String title, String author, int year, String coverUrl) {
        static Title of(Book book) {
            return new Title(
                    book.getWorkSlug(),
                    book.getEditionSlug(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublicationYear(),
                    book.getCoverUrl());
        }
    }

    public record Note(String label, String explanation) {}

    public record Summary(
            Title book,
            String nutshell,
            List<Chapter> chapters,
            String language,
            String quick,
            String detailed,
            String ending,
            List<Note> characters,
            List<Note> themes) {}

    public record Chapter(int sequence, String heading, String recap) {}
}
