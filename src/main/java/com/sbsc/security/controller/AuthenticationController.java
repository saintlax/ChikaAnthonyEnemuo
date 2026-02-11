package com.sbsc.security.controller;

import com.sbsc.security.dto.LoginRequest;
import com.sbsc.security.dto.TokenResponse;
import com.sbsc.security.dto.UserProfile;
import com.sbsc.security.jwt.JwtService;
import com.sbsc.security.service.AppUserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final AppUserService userService;


    public AuthenticationController(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            AppUserService userService
    ) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userService = userService;
    }

    @PostMapping("/auth/login")
    public TokenResponse login(@RequestBody LoginRequest request) {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        UserDetails user = (UserDetails) authentication.getPrincipal();
        System.out.println(user);
        String token = jwtService.generateToken(user);
        System.out.println(token);
        return new TokenResponse(token);
    }
    /**
     * i did a role based access control here
     * **/
    @GetMapping("/admin/users")
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserDetails> users() {
        return userService.findAllUsers();
    }

    @GetMapping("/user/me")
    public UserProfile me(Authentication authentication) {

        List<String> roles = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        return new UserProfile(
                authentication.getName(),
                roles
        );
    }
}

