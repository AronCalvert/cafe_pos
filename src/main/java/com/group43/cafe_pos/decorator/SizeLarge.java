package com.group43.cafe_pos.decorator;

import com.group43.cafe_pos.catalog.Product;
import com.group43.cafe_pos.common.Money;

public final class SizeLarge extends ProductDecorator {
    private static final Money SURCHARGE = Money.of(0.70);
    public SizeLarge(Product base) { super(base); }
    @Override public String name() { return base.name() + " (Large)"; }
    @Override public Money price() { return (base instanceof Priced p ? p.price() : base.basePrice()).add(SURCHARGE); }
}
