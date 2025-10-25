package com.example.aop.aspect;

import com.example.aop.annotation.Audit;
import com.example.aop.service.AuditService;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class AuditAspect {

    private static final Logger logger = LoggerFactory.getLogger(AuditAspect.class);
    private final AuditService auditService;

    public AuditAspect(AuditService auditService) {
        this.auditService = auditService;
    }

    // intercept methods annotated with @Audit
    @Around("@annotation(com.example.aop.annotation.Audit)")
    public Object auditAround(ProceedingJoinPoint pjp) throws Throwable {
        MethodSignature sig = (MethodSignature) pjp.getSignature();
        Audit audit = sig.getMethod().getAnnotation(Audit.class);
        String action = (audit != null && !audit.value().isEmpty()) ? audit.value() : sig.getMethod().getName();

        String details = "args=" + Arrays.toString(pjp.getArgs());
        // Before: we could record pre-state (not doing here)
        Object result = pjp.proceed();
        // After successful execution: record audit
        try {
            auditService.record(null, action, details);
            logger.info("Audit recorded: action={}, details={}", action, details);
        } catch (Exception ex) {
            logger.error("Failed to persist audit: {}", ex.toString());
        }
        return result;
    }
}
