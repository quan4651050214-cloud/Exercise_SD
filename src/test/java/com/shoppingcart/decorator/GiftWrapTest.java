package com.shoppingcart.decorator;

import com.shoppingcart.composite.Product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GiftWrapTest {

    @Test
    void addsServiceFee() {
        Product product = new Product("Sách", 300_000L);

        assertEquals(
            320_000L,
            new GiftWrap(product).getPrice()
        );
    }

    @Test
    void addsServiceDescription() {
        Product product = new Product("Sách", 300_000L);

        assertEquals(
            "Sách + Gói quà",
            new GiftWrap(product).getDescription()
        );
    }

    @Test
    void rejectsNullWrapped() {
        assertThrows(
            NullPointerException.class,
            () -> new GiftWrap(null)
        );
    }
}