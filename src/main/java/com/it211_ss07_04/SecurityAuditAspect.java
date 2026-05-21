package com.it211_ss07_04;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAuditAspect {

    private static final Logger logger = LoggerFactory.getLogger(SecurityAuditAspect.class);

    @AfterThrowing(pointcut = "execution(* com.example.elearning.service..*(..))", throwing = "ex")
    public void logServiceException(JoinPoint joinPoint, Throwable ex) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        logger.error("[AUDIT LOG] Ngoại lệ xảy ra tại phương thức: {}", methodName);
        logger.error("[AUDIT LOG] Tham số đầu vào: {}", java.util.Arrays.toString(args));
        logger.error("[AUDIT LOG] Chi tiết lỗi hệ thống: ", ex);
    }
}
