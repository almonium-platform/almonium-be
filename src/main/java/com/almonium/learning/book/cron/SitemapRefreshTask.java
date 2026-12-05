package com.almonium.learning.book.cron;

import com.almonium.learning.book.service.BookSitemapService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Warms each application's sitemap shortly after startup and rebuilds it at least hourly. Every five-minute
 * tick also checks for publication changes or chapters that Studio has yet to expose.
 */
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.books.sitemap-scheduled", havingValue = "true", matchIfMissing = true)
public class SitemapRefreshTask {
    /** Ticks of five minutes between rebuilds of a sitemap that already lists its chapters. */
    static final int TICKS_PER_REBUILD = 12;

    private final BookSitemapService sitemapService;
    private int ticksSinceRebuild = TICKS_PER_REBUILD;

    @Scheduled(initialDelayString = "PT30S", fixedDelayString = "PT5M")
    public void tick() {
        ticksSinceRebuild++;
        if (ticksSinceRebuild < TICKS_PER_REBUILD && !sitemapService.needsRefresh()) return;
        sitemapService.refresh();
        ticksSinceRebuild = 0;
    }
}
