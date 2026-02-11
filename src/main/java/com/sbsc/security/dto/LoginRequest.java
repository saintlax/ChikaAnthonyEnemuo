package com.sbsc.security.dto;

public record LoginRequest(
        String username,
        String password
) {}