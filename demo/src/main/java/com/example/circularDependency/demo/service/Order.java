package com.example.circularDependency.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class Order {
    User user;

    @Autowired
    @Lazy
    public Order(User user) {
        this.user=user;
        System.out.println("Order is created");
    }
}
