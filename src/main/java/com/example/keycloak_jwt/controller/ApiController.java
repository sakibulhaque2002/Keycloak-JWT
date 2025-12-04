package com.example.keycloak_jwt.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/admin")
    public String admin() {
        return "Admin stats — only admin";
    }

    @GetMapping("/reports")
    public String reports() {
        return "Reports list — accessible to manager and admin";
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal Jwt jwt) {
        String username = jwt.getClaimAsString("preferred_username");
        return "Profile endpoint — authenticated as: " + username;
    }
}

