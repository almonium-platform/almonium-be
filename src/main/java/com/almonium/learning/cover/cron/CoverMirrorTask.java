package com.almonium.learning.cover.cron;

import com.almonium.learning.cover.client.ProductionCovers;
import com.almonium.learning.cover.dto.CoverArt;
import com.almonium.learning.cover.dto.CoverCopy;
import com.almonium.learning.cover.repository.WorkCoverRepository;
import com.almonium.learning.cover.service.CoverStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/** Studio pushes immediately. Staging checks for missed or out-of-order pushes on each pass. */
@Component
@Profile("staging")
@RequiredArgsConstructor
@Slf4j
public class CoverMirrorTask {
    private final ProductionCovers production;
    private final WorkCoverRepository covers;
    private final CoverStore store;
    private final AtomicBoolean running = new AtomicBoolean();

    @Scheduled(initialDelayString = "PT1M", fixedDelayString = "PT5M")
    public void tick() {
        if (!running.compareAndSet(false, true)) return;
        Thread.startVirtualThread(() -> {
            try {
                reconcile();
            } catch (RuntimeException unavailable) {
                log.warn("Could not compare staging covers with production. Will retry next pass", unavailable);
            } finally {
                running.set(false);
            }
        });
    }

    void reconcile() {
        var local = new HashMap<String, CoverArt>();
        covers.approved().forEach(art -> local.put(art.workSlug(), art));
        var rejected = covers.rejected();
        var index = production.index();
        int restored = 0;
        for (CoverArt art : index) {
            CoverArt observed = local.get(art.workSlug());
            if (art.equals(observed) || rejected.contains(art.workSlug())) continue;
            try {
                CoverCopy copy = production.copy(art.workSlug());
                if (!art.equals(copy.art()) || !art.imageVersion().equals(version(copy.image()))) {
                    log.warn("Production cover changed for {}. Will retry next pass", art.workSlug());
                    continue;
                }
                if (store.restore(copy, observed)) restored++;
            } catch (RuntimeException unavailable) {
                log.warn("Could not copy cover for {}. Will retry next pass", art.workSlug(), unavailable);
            }
        }
        log.info("Checked {} production covers, restored {} on staging", index.size(), restored);
    }

    private static String version(byte[] image) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(image);
            return HexFormat.of().formatHex(digest, 0, 12);
        } catch (NoSuchAlgorithmException impossible) {
            throw new IllegalStateException(impossible);
        }
    }
}
