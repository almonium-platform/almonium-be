package com.almonium.subscription.service;

import com.almonium.subscription.exception.PaddleIntegrationException;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * What a plan costs in the visitor's country. Paddle holds the amounts (a base amount and country prices on the one
 * price), and Paddle charges them; this keeps a copy so a pricing page can state the amount the visitor will be
 * charged and not the base one. The copy is read again every few minutes. Until Paddle has answered once, and for a
 * price not in US dollars, there is no answer here and the caller states the plan's own amount.
 */
@Slf4j
@Component
public class CountryPrices {
    private static final String DOLLARS = "USD";

    private final PaddleApiService paddleApiService;
    private final PaddlePriceCatalog priceCatalog;
    private final boolean enabled;
    private final Map<String, PaddleApiService.PriceBook> books = new ConcurrentHashMap<>();

    public CountryPrices(
            PaddleApiService paddleApiService,
            PaddlePriceCatalog priceCatalog,
            @Value("${app.billing.country-prices.enabled:true}") boolean enabled) {
        this.paddleApiService = paddleApiService;
        this.priceCatalog = priceCatalog;
        this.enabled = enabled;
    }

    @Scheduled(initialDelayString = "PT5S", fixedDelayString = "${app.billing.country-prices.refresh:PT10M}")
    public void refresh() {
        if (!enabled) {
            return;
        }
        for (String priceId : priceCatalog.planPriceIds()) {
            try {
                books.put(priceId, paddleApiService.priceBook(priceId));
            } catch (PaddleIntegrationException exception) {
                log.warn("Paddle did not say what a plan costs; the amounts read last stay", exception);
            }
        }
    }

    /** In dollars. An unknown country pays the base amount, as it does at Paddle. */
    public Optional<Double> priceIn(String priceId, Optional<String> country) {
        PaddleApiService.PriceBook book = books.get(priceId);
        if (book == null) {
            return Optional.empty();
        }
        PaddleApiService.Money amount = country.map(code -> book.amountIn(code.toUpperCase(Locale.ROOT)))
                .orElse(book.base());
        if (!DOLLARS.equals(amount.currencyCode())) {
            return Optional.empty();
        }
        return Optional.of(amount.minorUnits() / 100.0);
    }
}
