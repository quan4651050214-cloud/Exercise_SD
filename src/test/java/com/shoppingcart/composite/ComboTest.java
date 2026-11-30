package com.shoppingcart.composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ComboTest {

    @Test
    void emptyCombo() {
        assertEquals(0L, new Combo("Rỗng").getPrice());
    }

    @Test
    void sumsProducts() {
        Combo combo = new Combo("Combo");

        combo.add(new Product("Tai nghe", 400_000L));
        combo.add(new Product("Chuột", 200_000L));

        assertEquals(600_000L, combo.getPrice());
    }

    @Test
    void sumsNestedCombos() {
        Combo inner = new Combo("Trong");
        inner.add(new Product("Chuột", 200_000L));

        Combo middle = new Combo("Giữa");
        middle.add(inner);

        Combo outer = new Combo("Ngoài");
        outer.add(middle);
        outer.add(new Product("Tai nghe", 400_000L));

        assertEquals(600_000L, outer.getPrice());
    }

    @Test
    void removesChild() {
        Combo combo = new Combo("Combo");
        Product product = new Product("Sách", 300_000L);

        combo.add(product);
        combo.remove(product);

        assertEquals(0L, combo.getPrice());
    }

    @Test
    void includesNestedDescriptions() {
        Combo inner = new Combo("Trong");
        inner.add(new Product("Chuột", 200_000L));

        Combo outer = new Combo("Ngoài");
        outer.add(inner);

        assertTrue(
            outer.getDescription().contains("Chuột - 200.000đ")
        );
    }

    @Test
    void rejectsNullChild() {
        assertThrows(
            NullPointerException.class,
            () -> new Combo("Combo").add(null)
        );
    }

    @Test
    void rejectsNullName() {
        assertThrows(
            NullPointerException.class,
            () -> new Combo(null)
        );
    }

    @Test
    void detectsOverflow() {
        Combo combo = new Combo("Combo");

        combo.add(new Product("A", Long.MAX_VALUE));
        combo.add(new Product("B", 1L));

        assertThrows(
            ArithmeticException.class,
            combo::getPrice
        );
    }
}