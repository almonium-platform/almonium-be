package com.almonium.learning.book.dto.response;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.VocabularyProfile;
import com.almonium.learning.book.model.enums.BookImportMetadataStatus;
import com.almonium.learning.book.model.enums.BookImportStatus;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record BookImportDto(
        UUID id,
        String title,
        String author,
        String description,
        Language language,
        Integer publicationYear,
        BookImportStatus status,
        BookImportMetadataStatus metadataStatus,
        Map<String, String> metadataProvenance,
        int progress,
        int wordCount,
        String error,
        Instant createdAt,
        Instant updatedAt,
        LibrarySuggestionDto librarySuggestion,
        /** The upload carries a cover image of its own, served at {@code /book-imports/{id}/cover}. */
        boolean hasCover,
        /** How far the owner has read, 0 to 100; {@code progress} is how far the import itself has come. */
        int readingPercentage,
        /** How large a vocabulary the text asks for; null until the processor has counted it. */
        VocabularyProfile vocabulary) {}
