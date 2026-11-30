package com.shoppingcart.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PercentageDiscountTest {

    @Test
    void calculatesTenPercent() {
        PercentageDiscount strategy =
            new PercentageDiscount(10);

        assertEquals(
            100_000L,
            strategy.calculateDiscount(1_000_000L)
        );
    }

    @Test
    void roundsHalfUp() {
        PercentageDiscount strategy =
            new PercentageDiscount(50);

        assertEquals(
            1L,
            strategy.calculateDiscount(1L)
        );
    }

    @Test
    void acceptsBoundaryPercentages() {
        PercentageDiscount zeroDiscount =
            new PercentageDiscount(0);

        PercentageDiscount fullDiscount =
            new PercentageDiscount(100);

        assertEquals(
            0L,
            zeroDiscount.calculateDiscount(100L)
        );

        assertEquals(
            100L,
            fullDiscount.calculateDiscount(100L)
        );
    }

    @Test
    void rejectsInvalidPercentage() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new PercentageDiscount(-1)
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> new PercentageDiscount(101)
        );
    }
}