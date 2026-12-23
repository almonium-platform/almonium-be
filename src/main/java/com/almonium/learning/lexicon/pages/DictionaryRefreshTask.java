package com.almonium.learning.lexicon.pages;

import java.util.concurrent.atomic.AtomicBoolean;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/** Leave the shared Spring scheduler free while the dictionary sends a large language. */
@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.books.sitemap-scheduled", havingValue = "true", matchIfMissing = true)
public class DictionaryRefreshTask {
    private final DictionaryIndex index;
    private final AtomicBoolean running = new AtomicBoolean();

    @Scheduled(initialDelayString = "PT5S", fixedDelayString = "PT5M")
    public void tick() {
        if (!running.compareAndSet(false, true)) return;
        Thread.startVirtualThread(() -> {
            try {
                index.refresh();
            } catch (RuntimeException unavailable) {
                log.warn("Could not update the dictionary sitemap, retaining the last complete index", unavailable);
            } finally {
                running.set(false);
            }
        });
    }
}
