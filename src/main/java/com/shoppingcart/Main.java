package com.shoppingcart;

import com.shoppingcart.composite.CartItem;
import com.shoppingcart.composite.Combo;
import com.shoppingcart.composite.Product;
import com.shoppingcart.decorator.ExpressShipping;
import com.shoppingcart.decorator.GiftWrap;
import com.shoppingcart.iterator.ShoppingCart;
import com.shoppingcart.strategy.Checkout;
import com.shoppingcart.strategy.FixedDiscount;
import com.shoppingcart.strategy.PercentageDiscount;
import com.shoppingcart.util.Money;

import java.util.Iterator;

/** Client: mô phỏng đầy đủ kịch bản kiểm thử của đề bài. */
public class Main {
    public static void main(String[] args) {
        Product book = new Product("Sách Design Patterns", 300_000L);
        Product pen = new Product("Bút ký", 50_000L);

        Combo studentCombo = new Combo("Combo Sinh Viên");
        studentCombo.add(new Product("Tai nghe", 400_000L));
        studentCombo.add(new Product("Chuột", 200_000L));

        ShoppingCart cart = new ShoppingCart();
        cart.add(book);
        cart.add(pen);
        cart.add(studentCombo);

        System.out.println("=== CHI TIẾT GIỎ HÀNG ===");
        Iterator<CartItem> iterator = cart.iterator();
        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            System.out.println(item.getDescription() + ": " + Money.format(item.getPrice()));
        }
        System.out.println("Tổng tiền gốc: " + Money.format(cart.getPrice()));

        CartItem order = new GiftWrap(cart);
        order = new ExpressShipping(order);
        System.out.println("Đơn hàng: " + order.getDescription());
        System.out.println("Tổng sau dịch vụ: " + Money.format(order.getPrice()));

        Checkout checkout = new Checkout();
        checkout.setDiscountStrategy(new PercentageDiscount(10));
        System.out.println("Thanh toán giảm 10%: " + Money.format(checkout.calculateTotal(order)));

        checkout.setDiscountStrategy(new FixedDiscount(150_000L, 500_000L));
        System.out.println("Thanh toán giảm 150.000đ: "
                + Money.format(checkout.calculateTotal(order)));
    }
}
