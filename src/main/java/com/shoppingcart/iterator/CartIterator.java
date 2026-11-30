package com.shoppingcart.iterator;

import com.shoppingcart.composite.CartItem;

import java.util.Iterator;
import java.util.Objects;

/** ConcreteIterator: ủy quyền việc duyệt cho Iterator của Java. */
class CartIterator implements Iterator<CartItem> {
    private final Iterator<CartItem> delegate;

    CartIterator(Iterator<CartItem> delegate) {
        this.delegate = Objects.requireNonNull(delegate, "Iterator không được null");
    }

    @Override
    public boolean hasNext() {
        return delegate.hasNext();
    }

    @Override
    public CartItem next() {
        return delegate.next();
    }
}
