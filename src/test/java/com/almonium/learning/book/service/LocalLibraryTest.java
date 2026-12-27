package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.almonium.learning.book.library.LibraryRead;
import com.almonium.learning.book.library.LibraryRead.Operation;
import com.almonium.learning.book.library.LibraryRead.Shelf;
import com.almonium.learning.book.library.LibraryReader;
import com.almonium.learning.book.repository.LocalLibraryStore;
import com.almonium.learning.rights.service.WorkRightsService;
import java.time.Clock;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.server.ResponseStatusException;

class LocalLibraryTest {
    private final Clock clock = mock(Clock.class);
    private final LibraryReader reader = mock(LibraryReader.class);
    private final LocalLibraryStore store = mock(LocalLibraryStore.class);
    private final WorkRightsService rights = mock(WorkRightsService.class);
    private final LocalLibrary library =
            new LocalLibrary(reader, store, rights, clock, mock(PlatformTransactionManager.class));
    private final Shelf shelf = new Shelf("[]", "[]", "[]", "[]", "[]", "[]", "[]");

    @Test
    void checksOnlyWhenDueAndDoesNotRewriteAnUnchangedShelf() {
        when(clock.instant()).thenReturn(Instant.EPOCH);
        var first = new LibraryRead(Operation.SHELF, null, 0, 0, null, null);
        var next = new LibraryRead(Operation.SHELF, "v1", 0, 0, null, null);
        when(reader.read(first, Shelf.class))
                .thenReturn(
                        ResponseEntity.ok().header("X-Library-Version", "v1").body(shelf));
        when(reader.read(next, Shelf.class))
                .thenReturn(ResponseEntity.noContent().build());
        library.refresh();
        library.refresh();
        when(clock.instant()).thenReturn(Instant.EPOCH.plusSeconds(30));
        library.refresh();
        verify(reader).read(first, Shelf.class);
        verify(reader).read(next, Shelf.class);
        verify(store).replace(shelf);
        verify(rights).reload();
    }

    @Test
    void failsClosedWithoutCachingAnOutageAndRetriesOnTheNextRequest() {
        when(clock.instant()).thenReturn(Instant.EPOCH);
        when(reader.read(any(), eq(Shelf.class)))
                .thenThrow(new ResourceAccessException("offline"))
                .thenReturn(
                        ResponseEntity.ok().header("X-Library-Version", "v1").body(shelf));
        assertThatThrownBy(library::refresh)
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("503");
        verifyNoInteractions(store, rights);
        library.refresh();
        verify(reader, times(2)).read(any(), eq(Shelf.class));
        verify(store).replace(shelf);
    }
}
