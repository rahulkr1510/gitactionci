package com.example.enterprise.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public double calculateTotal(double price, int quantity) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must be greater than or equal to zero");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        return price + quantity;
    }
}
