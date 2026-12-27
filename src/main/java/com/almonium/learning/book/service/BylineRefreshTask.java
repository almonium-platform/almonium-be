package com.almonium.learning.book.service;

import com.almonium.learning.catalog.service.CatalogImportedEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

/** Coalesce simultaneous publications and keep SPARQL off the shared scheduler. */
@Slf4j
@Component
@Profile("!test & !staging & !local")
@RequiredArgsConstructor
class BylineRefreshTask {
    private final BookBylines bylines;
    private final AtomicBoolean due = new AtomicBoolean(true);
    private final AtomicBoolean running = new AtomicBoolean();

    @TransactionalEventListener
    void published(BookPublicationChanged event) {
        if (!event.withdrawn()) due.set(true);
    }

    @EventListener
    void imported(CatalogImportedEvent event) {
        due.set(true);
    }

    @Scheduled(initialDelayString = "PT5S", fixedDelayString = "PT10S")
    void tick() {
        if (!due.get() || !running.compareAndSet(false, true)) return;
        due.set(false);
        Thread.startVirtualThread(() -> {
            try {
                bylines.refresh();
            } catch (RuntimeException unavailable) {
                due.set(true);
                log.warn("Could not refresh edition bylines, will retry", unavailable);
            } finally {
                running.set(false);
            }
        });
    }
}
