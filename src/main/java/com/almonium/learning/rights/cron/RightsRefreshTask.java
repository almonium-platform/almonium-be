package com.almonium.learning.rights.cron;

import com.almonium.learning.catalog.service.CatalogImportedEvent;
import com.almonium.learning.rights.service.WorkRightsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/** Only the publisher derives country blocks from facts and staff overrides. */
@Component
@Profile("!staging & !local")
@RequiredArgsConstructor
@Slf4j
public class RightsRefreshTask {
    private final WorkRightsService rights;

    @EventListener
    public void onCatalogImported(CatalogImportedEvent event) {
        log.info("Recomputed reading rights for {} shelf works after a catalogue import", rights.recomputeAll());
    }

    @Scheduled(cron = "0 20 0 * * ?", zone = "UTC")
    public void nightly() {
        rights.recomputeAll();
    }
}
