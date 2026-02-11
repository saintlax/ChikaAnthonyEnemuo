package com.sbsc.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

/**
 * This class configures an in-memory user database using Spring's InMemoryUserDetailsManager.
 * It provides a simple way to manage users for this assessment purposes without relying on a persistent database.
 * The configuration creates two in-memory users: "admin" with the password "admin123" and role "ADMIN",
 * and "user" with the password "password" and role "USER".  The `PasswordEncoder` is used to securely hash passwords.
 */
@Configuration
public class InMemoryUsersConfig {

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
