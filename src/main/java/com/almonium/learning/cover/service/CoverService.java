package com.almonium.learning.cover.service;

import com.almonium.config.properties.CoverProperties;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.cover.client.CommonsClient;
import com.almonium.learning.cover.client.CommonsClient.CommonsFile;
import com.almonium.learning.cover.client.CoverJudge;
import com.almonium.learning.cover.client.WikimediaBusyException;
import com.almonium.learning.cover.dto.CoverArt;
import com.almonium.learning.cover.dto.CoverCandidate;
import com.almonium.learning.cover.dto.CoverCandidates;
import com.almonium.learning.cover.dto.CoverDecision;
import com.almonium.learning.cover.dto.CoverPrint;
import com.almonium.learning.cover.dto.CoverRow;
import com.almonium.learning.cover.model.CoverStatus;
import com.almonium.learning.cover.model.WorkCover;
import com.almonium.learning.cover.repository.WorkCoverRepository;
import jakarta.persistence.EntityNotFoundException;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Finds cover art for the works on the shelf with nobody watching. For one work: the files Wikimedia holds for it,
 * narrowed by the licence rule, shown to a judge, and the one it picks kept as our own copy beside the record of
 * where it came from. A work with no good candidate gets a row saying so and keeps its typographic cover. The judge
 * is a vision model on the owner's plan, asked by the studio ({@code extras/covers.py}) through the internal
 * endpoints, or the API's model asked from here when {@code covers.api-judge} is on.
 *
 * <p>No class-level transaction: a work holds HTTP calls for seconds, and each row is saved on its own.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CoverService {
    private static final Set<String> RASTER = Set.of("image/jpeg", "image/png");
    /** A cover's plate is printed a few hundred pixels wide; many period plates were scanned no larger. */
    private static final int MIN_WIDTH = 320;
    /** Fewer cleared files than this and Commons' search is asked as well. */
    private static final int FEW = 24;
    /** How many candidates the API's model is sent, each as its own image. */
    private static final int API_SHOWN = 12;

    private static final int MAX_QUERIES = 6;

    private static final int MAX_BYTES = 2_000_000;
    private static final int CENTRE = 50;
    private final WorkCoverRepository coverRepository;
    private final BookRepository bookRepository;
    private final CatalogWorkRepository catalogWorkRepository;
    private final CommonsClient commons;
    private final CoverJudge judge;
    private final CoverProperties properties;
    private final Clock clock;
    private final CoverStore store;
    private final CoverPrints prints;

    public List<CoverArt> approved() {
        return coverRepository.approved();
    }

    public List<CoverRow> rows() {
        return coverRepository.rows();
    }

    /** The approved picture, made light for the shelf. The original is read only when no print of it is at hand. */
    public Optional<CoverPrint> print(String workSlug) {
        return coverRepository
                .approvedVersion(workSlug)
                .flatMap(version -> prints.kept(version)
                        .or(() -> coverRepository
                                .findById(workSlug)
                                .filter(cover -> cover.getStatus() == CoverStatus.APPROVED && cover.getImage() != null)
                                .map(prints::make)));
    }

    /** Every work on the shelf, in order. */
    public List<String> works() {
        return bookRepository.findWorkSlugs().stream().sorted().toList();
    }

    /** New works and month-old misses. A takedown never expires. */
    public List<String> pending() {
        Set<String> seen = new HashSet<>(coverRepository.workSlugs());
        seen.removeAll(coverRepository.staleMisses(clock.instant().minus(Duration.ofDays(30))));
        return bookRepository.findWorkSlugs().stream()
                .filter(workSlug -> !seen.contains(workSlug))
                .sorted()
                .toList();
    }

    /** Every pending work, judged from here. Returns how many were; nothing when the plan script is the judge. */
    public int prepareMissing() {
        if (!properties.judgesHere()) {
            return 0;
        }
        int prepared = 0;
        for (String workSlug : pending()) {
            try {
                prepare(workSlug);
                prepared++;
            } catch (RuntimeException e) {
                // One work's failure (a timeout, a malformed answer) must not stop the rest; it is tried again later.
                log.warn("Cover for {} could not be prepared: {}", workSlug, e.getMessage());
            }
        }
        return prepared;
    }

    /**
     * The files a judge may choose one work's cover from: what Wikimedia holds for it, narrowed by the licence rule.
     * The rule lives here and nowhere else, so a judge outside this service is never shown a file it may not take.
     */
    public CoverCandidates candidates(String workSlug) {
        List<Book> editions = bookRepository.findByWorkSlug(workSlug);
        if (editions.isEmpty()) {
            throw new EntityNotFoundException("Work not found");
        }
        Book book = editions.stream()
                .filter(edition -> edition.getOriginalBook() == null)
                .findFirst()
                .orElse(editions.getFirst());
        List<CoverCandidate> found = new ArrayList<>();
        try {
            findIllustrations(workSlug, book, found);
        } catch (WikimediaBusyException busy) {
            // Preserve category results even if the supplemental text search failed.
            return offer(
                    workSlug,
                    book,
                    found,
                    busy.getMessage(),
                    busy.getRetryAfter().toSeconds());
        }
        return offer(workSlug, book, found, found.isEmpty() ? "No illustration cleared on Commons." : "", 0);
    }

    private void findIllustrations(String workSlug, Book book, List<CoverCandidate> found) {
        Optional<String> wikidataId = catalogWorkRepository.findByWorkSlug(workSlug).stream()
                .map(CatalogWork::getWikidataId)
                .filter(id -> id != null && !id.isBlank())
                .findFirst();
        if (wikidataId.isEmpty()) {
            // the catalogue has rows without one (a Gutenberg row never merged with its Wikidata twin)
            wikidataId = commons.findWork(book.getTitle(), book.getAuthor());
        }
        if (wikidataId.isPresent()) {
            List<CommonsFile> files = commons.filesFor(wikidataId.get());
            found.addAll(cleared(files, book.getAuthor()));
            if (found.size() < FEW) {
                found.addAll(cleared(
                        commons.alternativeIllustrations(wikidataId.get(), book.getOriginalLanguage(), files),
                        book.getAuthor()));
            }
        }
        if (found.size() < FEW) {
            found.addAll(cleared(commons.search(searchWords(book)), book.getAuthor()));
        }
    }

    private CoverCandidates offer(String slug, Book book, List<CoverCandidate> found, String note, long retry) {
        Set<String> seen = new HashSet<>();
        List<CoverCandidate> unique =
                found.stream().filter(file -> seen.add(file.pageUrl())).toList();
        return new CoverCandidates(
                slug,
                book.getTitle(),
                book.getAuthor(),
                CoverSearch.deal(unique, CoverCandidate::foundIn, CoverCandidate::title, properties.getMaxCandidates()),
                note,
                book.getPublicationYear(),
                retry);
    }

    /**
     * Pictures that suit a work without having been made for it: what Commons' search finds for the words a judge
     * proposes (a setting, an era, a motif), narrowed by the same licence rule and dealt across the queries. For a
     * book that was never illustrated, a period view of its city is a truer cover than none.
     */
    public CoverCandidates fitting(String workSlug, List<String> queries) {
        List<Book> editions = bookRepository.findByWorkSlug(workSlug);
        if (editions.isEmpty()) {
            throw new EntityNotFoundException("Work not found");
        }
        Book book = editions.stream()
                .filter(edition -> edition.getOriginalBook() == null)
                .findFirst()
                .orElse(editions.getFirst());
        List<CoverCandidate> cleared = new ArrayList<>();
        for (String query : queries.stream().distinct().limit(MAX_QUERIES).toList()) {
            try {
                cleared.addAll(
                        cleared(commons.search(query + " filetype:bitmap", "Search: " + query), book.getAuthor()));
            } catch (WikimediaBusyException busy) {
                if (cleared.isEmpty()) throw busy;
                return offer(
                        workSlug,
                        book,
                        cleared,
                        busy.getMessage(),
                        busy.getRetryAfter().toSeconds());
            }
        }
        return offer(
                workSlug,
                book,
                cleared,
                cleared.isEmpty() ? "No fitting file on Commons passed the licence rule." : "",
                0);
    }

    /** The files that are pictures large enough to print and free to take, each with the category it passed on. */
    private List<CoverCandidate> cleared(List<CommonsFile> files, String author) {
        List<CoverCandidate> cleared = new ArrayList<>();
        for (CommonsFile file : files) {
            if (!RASTER.contains(file.mime())
                    || file.width() < MIN_WIDTH
                    || file.imageUrl().isBlank()
                    || file.copyrighted()) {
                continue;
            }
            CoverLicence.basis(file.hiddenCategories(), properties.getMinYearsSinceDeath())
                    .or(() -> byArtistsDeath(file, author))
                    .ifPresent(basis -> cleared.add(new CoverCandidate(
                            file.title(),
                            file.pageUrl(),
                            file.imageUrl(),
                            file.mime(),
                            file.artist(),
                            file.licence(),
                            basis,
                            file.foundIn())));
        }
        return cleared;
    }

    /**
     * A file Commons marks free in the United States and says no more about: free elsewhere too when its credited
     * artist is known to have died long enough ago. A credit that only repeats the book's author says nothing
     * about who drew the picture, so it settles nothing.
     */
    private Optional<String> byArtistsDeath(CommonsFile file, String author) {
        if (!CoverLicence.freeInTheUnitedStates(file.hiddenCategories())
                || file.artist().isBlank()
                || sameName(file.artist(), author)) {
            return Optional.empty();
        }
        int latest = LocalDate.now(clock).getYear() - properties.getMinYearsSinceDeath() - 1;
        return commons.deathYear(file.artist())
                .filter(year -> year <= latest)
                .map(year -> "PD US; " + file.artist() + " died in " + year);
    }

    private static boolean sameName(String credit, String author) {
        String lastName = author == null || author.isBlank()
                ? ""
                : author.trim().substring(author.trim().lastIndexOf(' ') + 1).toLowerCase(Locale.ROOT);
        return !lastName.isEmpty() && credit.toLowerCase(Locale.ROOT).contains(lastName);
    }

    /** The title in quotes and the author's last name: enough for Commons' search to stay near the book. */
    private static String searchWords(Book book) {
        String author = book.getAuthor() == null ? "" : book.getAuthor().trim();
        String lastName = author.isEmpty() ? "" : author.substring(author.lastIndexOf(' ') + 1);
        return ("\"" + book.getTitle() + "\" " + lastName + " illustration").trim();
    }

    /**
     * Records what a judge decided, replacing whatever was decided before. The chosen file is fetched from its source
     * here, so what is served is the file the record names and never bytes a caller sent.
     */
    public CoverStatus decide(CoverDecision decision) {
        WorkCover cover = new WorkCover();
        cover.setWorkSlug(decision.workSlug());
        cover.setCheckedAt(Instant.now(clock));
        cover.setFocusX(CENTRE);
        cover.setFocusY(CENTRE);
        cover.setReason(decision.reason());
        cover.setModel(decision.model());
        CoverCandidate chosen = decision.chosen();
        if (chosen == null) {
            cover.setStatus(CoverStatus.NONE);
            return store.save(cover);
        }
        if (!CoverSource.allowed(chosen)) {
            throw new IllegalArgumentException("Unknown cover source or image format");
        }
        byte[] image = commons.download(chosen.imageUrl());
        if (image == null || image.length == 0 || image.length > MAX_BYTES) {
            throw new IllegalArgumentException("The chosen file could not be fetched");
        }
        cover.setStatus(CoverStatus.APPROVED);
        cover.setImage(image);
        cover.setContentType(chosen.mime());
        cover.setFocusX(decision.focusX());
        cover.setFocusY(decision.focusY());
        cover.setSourcePageUrl(chosen.pageUrl());
        cover.setArtist(chosen.artist());
        cover.setLicence(chosen.licence());
        cover.setLicenceBasis(chosen.licenceBasis());
        store.save(cover);
        log.info("Cover for {} taken from {}", decision.workSlug(), chosen.pageUrl());
        return CoverStatus.APPROVED;
    }

    /** Looks for one work's cover from here, with the API's vision model, replacing whatever was decided before. */
    public CoverStatus prepare(String workSlug) {
        if (!properties.judgesHere()) {
            throw new IllegalStateException("Covers are chosen on the plan, not from here");
        }
        CoverCandidates offered = candidates(workSlug);
        if (offered.retryAfterSeconds() > 0) {
            throw new WikimediaBusyException(offered.note(), Duration.ofSeconds(offered.retryAfterSeconds()));
        }
        if (offered.candidates().isEmpty()) {
            return decide(new CoverDecision(workSlug, null, CENTRE, CENTRE, offered.note(), null));
        }
        List<CoverJudge.Shown> shown = new ArrayList<>();
        List<CoverCandidate> shownCandidates = new ArrayList<>();
        for (CoverCandidate candidate :
                offered.candidates().stream().limit(API_SHOWN).toList()) {
            byte[] bytes = commons.download(candidate.imageUrl());
            if (bytes != null && bytes.length > 0 && bytes.length <= MAX_BYTES) {
                shown.add(new CoverJudge.Shown(candidate.title(), candidate.mime(), bytes));
                shownCandidates.add(candidate);
            }
        }
        if (shown.isEmpty()) {
            throw new IllegalStateException("No candidate could be downloaded.");
        }
        CoverJudge.Verdict verdict = judge.choose(offered.title(), offered.author(), shown);
        return decide(new CoverDecision(
                workSlug,
                verdict.pick() < 0 ? null : shownCandidates.get(verdict.pick()),
                verdict.focusX(),
                verdict.focusY(),
                verdict.reason(),
                verdict.model()));
    }

    /** Puts a work back among those never looked at, so the next run of the judge takes it again. */
    public void forget(String workSlug) {
        coverRepository.deleteById(workSlug);
    }

    /** An operator takes a cover down. The record of what it was stays; the image goes. */
    @org.springframework.transaction.annotation.Transactional
    public void reject(String workSlug) {
        coverRepository.lockDecisions();
        WorkCover cover =
                coverRepository.findById(workSlug).orElseThrow(() -> new EntityNotFoundException("Cover not found"));
        cover.setStatus(CoverStatus.REJECTED);
        cover.setImage(null);
        coverRepository.save(cover);
    }
}
