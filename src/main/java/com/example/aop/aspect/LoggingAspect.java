package com.example.aop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // pointcut: all public methods in service package
    @Pointcut("execution(public * com.example.aop.service..*(..))")
    public void servicePublicMethods() {}

    @Around("servicePublicMethods()")
    public Object logAround(ProceedingJoinPoint pjp) throws Throwable {
        MethodSignature sig = (MethodSignature) pjp.getSignature();
        String className = sig.getDeclaringType().getSimpleName();
        String methodName = sig.getName();
        Object[] args = pjp.getArgs();

        logger.debug("Entering {}.{}() with args = {}", className, methodName, args);

        long start = System.currentTimeMillis();
        try {
            Object result = pjp.proceed();
            long duration = System.currentTimeMillis() - start;
            logger.debug("Exiting {}.{}(); returned = {}; took = {} ms", className, methodName, result, duration);
            return result;
        } catch (Throwable ex) {
            long duration = System.currentTimeMillis() - start;
            logger.error("Exception in {}.{}() after {} ms: {}", className, methodName, duration, ex.toString());
            throw ex;
        }
    }
}
