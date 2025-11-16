package com.group43.cafe_pos.payment;

import com.group43.cafe_pos.domain.Order;

public final class CardPayment implements PaymentStrategy {

    private final String cardNumber;
    private final String cardConcat;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
        this.cardConcat = cardNumber.substring(cardNumber.length()-4, cardNumber.length());
    }

    public String getCardNumber() {
        return cardNumber;
    }
    
    @Override
    public void pay(Order order) {
    
    System.out.println("[Card] Customer paid " + order.totalWithTax(10) + " EUR with card ****" + cardConcat);
    }
}
