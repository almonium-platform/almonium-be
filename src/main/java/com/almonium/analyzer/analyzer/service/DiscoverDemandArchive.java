package com.almonium.analyzer.analyzer.service;

import com.almonium.analyzer.analyzer.repository.DiscoverLookupLog;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DiscoverDemandArchive {
    private final DiscoverLookupLog log;
    private final Clock clock;

    /** Both statements must see exactly the same events, including during a rolling deploy. */
    @Scheduled(cron = "0 35 0 * * ?", zone = "UTC")
    @Transactional(isolation = Isolation.REPEATABLE_READ)
    public void archive() {
        var cutoff = LocalDate.now(clock.withZone(ZoneOffset.UTC)).minusDays(90);
        log.archiveBefore(cutoff);
    }
}
