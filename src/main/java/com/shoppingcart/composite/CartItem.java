package com.shoppingcart.composite;

/** Component chung của Composite và Decorator. */
public interface CartItem {
    /** Trả về mô tả của phần tử. */
    String getDescription();

    /** Trả về giá không âm, tính bằng đồng Việt Nam. */
    long getPrice();
}
