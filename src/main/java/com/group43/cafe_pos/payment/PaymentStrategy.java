package com.group43.cafe_pos.payment;

import com.group43.cafe_pos.domain.Order;

public interface PaymentStrategy {
    void pay(Order order);
}

