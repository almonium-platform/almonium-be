package com.almonium.learning.book.service;

import com.almonium.learning.book.dto.response.BookText;
import com.almonium.learning.book.repository.BookTextCopyStore;
import com.almonium.learning.book.repository.BookTextCopyStore.Key;
import jakarta.annotation.PreDestroy;
import jakarta.persistence.EntityNotFoundException;
import java.time.Duration;
import java.time.Instant;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * A book's page from our own database, so that it opens at once and also when Studio is slow or away.
 *
 * <p>A stored page is always served as it stands. Studio is asked again behind the reader's back: when it says the
 * book changed, and when somebody opens a page last checked more than {@link #CHECK_AFTER} ago, because Studio also
 * adds word meanings and characters without announcing them. Whether a reader may open the book at all is decided
 * before this is asked, from our own records.
 *
 * <p>Studio may answer that the page we hold is the one to keep (26 December 2026): a published level whose
 * paragraphs were rewritten is held back until its meaning check has read them and found nothing serious. The stored
 * page is then the last one that was let out, and it stays.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BookTextCopies {
    static final Duration CHECK_AFTER = Duration.ofMinutes(5);
    static final Duration CHECK_ANYWAY_AFTER = Duration.ofDays(1);

    private final BookTextCopyStore store;
    private final PublishedBookContentService studio;

    /** One at a time: Studio has two web workers, and a dozen big books at once left it none (24 December 2026). */
    private final ExecutorService refreshes = Executors.newSingleThreadExecutor(
            Thread.ofPlatform().daemon().name("book-text-copies").factory());

    private final Set<Key> waiting = ConcurrentHashMap.newKeySet();

    public BookText textFor(String edition) {
        return serve(new Key(edition));
    }

    public BookText parallelTextFor(String edition, String companion) {
        return serve(new Key(edition, companion));
    }

    private BookText serve(Key key) {
        var copy = store.find(key);
        if (copy.isEmpty()) return fetch(key);
        if (copy.get().checkedAt().isBefore(Instant.now().minus(CHECK_AFTER))) refreshSoon(key);
        return copy.get().text();
    }

    @TransactionalEventListener
    void publicationChanged(BookPublicationChanged event) {
        // After commit there is no transaction left to join, so the work moves to a thread that opens its own.
        refreshes.execute(() -> quietly(event.editionSlug(), () -> {
            if (event.withdrawn()) store.deleteAllOf(event.editionSlug());
            else store.markDue(event.editionSlug()).forEach(this::refreshSoon);
        }));
    }

    /** Fetches one published book we have no page of, or have not checked for a day. */
    public void fillOne() {
        store.nextDue(Instant.now().minus(CHECK_ANYWAY_AFTER)).ifPresent(this::refreshSoon);
    }

    private void refreshSoon(Key key) {
        if (!waiting.add(key)) return;
        refreshes.execute(() -> {
            waiting.remove(key);
            quietly(key.toString(), () -> refresh(key));
        });
    }

    private void refresh(Key key) {
        try {
            if (!store.holds(key)) {
                fetch(key);
                return;
            }
            Instant askedAt = Instant.now();
            var newer = key.isPair()
                    ? studio.newerParallelTextFor(key.edition(), key.companion())
                    : studio.newerTextFor(key.edition());
            // Studio holds a level's rewritten paragraphs back until their check has read them: ours is the page
            if (newer.isPresent()) store.save(key, BookText.of(newer.get()), askedAt);
            else store.kept(key, askedAt);
        } catch (EntityNotFoundException noLongerAPair) {
            store.delete(key);
        }
    }

    private BookText fetch(Key key) {
        Instant askedAt = Instant.now();
        BookText text = BookText.of(
                key.isPair() ? studio.parallelTextFor(key.edition(), key.companion()) : studio.textFor(key.edition()));
        store.save(key, text, askedAt);
        return text;
    }

    private static void quietly(String what, Runnable work) {
        try {
            work.run();
        } catch (RuntimeException unavailable) {
            log.warn("Kept the stored page of {}: {}", what, unavailable.getMessage());
        }
    }

    @PreDestroy
    void stop() {
        refreshes.shutdownNow();
    }
}
