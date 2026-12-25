package com.almonium.learning.book.model.entity;

/**
 * A place in a book as a reader is told it: the author's chapter, and the part of it when the processor cut the
 * chapter by size. All three count from 1.
 *
 * @param part null for a chapter that is whole, as is {@code parts}
 */
public record ChapterPlace(int chapter, Integer part, Integer parts) {}
