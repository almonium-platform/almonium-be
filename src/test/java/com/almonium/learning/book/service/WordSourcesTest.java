package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookOutline;
import com.almonium.learning.book.model.entity.ChapterPlace;
import com.almonium.learning.book.model.entity.UserBookImport;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.UserBookImportRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class WordSourcesTest {
    private static final BookOutline OUTLINE = new BookOutline(List.of(List.of(0), List.of(1, 2, 3)));

    @Mock
    BookRepository bookRepository;

    @Mock
    UserBookImportRepository userBookImportRepository;

    @InjectMocks
    WordSources wordSources;

    private final UUID user = UUID.randomUUID();
    private final UUID id = UUID.randomUUID();

    @Test
    void aLibraryBookSaysWhereTheWordStood() {
        Book book = new Book();
        book.setOutline(OUTLINE);
        when(bookRepository.findById(id)).thenReturn(Optional.of(book));

        assertThat(wordSources.place(user, id, null, 2)).isEqualTo(new ChapterPlace(2, 2, 3));
        assertThat(wordSources.place(user, id, null, 9)).isNull();
    }

    @Test
    void anUploadSaysItToItsOwnerAlone() {
        UserBookImport upload = new UserBookImport();
        upload.setOutline(OUTLINE);
        when(userBookImportRepository.findByIdAndUserId(id, user)).thenReturn(Optional.of(upload));

        assertThat(wordSources.place(user, null, id, 0)).isEqualTo(new ChapterPlace(1, null, null));
        assertThat(wordSources.place(UUID.randomUUID(), null, id, 0)).isNull();
    }

    @Test
    void aWordMetOutsideABookHasNoPlace() {
        assertThat(wordSources.place(user, null, null, null)).isNull();
        assertThat(wordSources.place(user, null, null, 3)).isNull();
    }
}
