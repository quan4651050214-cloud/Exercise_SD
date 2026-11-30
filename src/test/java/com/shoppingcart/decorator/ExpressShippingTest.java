package com.shoppingcart.decorator;

import com.shoppingcart.composite.Product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ExpressShippingTest {

    @Test
    void addsServiceFee() {
        Product product = new Product("Sách", 300_000L);

        assertEquals(
            330_000L,
            new ExpressShipping(product).getPrice()
        );
    }

    @Test
    void addsServiceDescription() {
        Product product = new Product("Sách", 300_000L);

        assertEquals(
            "Sách + Giao hỏa tốc",
            new ExpressShipping(product).getDescription()
        );
    }

    @Test
    void rejectsNullWrapped() {
        assertThrows(
            NullPointerException.class,
            () -> new ExpressShipping(null)
        );
    }
}