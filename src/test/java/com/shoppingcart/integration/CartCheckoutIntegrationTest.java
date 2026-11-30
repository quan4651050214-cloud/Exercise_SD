package com.shoppingcart.integration;

import com.shoppingcart.composite.CartItem;
import com.shoppingcart.composite.Combo;
import com.shoppingcart.composite.Product;
import com.shoppingcart.decorator.ExpressShipping;
import com.shoppingcart.decorator.GiftWrap;
import com.shoppingcart.iterator.ShoppingCart;
import com.shoppingcart.strategy.Checkout;
import com.shoppingcart.strategy.FixedDiscount;
import com.shoppingcart.strategy.PercentageDiscount;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CartCheckoutIntegrationTest {

    /**
     * Kiểm tra toàn bộ kịch bản nghiệp vụ
     * quản lý giỏ hàng và thanh toán theo đề bài.
     */
    @Test
    void matchesAssignmentScenario() {

        // 1. Khởi tạo sản phẩm và giỏ hàng
        ShoppingCart cart = new ShoppingCart();

        cart.add(
            new Product("Sách Design Patterns", 300_000L)
        );

        cart.add(
            new Product("Bút ký", 50_000L)
        );

        // 2. Composite: tạo Combo Sinh Viên
        Combo combo = new Combo("Combo Sinh Viên");

        combo.add(
            new Product("Tai nghe", 400_000L)
        );

        combo.add(
            new Product("Chuột", 200_000L)
        );

        cart.add(combo);

        // 3. Kiểm tra tổng tiền gốc
        assertEquals(
            950_000L,
            cart.getPrice()
        );

        // 4. Decorator: bổ sung dịch vụ
        CartItem order = new ExpressShipping(
            new GiftWrap(cart)
        );

        assertEquals(
            1_000_000L,
            order.getPrice()
        );

        // 5. Strategy: giảm giá theo phần trăm
        Checkout checkout = new Checkout();

        checkout.setDiscountStrategy(
            new PercentageDiscount(10)
        );

        assertEquals(
            900_000L,
            checkout.calculateTotal(order)
        );

        // 6. Thay đổi Strategy tại runtime
        checkout.setDiscountStrategy(
            new FixedDiscount(150_000L, 500_000L)
        );

        assertEquals(
            850_000L,
            checkout.calculateTotal(order)
        );
    }
}