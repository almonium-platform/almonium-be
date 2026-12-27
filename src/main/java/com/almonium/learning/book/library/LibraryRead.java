package com.almonium.learning.book.library;

import com.almonium.learning.catalog.dto.response.RankedWork;
import java.util.List;
import java.util.UUID;

/** The only questions a developer's library key can ask. No reader or operator fields cross this boundary. */
public record LibraryRead(Operation operation, String query, int limit, int year, UUID work, String language) {
    public enum Operation {
        SHELF,
        TITLES,
        WORK,
        COMING_FREE,
        GUIDES,
        GUIDE
    }

    /** PostgreSQL JSON arrays with explicit column lists, read by the matching local tables. */
    public record Shelf(
            String editions,
            String pitches,
            String subjects,
            String blocks,
            String authors,
            String shapes,
            String works) {}

    public record Matches(List<RankedWork> hits, String works, String sources) {}
}
