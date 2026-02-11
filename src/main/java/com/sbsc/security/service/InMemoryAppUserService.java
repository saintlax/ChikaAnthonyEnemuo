package com.sbsc.security.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Service;

import java.util.List;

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
