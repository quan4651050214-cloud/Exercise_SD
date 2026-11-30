package com.shoppingcart.composite;

import com.shoppingcart.util.Money;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

/** Composite: gói sản phẩm có thể chứa nhiều CartItem, kể cả Combo khác. */
public class Combo implements CartItem {
    private final String name;
    private final List<CartItem> children = new ArrayList<>();

    public Combo(String name) {
        this.name = Objects.requireNonNull(name, "Tên combo không được null");
    }

    public void add(CartItem item) {
        children.add(Objects.requireNonNull(item, "Phần tử không được null"));
    }

    public void remove(CartItem item) {
        children.remove(item);
    }

    /** Tính tổng đệ quy thông qua interface CartItem. */
    @Override
    public long getPrice() {
        long total = 0;
        for (CartItem item : children) {
            total = Math.addExact(total, item.getPrice());
        }
        return total;
    }

    @Override
    public String getDescription() {
        StringJoiner details = new StringJoiner("; ", name + " [", "]");
        for (CartItem item : children) {
            details.add(item.getDescription() + " - " + Money.format(item.getPrice()));
        }
        return details.toString();
    }
}
