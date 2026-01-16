package com.example.marks_service.aspect;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
@Aspect
@Component
public class TestAspect {
    @Before("execution(* com.example.marks_service..*(..))")
    public void test() {
        System.out.println("AOP INTERCEPTED");
    }
}
