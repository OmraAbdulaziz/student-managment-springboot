package com.example.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
@Aspect
public class AspctConfig {

    Logger logger = LoggerFactory.getLogger(getClass());

    /*
    @Before(value = "execution(* com.example.controller.*.*(..))")
    public void beforeAdvice(JoinPoint joinPoint) {
        logger.info("Request = " + object);
    }
     */

        /*
    @After(value = "execution(* com.example.controller.*.*(..)) && args(object)")
    public void beforeAdvice(JoinPoint joinPoint , Object object) {
        logger.info("Request = " + object);
    }
     */

//    @After(value = "execution(* com.example.controller.*.*(..)) && args(object)")
//    public void beforeAdvice(JoinPoint joinPoint , Object object) {
//        logger.info("Request = " + object);
//    }

//    @AfterReturning(value = "execution(* com.example.controller.*.*(..)) && args(object)"
//            , returning = "returningObject")
//    public void beforeAdvice(JoinPoint joinPoint , Object object , Object returningObject) {
//        logger.info("Request = " + returningObject);
//    }

    @Around(value = "execution(* com.example.controller.*.*(..)) && args(object)")
    public void aroundAdvice(ProceedingJoinPoint proceedingJoinPoint , Object object){
        logger.info("Request = " + object);

        Object returningObject = null;
    try {
        returningObject = proceedingJoinPoint.proceed();
    }catch (Throwable e){
        e.printStackTrace();
    }

    logger.info("Response = " + returningObject);
    }

}
