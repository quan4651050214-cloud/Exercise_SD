package com.shoppingcart.composite;

import java.util.Objects;

/** Leaf: sản phẩm đơn lẻ, không chứa phần tử con. */
public class Product implements CartItem {
    private final String name;
    private final long price;

    public Product(String name, long price) {
        this.name = Objects.requireNonNull(name, "Tên sản phẩm không được null");
        if (price < 0) {
            throw new IllegalArgumentException("Giá không hợp lệ");
        }
        this.price = price;
    }

    @Override
    public String getDescription() {
        return name;
    }

    @Override
    public long getPrice() {
        return price;
    }
}
