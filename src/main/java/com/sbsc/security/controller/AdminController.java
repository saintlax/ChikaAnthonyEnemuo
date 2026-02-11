//package com.sbsc.security.controller;
//
//import com.sbsc.security.service.AppUserService;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/admin")
//public class AdminController {
//
//    private final AppUserService userService;
//
//    public AdminController(AppUserService userService) {
//        this.userService = userService;
//    }
//
//    @GetMapping("/users")
//    @PreAuthorize("hasRole('ADMIN')")
//    public List<UserDetails> users() {
//
//        return userService.findAllUsers();
//    }
//}
