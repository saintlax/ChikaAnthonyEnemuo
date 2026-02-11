package com.sbsc.security.dto;

import java.util.List;

public record UserProfile(
        String username,
        List<String> roles
) {}