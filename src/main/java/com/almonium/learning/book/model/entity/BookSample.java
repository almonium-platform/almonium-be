package com.almonium.learning.book.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Min;

/**
 * A level the Studio published as one chapter alone, and writes whole when readers ask for the rest: it holds
 * {@code chapters} of the {@code of} chapters the story has, and the original goes on at the piece {@code next}
 * (null when nothing follows). {@code oneStory} is true for a collection, whose one chapter is a story complete in
 * itself and not always the book's first; {@code chapters} then counts stories, since one may be divided into several
 * chapters. Absent for a book told in order. Null on a book that is all there.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record BookSample(@Min(1) int chapters, @Min(1) int of, Integer next, Boolean oneStory) {
    public BookSample(int chapters, int of, Integer next) {
        this(chapters, of, next, null);
    }

    /** Not a property of the answer: the clients read {@code oneStory}. */
    @JsonIgnore
    public boolean isOfACollection() {
        return Boolean.TRUE.equals(oneStory);
    }
}
