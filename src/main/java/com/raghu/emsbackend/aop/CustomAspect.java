package com.raghu.emsbackend.aop;

import com.raghu.emsbackend.customannotations.MyCustomAnnotation;
import com.raghu.emsbackend.dto.EmployeeDto;
import jdk.jshell.MethodSnippet;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.List;

@Component
@Aspect
public class CustomAspect {

    @SuppressWarnings("unchecked")
    @Around("@annotation(com.raghu.emsbackend.customannotations.MyCustomAnnotation)")
    public Object aroundAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("aroundAdvice");
        Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();
        if(method.isAnnotationPresent(MyCustomAnnotation.class))
        {
            MyCustomAnnotation annotation = method.getAnnotation(MyCustomAnnotation.class);
            System.out.println("Annotation Name : " + annotation.name());
        }
        List<EmployeeDto> employees = (List<EmployeeDto>) joinPoint.proceed();
        System.out.println("do something after actual method invocation");
        return employees;
    }
}
