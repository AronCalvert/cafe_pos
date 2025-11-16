package com.group43.cafe_pos.spring;

import com.group43.cafe_pos.app.CheckoutService;
import com.group43.cafe_pos.domain.*;
import com.group43.cafe_pos.pricing.*;
import com.group43.cafe_pos.ui.OrderController;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CafePosConfig {

    @Bean
    public DiscountPolicy discountPolicy() {
        return new LoyaltyPercentDiscount(5);
    }

    @Bean
    public TaxPolicy taxPolicy() {
        return new FixedRateTaxPolicy(10);
    }

    @Bean
    public PricingService pricingService(DiscountPolicy discountPolicy, TaxPolicy taxPolicy) {
        return new PricingService(discountPolicy, taxPolicy);
    }

    @Bean
    public CheckoutService checkoutService(OrderRepository orderRepository, PricingService pricingService) {
        return new CheckoutService(orderRepository, pricingService);
    }

    @Bean
    public OrderController orderController(OrderRepository orderRepository, CheckoutService checkoutService) {
        return new OrderController(orderRepository, checkoutService);
    }

    @Bean
    
    public CommandLineRunner demoRunner(OrderController orderController) {
        return args -> {
            System.out.println("=== Cafe POS demo ===");

            // 1. Create a new empty order
            OrderID orderId = orderController.createOrder();
            System.out.println("Created order: " + orderId);

            // 2. Add some items
            // assuming your ProductFactory supports these recipe strings
            orderController.addItem(orderId, "LAT", 2);
            orderController.addItem(orderId, "ESP+SYP+L", 1);

            System.out.println("Added items to order: " + orderId);

            // 3. Checkout with, say, 10% tax (or whatever you expect)
            String receipt = orderController.checkout(orderId, 10);
            System.out.println("=== Receipt ===");
            System.out.println(receipt);

            // 1. Create a new empty order
            OrderID orderId2 = orderController.createOrder();
            System.out.println("Created order: " + orderId);

            // 2. Add some items
            // assuming your ProductFactory supports these recipe strings
            orderController.addItem(orderId2, "LAT", 2);
            orderController.addItem(orderId2, "ESP+SYP+L", 1);

            System.out.println("Added items to order: " + orderId2);

            // 3. Checkout with, say, 10% tax (or whatever you expect)
            String receipt2 = orderController.checkout(orderId2, 10);
            System.out.println("=== Receipt ===");
            System.out.println(receipt2);

            System.out.println("=== Demo complete, order should now be in the database ===");
        };
    }
}

