package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.timeout;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.almonium.learning.book.dto.response.BookText;
import com.almonium.learning.book.repository.BookTextCopyStore;
import com.almonium.learning.book.repository.BookTextCopyStore.Copy;
import com.almonium.learning.book.repository.BookTextCopyStore.Key;
import jakarta.persistence.EntityNotFoundException;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.ResourceAccessException;

class BookTextCopiesTest {
    static final Key ALONE = new Key("emma");
    static final Key PAIR = new Key("emma", "emma-de");
    static final BookText KEPT = BookText.of("kept".getBytes());
    static final int SOON = 2_000;

    BookTextCopyStore store = mock(BookTextCopyStore.class);
    PublishedBookContentService studio = mock(PublishedBookContentService.class);
    BookTextCopies copies = new BookTextCopies(store, studio);

    @AfterEach
    void stop() {
        copies.stop();
    }

    @Test
    void asksStudioOnceForABookNobodyOpenedYet() {
        when(store.find(ALONE)).thenReturn(Optional.empty());
        when(studio.textFor("emma")).thenReturn("new".getBytes());

        assertThat(copies.textFor("emma").html()).isEqualTo("new".getBytes());
        verify(store).save(eq(ALONE), any(), any());
    }

    @Test
    void servesARecentCopyWithoutStudio() {
        when(store.find(ALONE)).thenReturn(Optional.of(new Copy(KEPT, Instant.now())));

        assertThat(copies.textFor("emma")).isSameAs(KEPT);
        verifyNoInteractions(studio);
    }

    @Test
    void servesAnOldCopyAtOnceAndKeepsItWhenStudioIsAway() {
        when(store.find(ALONE)).thenReturn(Optional.of(new Copy(KEPT, Instant.EPOCH)));
        when(store.holds(ALONE)).thenReturn(true);
        when(studio.newerTextFor("emma")).thenThrow(new ResourceAccessException("Read timed out"));

        assertThat(copies.textFor("emma")).isSameAs(KEPT);
        verify(studio, timeout(SOON)).newerTextFor("emma");
        copies.stop();
        verify(store, never()).save(any(), any(), any());
        verify(store, never()).kept(any(), any());
        verify(store, never()).delete(any());
    }

    @Test
    void keepsThePageItHoldsWhileStudioHoldsTheNewWordingBack() {
        when(store.find(ALONE)).thenReturn(Optional.of(new Copy(KEPT, Instant.EPOCH)));
        when(store.holds(ALONE)).thenReturn(true);
        when(studio.newerTextFor("emma")).thenReturn(Optional.empty());

        assertThat(copies.textFor("emma")).isSameAs(KEPT);
        verify(store, timeout(SOON)).kept(eq(ALONE), any());
        copies.stop();
        verify(store, never()).save(any(), any(), any());
        verify(studio, never()).textFor(any());
    }

    @Test
    void takesTheNewerPageOnceStudioLetsItOut() {
        when(store.find(PAIR)).thenReturn(Optional.of(new Copy(KEPT, Instant.EPOCH)));
        when(store.holds(PAIR)).thenReturn(true);
        when(studio.newerParallelTextFor("emma", "emma-de")).thenReturn(Optional.of("newer".getBytes()));

        copies.parallelTextFor("emma", "emma-de");
        verify(store, timeout(SOON)).save(eq(PAIR), any(), any());
        verify(store, never()).kept(any(), any());
    }

    @Test
    void dropsAParallelPageThatStudioNoLongerPairs() {
        when(store.find(PAIR)).thenReturn(Optional.of(new Copy(KEPT, Instant.EPOCH)));
        when(store.holds(PAIR)).thenReturn(true);
        when(studio.newerParallelTextFor("emma", "emma-de")).thenThrow(new EntityNotFoundException("no pair"));

        copies.parallelTextFor("emma", "emma-de");
        verify(store, timeout(SOON)).delete(PAIR);
    }

    @Test
    void aCorrectionReplacesEveryPageTheEditionIsOn() {
        when(store.markDue("emma")).thenReturn(List.of(ALONE, PAIR));
        when(store.holds(any())).thenReturn(true);
        when(studio.newerTextFor("emma")).thenReturn(Optional.of("a".getBytes()));
        when(studio.newerParallelTextFor("emma", "emma-de")).thenReturn(Optional.of("b".getBytes()));

        copies.publicationChanged(new BookPublicationChanged("emma", false));
        verify(store, timeout(SOON)).save(eq(ALONE), any(), any());
        verify(store, timeout(SOON)).save(eq(PAIR), any(), any());
    }

    @Test
    void aWithdrawnBookLosesItsCopiesAndIsNotAskedForAgain() {
        copies.publicationChanged(new BookPublicationChanged("emma", true));
        verify(store, timeout(SOON)).deleteAllOf("emma");
        verifyNoInteractions(studio);
    }

    @Test
    void withNoCopyTheReaderStillHearsThatStudioIsAway() {
        when(store.find(ALONE)).thenReturn(Optional.empty());
        when(studio.textFor("emma")).thenThrow(new ResourceAccessException("Read timed out"));

        assertThatThrownBy(() -> copies.textFor("emma")).isInstanceOf(ResourceAccessException.class);
    }
}
