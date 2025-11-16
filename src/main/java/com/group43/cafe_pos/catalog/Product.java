package com.group43.cafe_pos.catalog;

import com.group43.cafe_pos.common.Money;

public interface Product {
    String id();
    String name();
    Money basePrice();
}
