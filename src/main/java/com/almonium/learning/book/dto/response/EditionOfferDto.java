package com.almonium.learning.book.dto.response;

/**
 * What paying for a missing edition would bring this reader. {@code sold} is false where this reader cannot pay
 * for one at all: an environment that only reads another's library sells to its operators alone.
 * {@code premiumGift} is true when the payment would be the account's first and the reader is not a member: that
 * one comes with a month of Premium.
 */
public record EditionOfferDto(boolean sold, boolean premiumGift) {}
