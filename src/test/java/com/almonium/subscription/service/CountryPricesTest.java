package com.almonium.subscription.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.almonium.config.properties.PaddleProperties;
import com.almonium.subscription.exception.PaddleIntegrationException;
import com.almonium.subscription.service.PaddleApiService.Money;
import com.almonium.subscription.service.PaddleApiService.PriceBook;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CountryPricesTest {
    private static final PriceBook MONTHLY = new PriceBook(new Money(1200, "USD"), Map.of("UA", new Money(700, "USD")));
    private static final PriceBook FLAT = new PriceBook(new Money(8000, "USD"), Map.of());

    private PaddleApiService paddle;
    private CountryPrices prices;

    @BeforeEach
    void setUp() {
        paddle = mock(PaddleApiService.class);
        prices = new CountryPrices(paddle, catalog(), true);
    }

    @Test
    void aCountryWithItsOwnAmountPaysItAndEveryOtherPaysTheBaseAmount() {
        everyPriceIs(FLAT);
        when(paddle.priceBook("pri_regular_monthly")).thenReturn(MONTHLY);
        prices.refresh();

        assertThat(prices.priceIn("pri_regular_monthly", Optional.of("UA"))).contains(7.0);
        assertThat(prices.priceIn("pri_regular_monthly", Optional.of("ua"))).contains(7.0);
        assertThat(prices.priceIn("pri_regular_monthly", Optional.of("DE"))).contains(12.0);
        assertThat(prices.priceIn("pri_regular_monthly", Optional.empty())).contains(12.0);
    }

    @Test
    void thereIsNoAnswerBeforePaddleHasAnsweredOnce() {
        assertThat(prices.priceIn("pri_regular_monthly", Optional.of("UA"))).isEmpty();
    }

    @Test
    void theAmountsReadLastStayWhenPaddleStopsAnswering() {
        everyPriceIs(FLAT);
        when(paddle.priceBook("pri_regular_monthly")).thenReturn(MONTHLY);
        prices.refresh();
        when(paddle.priceBook("pri_regular_monthly")).thenThrow(new PaddleIntegrationException("down"));
        prices.refresh();

        assertThat(prices.priceIn("pri_regular_monthly", Optional.of("UA"))).contains(7.0);
    }

    @Test
    void onePriceThatFailsDoesNotStopTheOthersBeingRead() {
        everyPriceIs(FLAT);
        when(paddle.priceBook("pri_regular_monthly")).thenThrow(new PaddleIntegrationException("down"));
        prices.refresh();

        assertThat(prices.priceIn("pri_regular_monthly", Optional.of("UA"))).isEmpty();
        assertThat(prices.priceIn("pri_founder_annual", Optional.of("UA"))).contains(80.0);
    }

    @Test
    void anAmountThatIsNotInDollarsIsNotStated() {
        everyPriceIs(FLAT);
        when(paddle.priceBook("pri_regular_monthly"))
                .thenReturn(new PriceBook(new Money(1200, "USD"), Map.of("DE", new Money(1100, "EUR"))));
        prices.refresh();

        assertThat(prices.priceIn("pri_regular_monthly", Optional.of("DE"))).isEmpty();
        assertThat(prices.priceIn("pri_regular_monthly", Optional.of("FR"))).contains(12.0);
    }

    @Test
    void switchedOffItAsksPaddleNothing() {
        CountryPrices off = new CountryPrices(paddle, catalog(), false);

        off.refresh();

        verifyNoInteractions(paddle);
        assertThat(off.priceIn("pri_regular_monthly", Optional.of("UA"))).isEmpty();
    }

    private void everyPriceIs(PriceBook book) {
        for (String priceId : catalog().planPriceIds()) {
            when(paddle.priceBook(priceId)).thenReturn(book);
        }
    }

    private static PaddlePriceCatalog catalog() {
        PaddleProperties properties = new PaddleProperties();
        properties.getPrices().setPremiumMonthly("pri_regular_monthly");
        properties.getPrices().setPremiumAnnual("pri_regular_annual");
        properties.getPrices().setFounderMonthly("pri_founder_monthly");
        properties.getPrices().setFounderAnnual("pri_founder_annual");
        properties.getPrices().setEdition("pri_edition");
        return new PaddlePriceCatalog(properties);
    }
}
