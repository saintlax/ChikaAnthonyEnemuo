package com.sbsc.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class InMemoryUsersConfig {

//    @Bean
//    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
//
//        return new InMemoryUserDetailsManager(
//                User.withUsername("admin")
//                        .password(encoder.encode("admin123"))
//                        .roles("ADMIN")
//                        .build(),
//
//                User.withUsername("user")
//                        .password(encoder.encode("password"))
//                        .roles("USER")
//                        .build()
//        );
//    }
@Bean
public InMemoryUserDetailsManager userDetailsService(PasswordEncoder encoder) {

    UserDetails admin = User.withUsername("admin")
            .password(encoder.encode("admin123"))
            .roles("ADMIN")
            .build();

    UserDetails user = User.withUsername("user")
            .password(encoder.encode("password"))
            .roles("USER")
            .build();

    return new InMemoryUserDetailsManager(admin, user);
}
}
