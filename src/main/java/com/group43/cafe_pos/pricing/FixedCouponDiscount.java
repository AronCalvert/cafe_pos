package com.group43.cafe_pos.pricing;

import com.group43.cafe_pos.common.Money;

public final class FixedCouponDiscount implements DiscountPolicy {
    private final Money amount;
    public FixedCouponDiscount(Money amount) { this.amount = amount; }
    @Override public Money discountOf(Money subtotal) {
        if (amount.asBigDecimal().compareTo(subtotal.asBigDecimal()) > 0) return subtotal;
        return amount;
    }
}
