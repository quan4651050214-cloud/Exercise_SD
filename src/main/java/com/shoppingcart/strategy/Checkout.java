package com.shoppingcart.strategy;

import com.shoppingcart.composite.CartItem;

import java.util.Objects;

/** Context: quản lý Strategy và tính số tiền thanh toán cuối cùng. */
public class Checkout {
    private DiscountStrategy strategy = new NoDiscount();

    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "Strategy không được null");
    }

    /** Mỗi lần gọi áp dụng một chiến lược trên tổng tiền trước giảm giá. */
    public long calculateTotal(CartItem order) {
        long total = Objects.requireNonNull(order, "Đơn hàng không được null").getPrice();
        if (total < 0) {
            throw new IllegalArgumentException("Tổng tiền không hợp lệ");
        }
        long discount = strategy.calculateDiscount(total);
        if (discount < 0 || discount > total) {
            throw new IllegalStateException("Số tiền giảm không hợp lệ");
        }
        return total - discount;
    }
}
