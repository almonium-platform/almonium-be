package com.almonium.learning.book.service;

import com.almonium.config.properties.AppProperties;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.BookTextCopyStore;
import com.almonium.learning.rights.model.entity.WorkRightsBlock;
import com.almonium.learning.rights.service.WorkRightsService;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.web.client.RestClientException;
import org.springframework.web.util.HtmlUtils;

/**
 * The sitemap a search engine reads (docs/SEO.md in the frontend): the public pages, every catalogue book and each
 * of its chapters, on the app's own domain. Chapter URLs carry the processor's sequence, which need not run 1..n,
 * so the sequences of every published edition are asked of the processor in one call. The document is cut into
 * files of {@link #URLS_PER_FILE} addresses at most: the first is {@code /sitemap-books.xml}, the rest
 * {@code /sitemap-books-2.xml} and on, and the index names them all.
 *
 * <p>The first request or scheduled tick after a publication rebuilds the document. Studio exposes the chapters
 * after the publication call returns, so the scheduler retries if the chapter list is incomplete. A Studio
 * outage reuses the known sequences with the current shelf.
 *
 * <p>A book and its chapters carry the date their text last changed in our own copy of it ({@code lastmod}), and
 * the index gives each file the newest date in it: that is what tells a search engine which file to read again.
 * Pages we hold no date for (the public pages, summaries, a book not copied yet) carry none rather than a guess.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BookSitemapService {
    /** The app's public pages that stand on their own; everything behind sign-in is left out. */
    private static final List<String> STATIC_PATHS =
            List.of("/", "/read", "/discover", "/play", "/pricing", "/terms-of-use", "/privacy-policy");

    private final BookRepository bookRepository;
    private final PublishedBookContentService publishedBookContentService;
    private final AppProperties appProperties;
    private final WorkRightsService workRightsService;
    private final BookSummaries summaries;
    private final BookTextCopyStore textCopies;
    private final LibraryDirectory directory;
    private final AtomicLong publicationVersion = new AtomicLong();

    /** Addresses in one file, under the 50,000 a sitemap file may hold; such a file is about three megabytes. */
    static final int URLS_PER_FILE = 40_000;

    @Setter(AccessLevel.PACKAGE)
    private int urlsPerFile = URLS_PER_FILE;

    private volatile Built latest;

    @TransactionalEventListener
    void publicationChanged(BookPublicationChanged event) {
        publicationVersion.incrementAndGet();
    }

    /** The first file, at {@code /sitemap-books.xml}: the public pages and as many books as fit. */
    public String sitemap() {
        return current().files().getFirst();
    }

    /** File {@code number} of the books sitemap, counted from 1; empty past the last one. */
    public Optional<String> file(int number) {
        List<String> files = current().files();
        return number >= 1 && number <= files.size() ? Optional.of(files.get(number - 1)) : Optional.empty();
    }

    /** How many files the books sitemap is cut into: the index names the first plainly and the rest by number. */
    public int files() {
        return current().files().size();
    }

    /** For each file in order, the newest date a page in it changed; empty for a file with no dated page. */
    public List<Optional<Instant>> changed() {
        return current().changed();
    }

    private Built current() {
        Built built = latest;
        if (isCurrent(built)) return built;
        refreshIfChanged();
        return latest;
    }

    public boolean needsRefresh() {
        Built built = latest;
        return !isCurrent(built) || !built.complete();
    }

    private boolean isCurrent(Built built) {
        return built != null && built.publicationVersion() == publicationVersion.get();
    }

    private synchronized void refreshIfChanged() {
        if (!isCurrent(latest)) refresh();
    }

    /** Serialize builds so an older snapshot cannot replace a newer one. */
    public synchronized String refresh() {
        long version = publicationVersion.get();
        List<Book> books = bookRepository.findAll().stream()
                .filter(book ->
                        !workRightsService.blockedCountries(book.getWorkSlug()).contains(WorkRightsBlock.EVERYWHERE))
                .sorted(Comparator.comparing(Book::getEditionSlug))
                .toList();
        try {
            Map<String, List<Integer>> sequences = publishedBookContentService.chapterSequences();
            boolean complete = books.stream().allMatch(book -> hasExpectedChapters(book, sequences));
            latest = built(books, sequences, version, complete);
            return latest.files().getFirst();
        } catch (RestClientException | IllegalStateException unavailable) {
            log.warn("Sitemap reuses known chapter sequences; Studio unavailable: {}", unavailable.getMessage());
        }
        Map<String, List<Integer>> sequences = latest == null ? Map.of() : latest.sequences();
        latest = built(books, sequences, version, false);
        return latest.files().getFirst();
    }

    private boolean hasExpectedChapters(Book book, Map<String, List<Integer>> sequences) {
        Integer count = book.getChapterCount();
        return count == null
                || sequences.getOrDefault(book.getEditionSlug(), List.of()).size() == count;
    }

    /**
     * The files of the sitemap, none over {@link #urlsPerFile} addresses: a file may hold 50,000 at most
     * (sitemaps.org), and a shelf of a few hundred books is past that with its chapters. A book and its chapters
     * stay in one file, so a file is closed when the next book would not fit.
     */
    private Built built(List<Book> books, Map<String, List<Integer>> sequences, long version, boolean complete) {
        List<List<Page>> files = pages(books, sequences, textCopies.changedAt());
        return new Built(
                files.stream().map(this::document).toList(),
                files.stream().map(BookSitemapService::newest).toList(),
                sequences,
                version,
                complete);
    }

    private List<List<Page>> pages(
            List<Book> books, Map<String, List<Integer>> sequences, Map<String, Instant> changedAt) {
        List<List<Page>> files = new ArrayList<>();
        List<Page> pages = new ArrayList<>();
        STATIC_PATHS.forEach(path -> pages.add(new Page(path, null)));
        if (books.stream().anyMatch(book -> summaries.path(book).isPresent())) pages.add(new Page("/summaries", null));
        List<Page> open = pages;
        var library = directory.build(books);
        List<String> paths = new ArrayList<>();
        if (!library.authors().isEmpty()) paths.add("/authors");
        library.authors().forEach(a -> paths.add("/works/authors/" + a.slug()));
        if (!library.series().isEmpty()) paths.add("/series");
        library.series().forEach(s -> paths.add("/works/series/" + s.slug()));
        for (String path : paths) {
            if (open.size() >= urlsPerFile) {
                files.add(open);
                open = new ArrayList<>();
            }
            open.add(new Page(path, null));
        }
        for (Book book : books) {
            List<Page> own = new ArrayList<>();
            String bookPath = "/books/" + book.getEditionSlug();
            Instant changed = changedAt.get(book.getEditionSlug());
            own.add(new Page(bookPath, changed));
            summaries.path(book).ifPresent(path -> own.add(new Page(path, null)));
            sequences.getOrDefault(book.getEditionSlug(), List.of()).stream()
                    .sorted()
                    .forEach(sequence -> own.add(new Page(bookPath + "/" + sequence, changed)));
            if (!open.isEmpty() && open.size() + own.size() > urlsPerFile) {
                files.add(open);
                open = new ArrayList<>();
            }
            open.addAll(own);
        }
        files.add(open);
        return files;
    }

    private static Optional<Instant> newest(List<Page> pages) {
        return pages.stream().map(Page::changed).filter(Objects::nonNull).max(Comparator.naturalOrder());
    }

    private String document(List<Page> pages) {
        StringBuilder xml = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n")
                .append("<urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">\n");
        pages.forEach(page -> appendUrl(xml, page));
        return xml.append("</urlset>\n").toString();
    }

    private void appendUrl(StringBuilder xml, Page page) {
        String path = page.path();
        String location = "/".equals(path) ? appProperties.getWebDomain() + "/" : appProperties.getWebDomain() + path;
        xml.append("  <url><loc>").append(HtmlUtils.htmlEscape(location)).append("</loc>");
        if (page.changed() != null) {
            xml.append("<lastmod>")
                    .append(page.changed().truncatedTo(ChronoUnit.SECONDS))
                    .append("</lastmod>");
        }
        xml.append("</url>\n");
    }

    /** {@code changed} is null for a page we hold no date for. */
    private record Page(String path, Instant changed) {}

    private record Built(
            List<String> files,
            List<Optional<Instant>> changed,
            Map<String, List<Integer>> sequences,
            long publicationVersion,
            boolean complete) {}
}
