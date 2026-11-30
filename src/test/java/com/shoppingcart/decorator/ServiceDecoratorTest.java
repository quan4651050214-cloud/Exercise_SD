package com.shoppingcart.decorator;

import com.shoppingcart.composite.CartItem;
import com.shoppingcart.composite.Combo;
import com.shoppingcart.composite.Product;
import com.shoppingcart.iterator.ShoppingCart;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ServiceDecoratorTest {

    @Test
    void stacksAllServices() {
        CartItem item = new Product("Sách", 300_000L);

        CartItem decorated = new DamageInsurance(
            new GiftWrap(
                new ExpressShipping(item)
            )
        );

        assertEquals(400_000L, decorated.getPrice());
        assertEquals(300_000L, item.getPrice());
    }

    @Test
    void orderDoesNotChangePrice() {
        CartItem item = new Product("Sách", 300_000L);

        CartItem first = new GiftWrap(
            new ExpressShipping(item)
        );

        CartItem second = new ExpressShipping(
            new GiftWrap(item)
        );

        assertEquals(first.getPrice(), second.getPrice());
    }

    @Test
    void decoratesCombo() {
        Combo combo = new Combo("Combo");

        combo.add(new Product("Sách", 300_000L));

        assertEquals(
            320_000L,
            new GiftWrap(combo).getPrice()
        );
    }

    @Test
    void decoratesItemInsideCart() {
        ShoppingCart cart = new ShoppingCart();

        cart.add(
            new GiftWrap(
                new Product("Sách", 300_000L)
            )
        );

        assertEquals(320_000L, cart.getPrice());
    }

    @Test
    void detectsOverflow() {
        assertThrows(
            ArithmeticException.class,
            () -> new GiftWrap(
                new Product("Sách", Long.MAX_VALUE)
            ).getPrice()
        );
    }
}