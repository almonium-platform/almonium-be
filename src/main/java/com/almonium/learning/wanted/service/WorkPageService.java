package com.almonium.learning.wanted.service;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.catalog.dto.response.CatalogHit;
import com.almonium.learning.catalog.dto.response.CatalogHit.CatalogState;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.catalog.service.CatalogSearchService;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.learning.wanted.dto.response.WorkPage;
import com.almonium.learning.wanted.dto.response.WorkPage.ShelfBook;
import com.almonium.learning.wanted.model.enums.WantStatus;
import com.almonium.learning.wanted.repository.WantRepository;
import com.almonium.learning.wanted.repository.WantRepository.WantGroup;
import jakarta.persistence.EntityNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * The page of a work that is not on the shelf (W15 under copyright, W16 wantable, W17 with a date, W19 when its
 * text can be fetched at once). One answer carries what all of them show: the catalogue's verdict for this reader,
 * the work's place in the queue, and the shelf's books by the same author. A visit is counted as demand, like a
 * search that found the work.
 */
@Service
@RequiredArgsConstructor
public class WorkPageService {
    static final int MEANWHILE = 3;

    private final CatalogSearchService catalogSearchService;
    private final CatalogWorkRepository catalogWorkRepository;
    private final BookRepository bookRepository;
    private final WantRepository wantRepository;
    private final PreparationService preparationService;
    private final LiveBookService liveBookService;
    private final ReadingRights readingRights;

    public WorkPage page(UUID catalogWorkId, Language language) {
        CatalogWork work = catalogWorkRepository
                .findById(catalogWorkId)
                .orElseThrow(() -> new EntityNotFoundException("Work not found"));
        CatalogHit hit = catalogSearchService.work(catalogWorkId, language);

        String editionSlug = hit.state() == CatalogState.ON_SHELF ? shelved(work, language) : null;
        Integer rank = null;
        Integer stagesDone = null;
        boolean beingPrepared = false;
        if (language != null && hit.state() != CatalogState.ON_SHELF) {
            rank = rank(catalogWorkId, language);
            var preparation = preparationService
                    .find(catalogWorkId, language)
                    .filter(found -> !"failed".equals(found.getPhase()) && !"published".equals(found.getPhase()));
            // a book arriving live is shown by its own wait (W19), not as a slow preparation
            beingPrepared = preparation.isPresent()
                    && !PreparationService.REPORTER_LIVE.equals(
                            preparation.get().getReporter());
            stagesDone = beingPrepared ? preparation.get().getProgress() : null;
        }
        return new WorkPage(
                hit,
                editionSlug,
                rank,
                stagesDone,
                beingPrepared,
                hit.state() == CatalogState.WANTABLE && liveBookService.openable(work),
                work.getPublicationYear() == null,
                meanwhile(work));
    }

    /** The work's place among open wants in a language, as the queue page numbers it; null when nobody wants it. */
    private Integer rank(UUID catalogWorkId, Language language) {
        List<WantGroup> open = WantService.ranked(wantRepository.groups(List.of(WantStatus.OPEN)));
        for (int index = 0; index < open.size(); index++) {
            WantGroup group = open.get(index);
            if (group.getCatalogWorkId().equals(catalogWorkId) && group.getLanguage() == language) {
                return index + 1;
            }
        }
        return null;
    }

    /** The edition to open: in the language asked about where there is one, the original otherwise. */
    private String shelved(CatalogWork work, Language language) {
        return bookRepository.findByWorkSlug(work.getWorkSlug()).stream()
                .min(Comparator.comparing((Book book) -> book.getLanguage() != language)
                        .thenComparing(book -> !"original".equals(book.getEditionType())))
                .map(Book::getEditionSlug)
                .orElse(null);
    }

    /** Up to three other works by the same author that this reader may open, one edition each, the original first. */
    private List<ShelfBook> meanwhile(CatalogWork work) {
        String author = work.getAuthorDisplay();
        if (author == null || author.isBlank()) {
            return List.of();
        }
        String lastName = author.trim().substring(author.trim().lastIndexOf(' ') + 1);
        Map<String, Book> byWork = new LinkedHashMap<>();
        List<Book> books = new ArrayList<>(bookRepository.findByAuthorContainingIgnoreCaseOrderByTitleAsc(lastName));
        books.sort(Comparator.comparing((Book book) -> book.getOriginalBook() != null));
        for (Book book : books) {
            if (book.getWorkSlug() == null
                    || book.getWorkSlug().equals(work.getWorkSlug())
                    || !readingRights.mayRead(book.getWorkSlug())) {
                continue;
            }
            byWork.putIfAbsent(book.getWorkSlug(), book);
        }
        return byWork.values().stream()
                .limit(MEANWHILE)
                .map(book -> new ShelfBook(
                        book.getEditionSlug(),
                        book.getWorkSlug(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getCefrLevel(),
                        book.isLevelProvisional(),
                        book.getCoverUrl()))
                .toList();
    }
}
