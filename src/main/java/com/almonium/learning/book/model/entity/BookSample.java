package com.almonium.learning.book.model.entity;

import jakarta.validation.constraints.Min;

/**
 * A level the Studio published as its first chapter alone, and writes whole when readers ask for the rest: it holds
 * {@code chapters} of the {@code of} chapters the story has, and the original goes on at the piece {@code next}
 * (null when nothing follows). Null on a book that is all there.
 */
public record BookSample(@Min(1) int chapters, @Min(1) int of, Integer next) {}
