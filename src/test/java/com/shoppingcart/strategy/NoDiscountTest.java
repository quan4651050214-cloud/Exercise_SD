package com.shoppingcart.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NoDiscountTest {

    @Test
    void returnsZero() {
        NoDiscount strategy = new NoDiscount();

        assertEquals(
            0L,
            strategy.calculateDiscount(1_000_000L)
        );
    }
}