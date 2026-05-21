package com.btvn.ss7ex2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    private String currentUserRole = "VIP";

    @Before(("excution(* com.btvn.ss7ex2.service.ProductService.add*(..))"))
    public void verifyUser(JoinPoint joinPoint) {
        if ( "ADMIN".equals(currentUserRole) ) {
            throw new RuntimeException("Từ chối truy cập! Không thể gọi: "+ joinPoint.getSignature().getName());
        }
    }

}
