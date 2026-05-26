package com.example.b5.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SystemMonitorAspect {
    private static final Logger log = LoggerFactory.getLogger(SystemMonitorAspect.class);

    @Pointcut("within(com.example.b5.service..*) || within(com.rikkeistore.service..*)")
    public void serviceMethods() {}

    @AfterThrowing(pointcut = "serviceMethods()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        if ("true".equals(MDC.get("ERROR_LOGGED_FOR_REQUEST"))) {
            return; // Chi log loi duy nhat 1 lan cho moi chuoi
        }
        MDC.put("ERROR_LOGGED_FOR_REQUEST", "true");

        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String requestId = MDC.get("requestId");
        if (requestId == null) {
            requestId = "N/A";
        }

        // Theo yeu cau ding dang: [requestId] - [ClassName.methodName] - Error: [ErrorMessage]
        log.error("[{}] - [{}.{}] - Error: [{}]", requestId, className, methodName, ex.getMessage());
    }
}
