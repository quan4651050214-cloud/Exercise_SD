package com.shoppingcart.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MoneyTest {

    @Test
    void formatsVietnameseCurrency() {
        assertEquals(
            "1.000.000đ",
            Money.format(1_000_000L)
        );

        assertEquals(
            "0đ",
            Money.format(0L)
        );
    }
}