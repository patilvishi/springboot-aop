package com.example.aop.annotation;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Audit {
    /**
     * Short action description stored in audit log.
     */
    String value() default "";
}
