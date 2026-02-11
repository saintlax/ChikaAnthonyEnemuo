package com.sbsc.security.config;

import com.sbsc.security.filter.JwtAuthenticationFilter;
import com.sbsc.security.filter.SecurityLoggingFilter;
import com.sbsc.security.jwt.JwtService;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(SecurityProperties.class)
public class SecurityAutoConfiguration {

    @Bean
    JwtService jwtService(SecurityProperties props) {
        return new JwtService(props.getSecret(), props.getExpiryMs());
    }

    @Bean
    JwtAuthenticationFilter jwtAuthenticationFilter(JwtService jwtService) {
        return new JwtAuthenticationFilter(jwtService);
    }

    @Bean
    SecurityLoggingFilter securityLoggingFilter() {
        return new SecurityLoggingFilter();
    }
}
