package com.shoppingcart.strategy;

/** ConcreteStrategy: không áp dụng giảm giá. */
public class NoDiscount implements DiscountStrategy {
    @Override
    public long calculateDiscount(long total) {
        return 0;
    }
}
