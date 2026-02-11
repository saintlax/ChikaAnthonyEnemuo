package com.sbsc.security.dto;

/**
 * I chose the POJO as the old man that i am..lol
 * */
public class TokenResponse  {
    String accessToken;
    public TokenResponse(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
}