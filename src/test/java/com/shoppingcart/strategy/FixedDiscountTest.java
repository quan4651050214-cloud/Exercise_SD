package com.shoppingcart.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FixedDiscountTest {

    @Test
    void appliesAtThreshold() {
        FixedDiscount strategy =
            new FixedDiscount(150_000L, 500_000L);

        assertEquals(
            150_000L,
            strategy.calculateDiscount(500_000L)
        );
    }

    @Test
    void doesNotApplyBelowThreshold() {
        FixedDiscount strategy =
            new FixedDiscount(150_000L, 500_000L);

        assertEquals(
            0L,
            strategy.calculateDiscount(499_999L)
        );
    }

    @Test
    void capsDiscountAtTotal() {
        FixedDiscount strategy =
            new FixedDiscount(500_000L, 0L);

        assertEquals(
            300_000L,
            strategy.calculateDiscount(300_000L)
        );
    }

    @Test
    void rejectsNegativeConfiguration() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new FixedDiscount(-1L, 0L)
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> new FixedDiscount(1L, -1L)
        );
    }
}