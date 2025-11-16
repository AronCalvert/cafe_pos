package com.group43.cafe_pos.spring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CafePosController {
    
    @GetMapping("/")
    public String home() {
        return "Hello, Home!";
    }
    
    @GetMapping("/kitchen")
    public String kitchen() {
        return "Hello, Kitchen!";
    }

    @GetMapping("/delivery-desk")
    public String deliveryDesk() {
        return "Hello, Delivery Desk!";
    }
}
