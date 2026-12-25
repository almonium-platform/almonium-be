package com.almonium.learning.book.dto.response;

import java.util.List;
import java.util.UUID;

/**
 * Current reader-safe processor projection; CEFR is an estimate, not an editorial override.
 *
 * @param part set when this is only a part of a chapter the Studio cut by size, null for a whole chapter
 */
public record BookChapter(
        UUID id,
        int sequence,
        String title,
        String analysisStatus,
        String cefrEstimate,
        List<String> descriptions,
        Part part) {

    /**
     * Part {@code number} of {@code count}; {@code first} is the sequence of the part the chapter begins with, which
     * carries its title when it has one.
     */
    public record Part(int first, int number, int count) {}
}
