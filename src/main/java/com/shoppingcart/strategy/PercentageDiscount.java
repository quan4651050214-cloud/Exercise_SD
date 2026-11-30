package com.shoppingcart.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** ConcreteStrategy: giảm theo phần trăm, làm tròn đến đơn vị đồng. */
public class PercentageDiscount implements DiscountStrategy {
    private final int percent;

    public PercentageDiscount(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Phần trăm không hợp lệ");
        }
        this.percent = percent;
    }

    @Override
    public long calculateDiscount(long total) {
        return BigDecimal.valueOf(total)
                .multiply(BigDecimal.valueOf(percent))
                .divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP)
                .longValueExact();
    }
}
