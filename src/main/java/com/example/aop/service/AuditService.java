package com.example.aop.service;

import com.example.aop.entity.AuditLog;
import com.example.aop.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class AuditService {

    private final AuditLogRepository repository;

    public AuditService(AuditLogRepository repository) {
        this.repository = repository;
    }

    public AuditLog record(String username, String action, String details) {
        AuditLog log = new AuditLog(username, action, details, Instant.now());
        return repository.save(log);
    }

    public List<AuditLog> listAll() {
        return repository.findAll();
    }
}
