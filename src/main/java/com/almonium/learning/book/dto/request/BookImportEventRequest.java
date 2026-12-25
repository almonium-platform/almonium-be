package com.almonium.learning.book.dto.request;

import com.almonium.learning.book.model.entity.BookOutline;
import com.almonium.learning.book.model.entity.VocabularyProfile;
import java.util.Map;
import java.util.UUID;

public record BookImportEventRequest(
        UUID importId,
        UUID ownerId,
        String status,
        String title,
        int progress,
        int wordCount,
        /** Null until the words are counted, which the processor does after the book is ready to read. */
        VocabularyProfile vocabulary,
        /** Null until the file is read into chapters. */
        BookOutline outline,
        String error,
        Metadata metadata) {

    /**
     * Bibliographic details as the processor currently holds them. {@code language} is the processor's
     * lower-case ISO code; {@code detected} is false until the metadata stage has run.
     */
    public record Metadata(
            String title,
            String author,
            String description,
            String language,
            Integer publicationYear,
            Map<String, String> provenance,
            boolean detected,
            /** Whether the upload carries a cover image of its own; absent from a processor that does not say. */
            Boolean hasCover) {}
}
