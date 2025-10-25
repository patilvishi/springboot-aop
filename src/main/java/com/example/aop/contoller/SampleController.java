package com.example.aop.controller;

import com.example.aop.entity.AuditLog;
import com.example.aop.service.AuditService;
import com.example.aop.service.SampleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SampleController {

    private final SampleService sampleService;
    private final AuditService auditService;

    public SampleController(SampleService sampleService, AuditService auditService) {
        this.sampleService = sampleService;
        this.auditService = auditService;
    }

    @GetMapping("/greet")
    public Map<String, String> greet(@RequestParam(defaultValue = "World") String name) {
        String message = sampleService.greet(name);
        return Map.of("message", message);
    }

    @PostMapping("/orders")
    public Map<String, String> createOrder(@RequestBody Map<String, Object> payload) {
        String productId = payload.getOrDefault("productId", "unknown").toString();
        int qty = Integer.parseInt(payload.getOrDefault("qty", "1").toString());
        String orderId = sampleService.createOrder(productId, qty);
        return Map.of("orderId", orderId);
    }

    @GetMapping("/audits")
    public List<AuditLog> listAudits() {
        return auditService.listAll();
    }
}
