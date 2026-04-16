package com.pit.oauth2.app.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SecureController {

    @GetMapping("/secure")
    public String securePage(Authentication authentication) {
        if (authentication instanceof UsernamePasswordAuthenticationToken) {
            System.out.println("UsernamePasswordAuthenticationToken");
        } else if (authentication instanceof OAuth2AuthenticationToken) {
            System.out.println("OAuth2AuthenticationToken");
        } else if (authentication instanceof JwtAuthenticationToken) {
            System.out.println("JwtAuthenticationToken");
        } else if (authentication instanceof AnonymousAuthenticationToken) {
            System.out.println("AnonymousAuthenticationToken");
        }
        return "secure.html";
    }
}
