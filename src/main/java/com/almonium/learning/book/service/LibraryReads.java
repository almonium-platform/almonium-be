package com.almonium.learning.book.service;

import com.almonium.learning.book.library.LibraryRead;
import com.almonium.learning.book.library.LibraryRead.Matches;
import com.almonium.learning.book.library.LibraryRead.Shelf;
import com.almonium.learning.book.repository.PublishedLibraryRows;
import com.almonium.learning.catalog.dto.response.RankedWork;
import com.almonium.learning.catalog.repository.CatalogStore;
import com.almonium.learning.rights.engine.CountryTerms;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

/** Pure reads, without the demand tracking or member-specific decoration of a public catalogue visit. */
@Service
@Profile("prod")
@RequiredArgsConstructor
public class LibraryReads {
    private final PublishedLibraryRows rows;
    private final CatalogStore catalog;
    private final LibraryDirectory directory;
    private final BookSummaries summaries;
    private final StudioClient studio;

    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public Shelf shelf() {
        return rows.shelf(directory.curatedIds());
    }

    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public Matches matches(LibraryRead request) {
        List<RankedWork> hits =
                switch (request.operation()) {
                    case TITLES -> catalog.search(request.query(), request.limit());
                    case COMING_FREE ->
                        catalog.freeFromCandidates(
                                request.year(),
                                CountryTerms.candidateWindow(request.query(), request.year()),
                                Math.max(200, request.limit() * 10));
                    case WORK -> List.of();
                    default -> throw new IllegalArgumentException("Expected a catalogue lookup");
                };
        List<UUID> ids = request.operation() == LibraryRead.Operation.WORK
                ? List.of(request.work())
                : hits.stream().map(RankedWork::id).toList();
        return new Matches(hits, rows.works(ids), rows.sources(ids));
    }

    public Object guides(LibraryRead request) {
        return request.operation() == LibraryRead.Operation.GUIDES
                ? summaries.publishedIndex()
                : studio.summary(request.query(), request.language()).orElse(null);
    }
}
