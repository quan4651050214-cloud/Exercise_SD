package com.shoppingcart.strategy;

/** Strategy: hợp đồng chung của các chính sách giảm giá. */
public interface DiscountStrategy {
    /**
     * Tính số tiền được giảm, không phải số tiền phải thanh toán.
     * @param total Tổng tiền không âm trước giảm giá (VNĐ).
     * @return Số tiền giảm trong khoảng từ 0 đến total.
     */
    long calculateDiscount(long total);
}
