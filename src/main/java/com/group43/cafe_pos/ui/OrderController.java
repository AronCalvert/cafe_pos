package com.group43.cafe_pos.ui;

import com.group43.cafe_pos.app.CheckoutService;
import com.group43.cafe_pos.domain.*;
import com.group43.cafe_pos.factory.ProductFactory;

public final class OrderController {
    private final OrderRepository repo;
    private final CheckoutService checkout;
    private final ProductFactory factory = new ProductFactory();


    public OrderController(OrderRepository repo, CheckoutService checkout) {
        this.repo = repo; this.checkout = checkout;
    }

    public OrderID createOrder() {
        OrderID id = OrderID.newID();
        repo.save(new Order(id));
        return id;
    }

    public void addItem(OrderID orderId, String recipe, int qty) {
        Order order = repo.findById(orderId).orElseThrow();
        order.addItem(new LineItem(factory.create(recipe), qty));
        repo.save(order);
    }

    public String checkout(OrderID orderId, int taxPercent) {
        return checkout.checkout(orderId, taxPercent);
    }


}
