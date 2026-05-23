package com.example.demo.aspect;

import java.util.concurrent.Semaphore;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class GlobalConcurrencyLimitAspect {

    private static final int MAX_CONCURRENT_REQUESTS = 10;

    private final Semaphore semaphore;

    public GlobalConcurrencyLimitAspect() {
        this.semaphore = new Semaphore(MAX_CONCURRENT_REQUESTS);
    }

    @Around("execution(* com.example.demo.controller..*(..))")
    public Object limitConcurrentRequests(ProceedingJoinPoint joinPoint) throws Throwable {
        semaphore.acquire();

        try {
            return joinPoint.proceed();
        } finally {
            semaphore.release();
        }
    }
}
