package com.group43.cafe_pos.app.events;

public sealed interface OrderEvent permits OrderCreated, OrderPaid { }
