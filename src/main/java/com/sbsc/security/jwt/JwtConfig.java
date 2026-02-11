//package com.sbsc.security.jwt;
//
//import com.sbsc.security.jwt.JwtService;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class JwtConfig {
//
//    @Bean
//    public JwtService jwtService(
//            @Value("${security.jwt.secret}") String secret,
//            @Value("${security.jwt.expiry-ms}") long expiryMs) {
//        return new JwtService(secret, expiryMs);
//    }
//}