package com.almonium.learning.book.model.entity;

import java.util.List;

/**
 * The author's chapters, in order, each as the numbers of the pieces the processor serves it in. A chapter is one
 * piece unless it was too long to handle whole and the processor cut it by size. The numbers are the processor's own
 * ({@code chapter-N} in the text, what a link and a saved place name); most books count them from 0. Readers are told
 * the author's chapter instead, which only this says.
 */
public record BookOutline(List<List<Integer>> chapters) {

    /** Where a piece stands, or null for a book that came without an outline or a piece the outline does not hold. */
    public static ChapterPlace place(BookOutline outline, Integer piece) {
        if (outline == null || piece == null) {
            return null;
        }
        for (int index = 0; index < outline.chapters.size(); index++) {
            List<Integer> pieces = outline.chapters.get(index);
            int at = pieces.indexOf(piece);
            if (at >= 0) {
                return pieces.size() == 1
                        ? new ChapterPlace(index + 1, null, null)
                        : new ChapterPlace(index + 1, at + 1, pieces.size());
            }
        }
        return null;
    }

    /** How many pieces the book is served in. */
    public int pieceCount() {
        return chapters.stream().mapToInt(List::size).sum();
    }
}
