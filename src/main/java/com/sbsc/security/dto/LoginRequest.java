package com.sbsc.security.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * Lombok for brevity. However, using "record" from java 17+ makes life easier
 * */
@Getter
@Setter
public class LoginRequest   {
    private String username;
    private String password;
}