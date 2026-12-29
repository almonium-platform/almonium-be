package com.almonium.learning.book.service;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.infra.notification.service.NotificationService;
import com.almonium.learning.book.dto.response.RestRequestRow;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookSample;
import com.almonium.learning.book.model.entity.RestRequest;
import com.almonium.learning.book.repository.LearnerBookProgressRepository;
import com.almonium.learning.book.repository.RestRequestRepository;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.user.core.exception.ResourceConflictException;
import com.almonium.user.core.model.entity.User;
import com.github.f4b6a3.uuid.UuidCreator;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Some levels go to the shelf as their first chapter ({@link BookSample}); the rest is written when readers ask for
 * it. Asking is free and unmetered. The Studio reads the list and decides what to write; when the whole book arrives
 * at the same address everyone who asked hears once, in the app and by email.
 */
@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
@Transactional
public class RestRequestService {
    RestRequestRepository requests;
    LearnerBookProgressRepository progress;
    BookService bookService;
    ReadingRights readingRights;
    NotificationService notifications;
    BookEmailService emails;

    public void ask(User user, UUID bookId) {
        Book book = readingRights.requireReadable(bookService.getBookById(bookId));
        if (book.getSample() == null) {
            throw new ResourceConflictException("The whole book is here already.");
        }
        requests.ask(UuidCreator.getTimeOrderedEpoch(), user.getId(), bookId, Instant.now());
    }

    public void takeBack(User user, UUID bookId) {
        requests.deleteByUserIdAndBookIdAndSettledAtIsNull(user.getId(), bookId);
    }

    @Transactional(readOnly = true)
    public boolean asked(User user, UUID bookId) {
        return requests.existsByUserIdAndBookIdAndSettledAtIsNull(user.getId(), bookId);
    }

    @Transactional(readOnly = true)
    public List<RestRequestRow> waiting() {
        return requests.waiting().stream()
                .map(row -> new RestRequestRow(row.getEditionSlug(), row.getReaders(), row.getFirstAskedAt()))
                .toList();
    }

    /**
     * The whole book has taken the place of its first chapter. A reader who was through the chapter is that far into
     * the book, not at its end; and whoever asked is told, with a link to where the chapter left them. Of a collection
     * they read one story, which need not be the first: the whole book opens at its beginning.
     */
    public void settlePublished(Book book, BookSample was, int wordsBefore) {
        if (was == null || book.getSample() != null) {
            return;
        }
        boolean oneStory = was.isOfACollection();
        if (oneStory) {
            progress.startOver(book.getId());
        } else if (wordsBefore > 0 && book.getWordCount() > wordsBefore) {
            progress.rescale(book.getId(), wordsBefore, book.getWordCount());
        }
        String path = "/books/" + book.getEditionSlug() + (oneStory || was.next() == null ? "" : "/" + was.next());
        List<RestRequest> settled = requests.findByBookIdAndSettledAtIsNull(book.getId());
        Instant now = Instant.now();
        for (RestRequest request : settled) {
            request.setSettledAt(now);
            String month = BookEmailService.monthOf(request.getCreatedAt());
            notifications.notifyOfRestPublished(
                    request.getUser(), request.getId(), book.getTitle(), month, book.getCoverUrl(), path, oneStory);
            emails.restPublished(request.getUser(), book.getTitle(), month, path, oneStory);
        }
        requests.saveAll(settled);
    }
}
