package com.shoppingcart.decorator;

import com.shoppingcart.composite.Product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DamageInsuranceTest {

    @Test
    void addsServiceFee() {
        Product product = new Product("Sách", 300_000L);

        assertEquals(
            350_000L,
            new DamageInsurance(product).getPrice()
        );
    }

    @Test
    void addsServiceDescription() {
        Product product = new Product("Sách", 300_000L);

        assertEquals(
            "Sách + Bảo hiểm rơi vỡ",
            new DamageInsurance(product).getDescription()
        );
    }

    @Test
    void rejectsNullWrapped() {
        assertThrows(
            NullPointerException.class,
            () -> new DamageInsurance(null)
        );
    }
}