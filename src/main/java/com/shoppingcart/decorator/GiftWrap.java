package com.shoppingcart.decorator;

import com.shoppingcart.composite.CartItem;

/** ConcreteDecorator: dịch vụ gói quà. */
public class GiftWrap extends ServiceDecorator {
    private static final long GIFT_WRAP_FEE = 20_000L;

    public GiftWrap(CartItem wrapped) {
        super(wrapped);
    }

    @Override
    protected long serviceFee() {
        return GIFT_WRAP_FEE;
    }

    @Override
    protected String serviceName() {
        return "Gói quà";
    }
}
