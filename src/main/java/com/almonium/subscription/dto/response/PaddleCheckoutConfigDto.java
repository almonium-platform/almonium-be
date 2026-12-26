package com.almonium.subscription.dto.response;

/**
 * What a client needs to open Paddle. {@code editionPriceId} is the price of having one missing edition made, so the
 * client can ask Paddle what it costs where the visitor is. Whether a given reader may pay is the reader's own
 * answer ({@code GET /books/purchases/offer}). An original longer than {@code editionReviewedOverWords} is sold
 * like any other, but work on it starts only once we have looked at it, which the client says before the payment.
 */
public record PaddleCheckoutConfigDto(
        String clientToken, String environment, String editionPriceId, int editionReviewedOverWords) {}
