package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.almonium.learning.book.dto.response.BookText;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.user.core.exception.BadUserRequestActionException;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BookEditionSelectionTest {
    @ParameterizedTest
    @ValueSource(strings = {"a1", "a2", "b1", "b2", "c1", "c2"})
    void selectsExactEditionAndRejectsAnotherWorkOrSelf(String level) {
        BookRepository repository = mock(BookRepository.class);
        BookTextCopies copies = mock(BookTextCopies.class);
        BookText page = BookText.of(new byte[] {1});
        ReadingRights everywhere = mock(ReadingRights.class);
        when(everywhere.requireReadable(any())).thenAnswer(call -> call.getArgument(0));
        BookService service = new BookService(
                null, null, copies, repository, null, null, null, null, null, everywhere, null, null, null);
        Book primary = book(level, "frankenstein");
        Book original = book("original", "frankenstein");
        when(repository.findByEditionSlug(level)).thenReturn(Optional.of(primary));
        when(repository.findByEditionSlug("original")).thenReturn(Optional.of(original));
        when(copies.parallelTextFor(level, "original")).thenReturn(page);
        assertThat(service.getPublicParallelEdition(level, "original")).isSameAs(page);
        assertThatThrownBy(() -> service.getPublicParallelEdition(level, level))
                .isInstanceOf(BadUserRequestActionException.class);
        original.setWorkSlug("different");
        assertThatThrownBy(() -> service.getPublicParallelEdition(level, "original"))
                .isInstanceOf(BadUserRequestActionException.class);
        verify(copies, times(1)).parallelTextFor(level, "original");
    }

    private Book book(String slug, String work) {
        Book book = new Book();
        book.setId(UUID.randomUUID());
        book.setEditionSlug(slug);
        book.setWorkSlug(work);
        return book;
    }
}
