package com.almonium.learning.book.service;

import com.almonium.config.properties.AppProperties;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.rights.model.entity.WorkRightsBlock;
import com.almonium.learning.rights.service.WorkRightsService;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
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
            latest = new Built(build(books, sequences), sequences, version, complete);
            return latest.files().getFirst();
        } catch (RestClientException | IllegalStateException unavailable) {
            log.warn("Sitemap reuses known chapter sequences; Studio unavailable: {}", unavailable.getMessage());
        }
        Map<String, List<Integer>> sequences = latest == null ? Map.of() : latest.sequences();
        latest = new Built(build(books, sequences), sequences, version, false);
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
    private List<String> build(List<Book> books, Map<String, List<Integer>> sequences) {
        List<String> files = new ArrayList<>();
        List<String> paths = new ArrayList<>(STATIC_PATHS);
        if (books.stream().anyMatch(book -> summaries.path(book).isPresent())) paths.add("/summaries");
        for (Book book : books) {
            List<String> own = new ArrayList<>();
            String bookPath = "/books/" + book.getEditionSlug();
            own.add(bookPath);
            summaries.path(book).ifPresent(own::add);
            sequences.getOrDefault(book.getEditionSlug(), List.of()).stream()
                    .sorted()
                    .forEach(sequence -> own.add(bookPath + "/" + sequence));
            if (!paths.isEmpty() && paths.size() + own.size() > urlsPerFile) {
                files.add(document(paths));
                paths = new ArrayList<>();
            }
            paths.addAll(own);
        }
        files.add(document(paths));
        return List.copyOf(files);
    }

    private String document(List<String> paths) {
        StringBuilder xml = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n")
                .append("<urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">\n");
        paths.forEach(path -> appendUrl(xml, path));
        return xml.append("</urlset>\n").toString();
    }

    private void appendUrl(StringBuilder xml, String path) {
        String location = "/".equals(path) ? appProperties.getWebDomain() + "/" : appProperties.getWebDomain() + path;
        xml.append("  <url><loc>").append(HtmlUtils.htmlEscape(location)).append("</loc></url>\n");
    }

    private record Built(
            List<String> files, Map<String, List<Integer>> sequences, long publicationVersion, boolean complete) {}
}
