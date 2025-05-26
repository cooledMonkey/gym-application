package com.example.course_work.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Arrays;

@Component
@Aspect
@Slf4j
public class LoggingAspect {
    @Pointcut("execution(public * com.example.course_work.controller.*.*(..))")
    public void controllerLog(){}

    @Pointcut("execution(public * com.example.course_work.service.*.*(..))")
    public void serviceLog(){}

    @Pointcut("execution(* com.example.course_work.exception.GlobalExceptionHandler.*(..))")
    public void exceptionLog(){}

    @Before("controllerLog()")
    public void doBeforeController(JoinPoint jp){
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = null;
        if(attributes != null){
            request = attributes.getRequest();
        }
        if(request != null){
            log.info("New request - IP: {}, URL {}, HTTP method: {}, controller method: {}.{}", request.getRemoteAddr(),
                    request.getRequestURL().toString(), request.getMethod(), jp.getSignature().getDeclaringTypeName(),
                    jp.getSignature().getName());
        }
    }

    @Before("exceptionLog()")
    public void doBeforeException(JoinPoint joinPoint){
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        log.error("An error occurred: {}", Arrays.toString(args));
    }
}
