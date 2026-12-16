package com.almonium.learning.book.service;

import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.rights.service.ReadingRights;
import jakarta.persistence.EntityNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

/** Edited from Studio recaps. A replacement source needs its chapter links checked again. */
@Service
public class BookSummaries {
    private final Map<String, Copy> byWork;
    private final BookRepository books;
    private final ReadingRights rights;

    public BookSummaries(ObjectMapper mapper, BookRepository books, ReadingRights rights) throws IOException {
        this.books = books;
        this.rights = rights;
        var resource = new ClassPathResource("book-summaries.json");
        byWork = Arrays.stream(mapper.readValue(resource.getContentAsByteArray(), Copy[].class))
                .collect(Collectors.toUnmodifiableMap(Copy::workSlug, Function.identity()));
    }

    public boolean hasSummary(Book book) {
        Copy copy = book.getWorkSlug() == null ? null : byWork.get(book.getWorkSlug());
        return copy != null
                && copy.editionSlug().equals(book.getEditionSlug())
                && copy.sourceHash().equals(book.getSourceHash())
                && copy.chapterCount().equals(book.getChapterCount());
    }

    public List<Title> titles() {
        var editions = byWork.values().stream().map(Copy::editionSlug).toList();
        return rights.readable(books.findByEditionSlugIn(editions), Book::getWorkSlug).stream()
                .filter(this::hasSummary)
                .map(Title::of)
                .sorted(Comparator.comparing(Title::title))
                .toList();
    }

    /** The nginx check tests existence only. Content always goes through the country gate. */
    public boolean exists(String workSlug) {
        return published(workSlug).isPresent();
    }

    public Summary read(String workSlug) {
        Book book = published(workSlug).orElseThrow(() -> new EntityNotFoundException("Summary not found"));
        rights.requireReadable(book);
        Copy copy = byWork.get(workSlug);
        return new Summary(Title.of(book), copy.nutshell(), copy.chapters());
    }

    private Optional<Book> published(String workSlug) {
        return Optional.ofNullable(byWork.get(workSlug))
                .flatMap(copy -> books.findByEditionSlug(copy.editionSlug()))
                .filter(book -> workSlug.equals(book.getWorkSlug()) && hasSummary(book));
    }

    private record Copy(
            String workSlug,
            String editionSlug,
            String sourceHash,
            Integer chapterCount,
            String nutshell,
            List<Chapter> chapters) {}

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

    public record Summary(Title book, String nutshell, List<Chapter> chapters) {}

    public record Chapter(int sequence, String heading, String recap) {}
}
