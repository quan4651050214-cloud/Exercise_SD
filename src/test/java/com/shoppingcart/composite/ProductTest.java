package com.shoppingcart.composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductTest {

    @Test
    void returnsPriceAndDescription() {
        Product product = new Product("Sách", 300_000L);

        assertEquals(300_000L, product.getPrice());
        assertEquals("Sách", product.getDescription());
    }

    @Test
    void acceptsZeroPrice() {
        assertEquals(
            0L,
            new Product("Quà", 0L).getPrice()
        );
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Product("Sách", -1L)
        );
    }

    @Test
    void rejectsNullName() {
        assertThrows(
            NullPointerException.class,
            () -> new Product(null, 1L)
        );
    }
}