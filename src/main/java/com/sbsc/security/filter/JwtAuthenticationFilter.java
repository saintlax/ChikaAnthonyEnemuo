package com.sbsc.security.filter;

import com.sbsc.security.jwt.JwtService;
import com.sbsc.security.utils.SecurityUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
/**
 * This class implements a Spring Security filter that authenticates requests using JWT (JSON Web Token) tokens.
 * It extracts the token from the request headers and, if present, validates it using a provided JWT service.
 * Upon successful validation, the filter sets the authentication context in Spring Security's SecurityContextHolder.
 * This allows subsequent filters and controllers to access the authenticated user information.
 */

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String token = SecurityUtils.extractToken(request);
        System.out.println("token: " + token);
        if (token != null) {
            Authentication auth = SecurityUtils.toAuthentication(jwtService, token);
            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        filterChain.doFilter(request, response);
    }
}

