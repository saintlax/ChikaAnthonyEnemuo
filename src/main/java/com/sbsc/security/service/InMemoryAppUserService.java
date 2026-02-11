package com.sbsc.security.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Service;

import java.util.List;
/**
 * This class implements the `AppUserService` interface using Spring's InMemoryUserDetailsManager.
 * It provides a way to retrieve a list of users managed by the in-memory user store.
 * This is just for testing for this assessment
 */
@Service
public class InMemoryAppUserService implements AppUserService {

    private final InMemoryUserDetailsManager manager;

    public InMemoryAppUserService(InMemoryUserDetailsManager manager) {
        this.manager = manager;
    }

    @Override
    public List<UserDetails> findAllUsers() {
        return List.of(
                manager.loadUserByUsername("admin"),
                manager.loadUserByUsername("user")
        );
    }
}
