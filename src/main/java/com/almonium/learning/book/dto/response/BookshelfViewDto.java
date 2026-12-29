package com.almonium.learning.book.dto.response;

import java.util.List;

public record BookshelfViewDto(
        List<BookDto> continueReading,
        List<BookDto> available,
        List<BookDto> favorites,
        List<java.util.UUID> recent,
        List<Completion> finished) {
    public record Completion(java.util.UUID bookId, java.time.Instant finishedAt) {}
}
