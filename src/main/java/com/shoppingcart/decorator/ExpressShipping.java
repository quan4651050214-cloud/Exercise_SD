package com.shoppingcart.decorator;

import com.shoppingcart.composite.CartItem;

/** ConcreteDecorator: dịch vụ giao hỏa tốc. */
public class ExpressShipping extends ServiceDecorator {
    private static final long EXPRESS_SHIPPING_FEE = 30_000L;

    public ExpressShipping(CartItem wrapped) {
        super(wrapped);
    }

    @Override
    protected long serviceFee() {
        return EXPRESS_SHIPPING_FEE;
    }

    @Override
    protected String serviceName() {
        return "Giao hỏa tốc";
    }
}
