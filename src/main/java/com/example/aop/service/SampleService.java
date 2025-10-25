package com.example.aop.service;

import com.example.aop.annotation.Audit;
import org.springframework.stereotype.Service;

@Service
public class SampleService {

    // Simple business method that we will log and audit
    public String greet(String name) {
        return "Hello, " + name + "!";
    }

    @Audit("create-order")
    public String createOrder(String productId, int qty) {
        // pretend do business work
        return "ORDER:" + productId + ":" + qty;
    }
}
