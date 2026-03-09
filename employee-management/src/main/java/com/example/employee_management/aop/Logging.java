package com.example.employee_management.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Logging {

    @Before("execution(* com.example.employee_management.service.EmployeeService.*(..))")
    public void logBeforeMethodExecution(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("Method " + methodName + " execution started");
    }

    @After("execution(* com.example.employee_management.service.EmployeeService.*(..))")
    public void logAfterMethodExecution(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("Method " + methodName + " execution completed");

    }

    @Around("execution(* com.example.employee_management.service.EmployeeService.*(..))")
    public Object logForTimeTaken(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long endTime = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();
        System.out.println("Method " + methodName + " execution time: " + (endTime - startTime) + " milliseconds");
        return result;
    }

    @Before("execution(* com.example.employee_management.controller.EmployeeController.*(..))")
    public void logMethodArgs(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        System.out.println("Method " + methodName + " called with arguments: ");
        for (Object arg : args) {
            System.out.println(arg);
        }
    }

}
