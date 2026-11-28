package com.almonium.learning.wanted.dto.response;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.learning.catalog.dto.response.CatalogHit;
import java.util.List;

/**
 * What the page of a work that is not on the shelf shows (W15–W17, W19): the catalogue's answer for the reader, the
 * work's place in the queue, and what the shelf has that is close.
 *
 * @param work the same answer a search gives for the work
 * @param editionSlug the shelf book to open instead, when the work is on the shelf and readable here
 * @param rank the work's place among wanted works in the language asked about; null when nobody wants it yet, or
 *     no language was sent
 * @param stagesDone how many of the four stages are done when the work is being prepared; null otherwise
 * @param beingPrepared the work is being prepared the slow way, and will arrive like any wanted book
 * @param openable a free text of the original can be fetched while the reader waits (W19)
 * @param yearUnknown the catalogue has no year of publication, so nothing can be said yet about its rights
 * @param meanwhile up to three shelf books by the same author
 */
public record WorkPage(
        CatalogHit work,
        String editionSlug,
        Integer rank,
        Integer stagesDone,
        boolean beingPrepared,
        boolean openable,
        boolean yearUnknown,
        List<ShelfBook> meanwhile) {

    /** A shelf book as a small tile shows it. The level is not shown while it is provisional. */
    public record ShelfBook(
            String editionSlug,
            String workSlug,
            String title,
            String author,
            CEFR cefrLevel,
            boolean levelProvisional,
            String coverUrl) {}
}
