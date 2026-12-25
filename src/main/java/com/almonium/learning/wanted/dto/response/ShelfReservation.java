package com.almonium.learning.wanted.dto.response;

import java.util.List;
import java.util.UUID;

/**
 * A work reserved for the shelf, with what the studio needs to fetch it: the preparation's id (the ingest's external
 * id), the work as the catalogue names it, the original's best free text, and the texts that stand by for it.
 */
public record ShelfReservation(
        UUID preparationId,
        String title,
        String author,
        Integer publicationYear,
        String language,
        Text source,
        List<Text> fallbacks) {
    public record Text(String kind, String pageUrl, String downloadUrl) {}
}
