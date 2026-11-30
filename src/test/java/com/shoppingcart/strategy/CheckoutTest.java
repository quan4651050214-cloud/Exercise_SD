package com.shoppingcart.strategy;

import com.shoppingcart.composite.CartItem;
import com.shoppingcart.composite.Product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CheckoutTest {

    @Test
    void defaultsToNoDiscount() {
        Checkout checkout = new Checkout();

        CartItem order = new Product("Đơn", 1_000_000L);

        assertEquals(
            1_000_000L,
            checkout.calculateTotal(order)
        );
    }

    @Test
    void switchesStrategiesAtRuntime() {
        Checkout checkout = new Checkout();

        CartItem order = new Product("Đơn", 1_000_000L);

        checkout.setDiscountStrategy(
            new PercentageDiscount(10)
        );

        assertEquals(
            900_000L,
            checkout.calculateTotal(order)
        );

        checkout.setDiscountStrategy(
            new FixedDiscount(150_000L, 500_000L)
        );

        assertEquals(
            850_000L,
            checkout.calculateTotal(order)
        );
    }

    @Test
    void rejectsNullStrategy() {
        Checkout checkout = new Checkout();

        assertThrows(
            NullPointerException.class,
            () -> checkout.setDiscountStrategy(null)
        );
    }

    @Test
    void rejectsNullOrder() {
        Checkout checkout = new Checkout();

        assertThrows(
            NullPointerException.class,
            () -> checkout.calculateTotal(null)
        );
    }

    @Test
    void rejectsInvalidDiscount() {
        Checkout checkout = new Checkout();

        checkout.setDiscountStrategy(
            total -> -1L
        );

        assertThrows(
            IllegalStateException.class,
            () -> checkout.calculateTotal(
                new Product("Đơn", 100L)
            )
        );

        checkout.setDiscountStrategy(
            total -> total + 1L
        );

        assertThrows(
            IllegalStateException.class,
            () -> checkout.calculateTotal(
                new Product("Đơn", 100L)
            )
        );
    }
}