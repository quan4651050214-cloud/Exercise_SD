package com.shoppingcart.decorator;

import com.shoppingcart.composite.CartItem;

/** ConcreteDecorator: dịch vụ bảo hiểm rơi vỡ. */
public class DamageInsurance extends ServiceDecorator {
    private static final long DAMAGE_INSURANCE_FEE = 50_000L;

    public DamageInsurance(CartItem wrapped) {
        super(wrapped);
    }

    @Override
    protected long serviceFee() {
        return DAMAGE_INSURANCE_FEE;
    }

    @Override
    protected String serviceName() {
        return "Bảo hiểm rơi vỡ";
    }
}
