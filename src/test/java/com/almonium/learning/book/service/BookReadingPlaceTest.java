package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookOutline;
import com.almonium.learning.book.model.entity.LearnerBookProgress;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.LearnerBookProgressRepository;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.user.core.exception.BadUserRequestActionException;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.model.entity.User;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** The chapter rides with the percentage and is checked against the book's count; a bare percentage leaves it alone. */
@ExtendWith(MockitoExtension.class)
class BookReadingPlaceTest {
    @Mock
    BookRepository bookRepository;

    @Mock
    LearnerBookProgressRepository progressRepository;

    @Mock
    LearnerFinder learnerFinder;

    @Mock
    ReadingRights readingRights;

    @InjectMocks
    BookService service;

    User user;
    Book book;

    @BeforeEach
    void aBookAndAReader() {
        user = new User();
        user.setId(UUID.randomUUID());
        book = new Book();
        book.setId(UUID.randomUUID());
        book.setLanguage(Language.EN);
        book.setChapterCount(24);
        when(bookRepository.findById(book.getId())).thenReturn(Optional.of(book));
        lenient().when(readingRights.requireReadable(any())).thenAnswer(call -> call.getArgument(0));
    }

    @Test
    void aPeekAndAResetLeaveTheShelfAloneAndRereadingKeepsTheFirstFinish() {
        var progress = new LearnerBookProgress(new Learner(), book, 0);
        when(progressRepository.findByUserIdAndBookId(user.getId(), book.getId()))
                .thenReturn(Optional.of(progress));
        var id = book.getId();
        var first = java.time.Instant.EPOCH;
        assertThat(progress.open(first)).isEqualTo(180);
        service.saveBookProgress(user, id, 15);
        assertThat(progress.isOnShelf()).isFalse();
        assertThat(progress.open(first.plusSeconds(120))).isEqualTo(15);
        service.changeShelf(user, id, BookService.ShelfAction.QUALIFY);
        assertThat(progress.isOnShelf()).isTrue();
        service.changeShelf(user, id, BookService.ShelfAction.REMOVE);
        assertThat(progress.getProgressPercentage()).isEqualTo(15);
        assertThat(progress.open(first.plusSeconds(300))).isEqualTo(180);
        assertThat(progress.isOnShelf()).isFalse();
        service.changeShelf(user, id, BookService.ShelfAction.ADD);
        service.changeShelf(user, id, BookService.ShelfAction.FORGET);
        assertThat(progress.getOpenedAt()).isNull();
        assertThat(progress.isOnShelf()).isTrue();
        service.saveBookProgress(user, id, 100);
        var date = progress.getFinishedAt();
        assertThat(date).isNotNull();
        assertThat(progress.isOnShelf()).isFalse();
        service.changeShelf(user, id, BookService.ShelfAction.REREAD);
        assertThat(progress.isOnShelf()).isTrue();
        assertThat(progress.getProgressPercentage()).isZero();
        service.saveBookProgress(user, id, 23);
        assertThat(service.certificateDate(user, id)).isEqualTo(date);
        assertThat(progress.getProgressPercentage()).isEqualTo(23);
        service.deleteBookProgress(user, id);
        assertThat(progress.isOnShelf()).isTrue();
        service.changeShelf(user, id, BookService.ShelfAction.FINISH);
        assertThat(progress.getFinishedAt()).isEqualTo(date);
    }

    @Test
    void thePlaceIsSavedBesideThePercentage() {
        LearnerBookProgress progress = new LearnerBookProgress(new Learner(), book, 5);
        when(progressRepository.findByUserIdAndBookId(user.getId(), book.getId()))
                .thenReturn(Optional.of(progress));

        service.saveBookProgress(user, book.getId(), 12, 3);

        assertThat(progress.getProgressPercentage()).isEqualTo(12);
        assertThat(progress.getCurrentChapter()).isEqualTo(3);
        assertThat(progress.getLastReadAt()).isNotNull();
        verify(progressRepository).save(progress);
    }

    @Test
    void aBarePercentageKeepsTheLastKnownPlace() {
        LearnerBookProgress progress = new LearnerBookProgress(new Learner(), book, 12);
        progress.setCurrentChapter(3);
        when(progressRepository.findByUserIdAndBookId(user.getId(), book.getId()))
                .thenReturn(Optional.of(progress));

        service.saveBookProgress(user, book.getId(), 14);

        assertThat(progress.getProgressPercentage()).isEqualTo(14);
        assertThat(progress.getCurrentChapter()).isEqualTo(3);
    }

    @Test
    void anImpossiblePlaceIsRefusedBeforeAnythingIsWritten() {
        LearnerBookProgress progress = new LearnerBookProgress(new Learner(), book, 12);
        when(progressRepository.findByUserIdAndBookId(user.getId(), book.getId()))
                .thenReturn(Optional.of(progress));

        assertThatThrownBy(() -> service.saveBookProgress(user, book.getId(), 14, 30))
                .isInstanceOf(BadUserRequestActionException.class);
        assertThatThrownBy(() -> service.saveBookProgress(user, book.getId(), 14, -1))
                .isInstanceOf(BadUserRequestActionException.class);
        verify(progressRepository, never()).save(any());
    }

    /** Two chapters in four pieces: the third piece is there, though the book has no third chapter. */
    @Test
    void aPlaceIsAPieceAndNotAChapterOfTheAuthors() {
        book.setChapterCount(2);
        book.setOutline(new BookOutline(List.of(List.of(0), List.of(1, 2, 3))));
        LearnerBookProgress progress = new LearnerBookProgress(new Learner(), book, 12);
        when(progressRepository.findByUserIdAndBookId(user.getId(), book.getId()))
                .thenReturn(Optional.of(progress));

        service.saveBookProgress(user, book.getId(), 14, 3);
        assertThat(progress.getCurrentChapter()).isEqualTo(3);
        service.saveBookProgress(user, book.getId(), 14, 0);
        assertThat(progress.getCurrentChapter()).isZero();
        assertThatThrownBy(() -> service.saveBookProgress(user, book.getId(), 14, 4))
                .isInstanceOf(BadUserRequestActionException.class);
    }

    @Test
    void aBookPublishedBeforeTheCountAcceptsAnyChapter() {
        book.setChapterCount(null);
        LearnerBookProgress progress = new LearnerBookProgress(new Learner(), book, 12);
        when(progressRepository.findByUserIdAndBookId(user.getId(), book.getId()))
                .thenReturn(Optional.of(progress));

        service.saveBookProgress(user, book.getId(), 14, 30);

        assertThat(progress.getCurrentChapter()).isEqualTo(30);
    }

    @Test
    void aFirstOpeningStartsTheRowWithItsPlace() {
        Learner learner = new Learner();
        when(progressRepository.findByUserIdAndBookId(user.getId(), book.getId()))
                .thenReturn(Optional.empty());
        when(learnerFinder.findLearner(user, Language.EN)).thenReturn(learner);

        service.saveBookProgress(user, book.getId(), 1, 1);

        ArgumentCaptor<LearnerBookProgress> saved = ArgumentCaptor.forClass(LearnerBookProgress.class);
        verify(progressRepository).save(saved.capture());
        assertThat(saved.getValue().getLearner()).isSameAs(learner);
        assertThat(saved.getValue().getProgressPercentage()).isEqualTo(1);
        assertThat(saved.getValue().getCurrentChapter()).isEqualTo(1);
    }
}
