package com.almonium.learning.book.model.entity;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class BookOutlineTest {
    private final BookOutline outline = new BookOutline(List.of(List.of(0), List.of(1, 2, 3), List.of(4)));

    @Test
    void aPieceIsToldAsTheAuthorsChapterAndItsPart() {
        assertThat(BookOutline.place(outline, 0)).isEqualTo(new ChapterPlace(1, null, null));
        assertThat(BookOutline.place(outline, 2)).isEqualTo(new ChapterPlace(2, 2, 3));
        assertThat(BookOutline.place(outline, 4)).isEqualTo(new ChapterPlace(3, null, null));
        assertThat(outline.pieceCount()).isEqualTo(5);
    }

    @Test
    void nothingIsSaidOfAPlaceTheOutlineDoesNotHold() {
        assertThat(BookOutline.place(outline, 5)).isNull();
        assertThat(BookOutline.place(outline, null)).isNull();
        assertThat(BookOutline.place(null, 1)).isNull();
    }
}
