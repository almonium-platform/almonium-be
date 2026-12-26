package com.almonium.learning.book.cron;

import com.almonium.learning.book.service.EditionPurchaseService;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Every paid edition that is not published yet gets its next step: the job is started, started again after a
 * failure, or the money is given back. Nothing here waits for a person.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class EditionPurchaseTask {
    private final EditionPurchaseService editionPurchaseService;

    @Scheduled(initialDelayString = "PT1M", fixedDelayString = "PT2M")
    public void followUp() {
        for (UUID purchaseId : editionPurchaseService.awaitingEdition()) {
            try {
                editionPurchaseService.followUp(purchaseId);
            } catch (RuntimeException exception) {
                log.warn("Edition purchase {} could not be followed up; it is tried again", purchaseId, exception);
            }
        }
    }
}
