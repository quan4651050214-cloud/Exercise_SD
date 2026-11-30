package com.shoppingcart.iterator;

import com.shoppingcart.composite.CartItem;
import com.shoppingcart.composite.Combo;
import com.shoppingcart.composite.Product;

import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CartIteratorTest {

    @Test
    void traversesInInsertionOrder() {
        ShoppingCart cart = new ShoppingCart();

        Product first = new Product("Sách", 300_000L);

        Combo second = new Combo("Combo");
        second.add(new Product("Chuột", 200_000L));

        cart.add(first);
        cart.add(second);

        Iterator<CartItem> iterator = cart.iterator();

        assertTrue(iterator.hasNext());
        assertSame(first, iterator.next());
        assertSame(second, iterator.next());
        assertFalse(iterator.hasNext());
    }

    @Test
    void emptyIterator() {
        assertFalse(
            new ShoppingCart().iterator().hasNext()
        );
    }

    @Test
    void throwsWhenExhausted() {
        Iterator<CartItem> iterator =
            new ShoppingCart().iterator();

        assertThrows(
            NoSuchElementException.class,
            iterator::next
        );
    }

    @Test
    void iteratorsAreIndependent() {
        ShoppingCart cart = new ShoppingCart();

        Product product = new Product("Sách", 300_000L);
        cart.add(product);

        Iterator<CartItem> first = cart.iterator();
        Iterator<CartItem> second = cart.iterator();

        assertSame(product, first.next());
        assertFalse(first.hasNext());

        assertTrue(second.hasNext());
        assertSame(product, second.next());
    }

    @Test
    void doesNotExposeRemoval() {
        ShoppingCart cart = new ShoppingCart();

        cart.add(new Product("Sách", 300_000L));

        Iterator<CartItem> iterator = cart.iterator();
        iterator.next();

        assertThrows(
            UnsupportedOperationException.class,
            iterator::remove
        );

        assertEquals(300_000L, cart.getPrice());
    }

    @Test
    void rejectsNullDelegate() {
        assertThrows(
            NullPointerException.class,
            () -> new CartIterator(null)
        );
    }
}