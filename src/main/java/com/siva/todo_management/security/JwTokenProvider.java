//package com.siva.todo_management.security;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.Authentication;
//import org.springframework.stereotype.Component;
//
//import java.util.Date;
//
//@Component
//public class JwTokenProvider {
//
//    @Value("${app.jwt-secret}")
//    private String jwtSecret;
//    @Value("${app.jwt-expiration-milliseconds}")
//    private long jwtExpirationMilliseconds;
//
//
//    //Create generate  token utility method
//
////   public String generateToken(Authentication authentication){
////        String username=authentication.getName();
////
////        Date currentDate=new Date();
////        Date expireDate=new Date(currentDate.getTime()+ jwtExpirationMilliseconds);
////    }
//
//}
