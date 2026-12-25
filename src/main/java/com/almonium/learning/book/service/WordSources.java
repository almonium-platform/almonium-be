package com.almonium.learning.book.service;

import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookOutline;
import com.almonium.learning.book.model.entity.ChapterPlace;
import com.almonium.learning.book.model.entity.UserBookImport;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.UserBookImportRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Says which of the author's chapters a word was met in, for a library book and for the reader's own upload. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WordSources {
    private final BookRepository bookRepository;
    private final UserBookImportRepository userBookImportRepository;

    /**
     * @param piece the processor's number of the piece the word stood in
     * @return null when the word was met outside a book, or in one that says nothing of its chapters
     */
    public ChapterPlace place(UUID userId, UUID bookId, UUID importId, Integer piece) {
        if (piece == null) {
            return null;
        }
        BookOutline outline = null;
        if (bookId != null) {
            outline = bookRepository.findById(bookId).map(Book::getOutline).orElse(null);
        } else if (importId != null) {
            outline = userBookImportRepository
                    .findByIdAndUserId(importId, userId)
                    .map(UserBookImport::getOutline)
                    .orElse(null);
        }
        return BookOutline.place(outline, piece);
    }
}
