package com.shoppingcart.iterator;

import com.shoppingcart.composite.Combo;
import com.shoppingcart.composite.Product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ShoppingCartTest {

    @Test
    void emptyCart() {
        assertEquals(0L, new ShoppingCart().getPrice());
    }

    @Test
    void sumsProductAndCombo() {
        ShoppingCart cart = new ShoppingCart();

        cart.add(new Product("Sách", 300_000L));
        cart.add(new Product("Bút", 50_000L));

        Combo combo = new Combo("Combo");

        combo.add(new Product("Tai nghe", 400_000L));
        combo.add(new Product("Chuột", 200_000L));

        cart.add(combo);

        assertEquals(950_000L, cart.getPrice());
    }

    @Test
    void removesItem() {
        ShoppingCart cart = new ShoppingCart();
        Product product = new Product("Sách", 300_000L);

        cart.add(product);
        cart.remove(product);

        assertEquals(0L, cart.getPrice());
    }

    @Test
    void supportsNestedCartByDesign() {
        ShoppingCart outer = new ShoppingCart();
        ShoppingCart inner = new ShoppingCart();

        inner.add(new Product("Sách", 300_000L));
        outer.add(inner);

        assertEquals(300_000L, outer.getPrice());
    }

    @Test
    void rejectsNullItem() {
        assertThrows(
            NullPointerException.class,
            () -> new ShoppingCart().add(null)
        );
    }

    @Test
    void detectsOverflow() {
        ShoppingCart cart = new ShoppingCart();

        cart.add(new Product("A", Long.MAX_VALUE));
        cart.add(new Product("B", 1L));

        assertThrows(
            ArithmeticException.class,
            cart::getPrice
        );
    }
}