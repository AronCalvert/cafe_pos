package com.group43.cafe_pos.decorator;

import com.group43.cafe_pos.catalog.Product;
import com.group43.cafe_pos.common.Money;

public final class Syrup extends ProductDecorator {
    private static final Money SURCHARGE = Money.of(0.40);
    public Syrup(Product base) { super(base); }
    @Override public String name() { return base.name() + " + Syrup"; }
    @Override public Money price() { return (base instanceof Priced p ? p.price() : base.basePrice()).add(SURCHARGE); }
}
