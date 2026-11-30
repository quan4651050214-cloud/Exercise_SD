package com.shoppingcart.decorator;

import com.shoppingcart.composite.CartItem;

import java.util.Objects;

/** Decorator: bọc một CartItem và bổ sung chi phí dịch vụ. */
public abstract class ServiceDecorator implements CartItem {
    protected final CartItem wrapped;

    protected ServiceDecorator(CartItem wrapped) {
        this.wrapped = Objects.requireNonNull(wrapped, "Đối tượng bọc không được null");
    }

    /** Phí dịch vụ cố định, không âm. */
    protected abstract long serviceFee();

    protected abstract String serviceName();

    @Override
    public final long getPrice() {
        return Math.addExact(wrapped.getPrice(), serviceFee());
    }

    @Override
    public final String getDescription() {
        return wrapped.getDescription() + " + " + serviceName();
    }
}
