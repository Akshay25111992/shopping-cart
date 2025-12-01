package com.shopping.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
@Slf4j
public class ServiceLoggingAspect {

    @Pointcut("execution(* com.shopping.service.impl..*(..))")
    public void serviceImplMethods() {
    }

    @Around("serviceImplMethods()")
    public Object logServiceCalls(ProceedingJoinPoint pjp) throws Throwable {
        String className = pjp.getTarget().getClass().getSimpleName();
        String methodName = pjp.getSignature().getName();
        Object[] args = pjp.getArgs();

        long start = System.currentTimeMillis();

        try {
            log.info("Entering [{}#{}] with args: {}", className, methodName, Arrays.toString(args));

            Object result = pjp.proceed();

            long duration = System.currentTimeMillis() - start;

            log.info("Completed [{}#{}] in {} ms with result: {}",
                    className, methodName, duration, result);

            return result;

        } catch (Exception e) {
            long duration = System.currentTimeMillis() - start;

            log.error("Exception in [{}#{}] after {} ms: {}",
                    className, methodName, duration, e.getMessage(), e);

            throw e;
        }
    }
}
