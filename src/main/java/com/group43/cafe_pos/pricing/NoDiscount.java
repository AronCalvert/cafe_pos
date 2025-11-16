package com.group43.cafe_pos.pricing;

import com.group43.cafe_pos.common.Money;

public final class NoDiscount implements DiscountPolicy {
    @Override public Money discountOf(Money subtotal) { return Money.zero(); }
}
