package com.group43.cafe_pos.app.events;
import com.group43.cafe_pos.domain.OrderID;

public record OrderCreated(OrderID orderId) implements OrderEvent { }
