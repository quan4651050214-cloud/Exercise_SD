package com.shoppingcart.util;

import java.util.Locale;

/** Tiện ích định dạng số tiền VNĐ; không tham gia logic tính giá. */
public final class Money {
    private Money() {
    }

    public static String format(long value) {
        return String.format(Locale.US, "%,d", value).replace(',', '.') + "đ";
    }
}
