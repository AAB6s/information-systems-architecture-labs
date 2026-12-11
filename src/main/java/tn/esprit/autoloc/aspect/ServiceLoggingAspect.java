package tn.esprit.autoloc.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class ServiceLoggingAspect {
    @Pointcut("execution(public * tn.esprit.autoloc.service..*(..))")
    public void methodesService() {
    }

    @Before("methodesService()")
    public void avant(JoinPoint appel) {
        log.info("[AOP BEFORE] {}", appel.getSignature().toShortString());
    }

    @Around("methodesService()")
    public Object mesurer(ProceedingJoinPoint appel) throws Throwable {
        long debut = System.nanoTime();
        try {
            return appel.proceed();
        } finally {
            log.info("[AOP AROUND] {} duree={} ms", appel.getSignature().toShortString(),
                    (System.nanoTime() - debut) / 1_000_000);
        }
    }

    @AfterReturning("methodesService()")
    public void succes(JoinPoint appel) {
        log.info("[AOP AFTER_RETURNING] {}", appel.getSignature().toShortString());
    }

    @AfterThrowing(pointcut = "methodesService()", throwing = "erreur")
    public void echec(JoinPoint appel, Throwable erreur) {
        log.warn("[AOP AFTER_THROWING] {} exception={}", appel.getSignature().toShortString(),
                erreur.getClass().getSimpleName());
    }

    @After("methodesService()")
    public void apres(JoinPoint appel) {
        log.info("[AOP AFTER] {}", appel.getSignature().toShortString());
    }
}
