package com.sbsc.security.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserDetails> users() {

        return List.of(
                User.withUsername("user")
                        .password("******")
                        .roles("USER")
                        .build(),

                User.withUsername("admin")
                        .password("******")
                        .roles("ADMIN")
                        .build()
        );
    }
}
