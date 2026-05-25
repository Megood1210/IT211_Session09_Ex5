package com.bai5.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {
    @AfterThrowing(
            pointcut = "execution(* com.bai5.service.OrderService.*(..))", throwing = "ex"
    )
    public void monitorFailure(JoinPoint joinPoint, Exception ex) {
        try {
            String requestId = UUID.randomUUID().toString();

            MDC.put("requestId", requestId);

            log.error("System failure at {}.{}() - {}", joinPoint.getTarget().getClass().getSimpleName(),
                    joinPoint.getSignature().getName(), ex.getMessage(), ex);

        } finally {
            MDC.clear();
        }
    }
}