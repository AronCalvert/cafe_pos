package com.group43.cafe_pos.pricing;

import com.group43.cafe_pos.common.Money;

public interface TaxPolicy {
    Money taxOn(Money amount);
}
