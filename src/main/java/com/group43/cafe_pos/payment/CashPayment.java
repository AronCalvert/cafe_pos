package com.group43.cafe_pos.payment;

import com.group43.cafe_pos.domain.Order;


public final class CashPayment implements PaymentStrategy {

    @Override
        public void pay(Order order) {
        System.out.println("[Cash] Customer paid " +
        order.totalWithTax(10) + " EUR");
    }

}

