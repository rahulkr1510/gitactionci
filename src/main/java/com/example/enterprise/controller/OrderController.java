package com.example.enterprise.controller;

import com.example.enterprise.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/calculate")
    public double calculateTotal(@RequestParam double price, @RequestParam int quantity) {
        return orderService.calculateTotal(price, quantity);
    }
}
