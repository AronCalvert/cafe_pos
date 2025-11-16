package com.group43.cafe_pos.decorator;

import com.group43.cafe_pos.catalog.Product;
import com.group43.cafe_pos.common.Money;

public final class OatMilk extends ProductDecorator {
    private static final Money SURCHARGE = Money.of(0.50);
    public OatMilk(Product base) { super(base); }
    @Override public String name() { return base.name() + " + Oat Milk"; }
    @Override public Money price() { return (base instanceof Priced p ? p.price() : base.basePrice()).add(SURCHARGE); }
}
