package com.sbsc.security.service;

import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public interface AppUserService {
    List<UserDetails> findAllUsers();
}
