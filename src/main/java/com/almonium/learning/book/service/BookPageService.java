package com.almonium.learning.book.service;

import com.almonium.learning.book.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/** Checks the published routes. Content requests apply the reader's rights separately. */
@Service
@RequiredArgsConstructor
public class BookPageService {
    private final BookRepository books;
    private final PublishedBookContentService content;

    public boolean exists(String editionSlug, Integer sequence) {
        return books.existsByEditionSlug(editionSlug)
                && (sequence == null || content.chapterSequencesFor(editionSlug).contains(sequence));
    }
}
