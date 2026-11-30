package com.shoppingcart.strategy;

/** ConcreteStrategy: giảm số tiền cố định khi đạt ngưỡng đơn hàng. */
public class FixedDiscount implements DiscountStrategy {
    private final long amount;
    private final long minTotal;

    public FixedDiscount(long amount, long minTotal) {
        if (amount < 0 || minTotal < 0) {
            throw new IllegalArgumentException("Mức giảm không hợp lệ");
        }
        this.amount = amount;
        this.minTotal = minTotal;
    }

    @Override
    public long calculateDiscount(long total) {
        return total >= minTotal ? Math.min(amount, total) : 0;
    }
}
