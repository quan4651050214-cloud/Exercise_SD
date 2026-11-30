package com.shoppingcart.iterator;

import com.shoppingcart.composite.CartItem;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/** Composite, ConcreteAggregate và ConcreteComponent của hệ thống. */
public class ShoppingCart implements CartItem, Iterable<CartItem> {
    private final List<CartItem> items = new ArrayList<>();

    public void add(CartItem item) {
        items.add(Objects.requireNonNull(item, "Phần tử không được null"));
    }

    public void remove(CartItem item) {
        items.remove(item);
    }

    @Override
    public String getDescription() {
        return "Giỏ hàng";
    }

    @Override
    public long getPrice() {
        long total = 0;
        for (CartItem item : this) {
            total = Math.addExact(total, item.getPrice());
        }
        return total;
    }

    /** Tạo bộ duyệt mới, không công khai danh sách nội bộ. */
    @Override
    public Iterator<CartItem> iterator() {
        return new CartIterator(items.iterator());
    }
}
