package com.almonium.learning.book.model.enums;

/**
 * Where a payment for a missing edition stands. PENDING until Paddle says the money arrived, PAID while the edition
 * is being made, READY once it is published, REFUNDED when it could not be made and the money went back.
 */
public enum EditionPurchaseStatus {
    PENDING,
    PAID,
    READY,
    REFUNDED
}
