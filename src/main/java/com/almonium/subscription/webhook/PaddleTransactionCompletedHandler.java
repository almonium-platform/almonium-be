package com.almonium.subscription.webhook;

import com.almonium.learning.book.service.EditionPurchaseService;
import com.almonium.subscription.exception.PaddleIntegrationException;
import com.almonium.subscription.service.PaddleApiService;
import com.almonium.subscription.service.PaddlePriceCatalog;
import com.almonium.subscription.service.PlanSubscriptionService;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;

@Component
@RequiredArgsConstructor
public class PaddleTransactionCompletedHandler implements PaddleEventHandler {
    private final PlanSubscriptionService planSubscriptionService;
    private final EditionPurchaseService editionPurchaseService;
    private final PaddlePriceCatalog priceCatalog;

    @Override
    public String eventType() {
        return "transaction.completed";
    }

    @Override
    public void handle(PaddleEvent event) {
        JsonNode customData = event.data().path("custom_data");
        if (PaddleApiService.EDITION_KIND.equals(customData.path("kind").stringValue(null))) {
            editionPaid(event, customData);
            return;
        }
        if (!"subscription_recurring".equals(event.data().path("origin").stringValue(null))) {
            return;
        }
        JsonNode subscriptionId = event.data().get("subscription_id");
        if (subscriptionId == null
                || !subscriptionId.isString()
                || subscriptionId.stringValue().isBlank()) {
            throw new PaddleIntegrationException("Recurring Paddle transaction is missing /subscription_id");
        }
        planSubscriptionService.notifyRenewed(subscriptionId.stringValue());
    }

    /** The single payment for one edition. It belongs to no subscription, so nothing above applies to it. */
    private void editionPaid(PaddleEvent event, JsonNode customData) {
        String transactionId = event.data().path("id").stringValue(null);
        String purchaseId = customData.path("purchase_id").stringValue(null);
        if (transactionId == null || purchaseId == null) {
            throw new PaddleIntegrationException("Paddle edition payment is missing /id or /custom_data/purchase_id");
        }
        if (!priceCatalog
                .editionPriceId()
                .equals(event.data().at("/items/0/price/id").stringValue(null))) {
            throw new PaddleIntegrationException("Paddle edition payment is not for the edition price");
        }
        UUID id;
        try {
            id = UUID.fromString(purchaseId);
        } catch (IllegalArgumentException exception) {
            throw new PaddleIntegrationException(
                    "Paddle edition payment names a purchase that is not an ID", exception);
        }
        editionPurchaseService.paid(id, transactionId);
    }
}
