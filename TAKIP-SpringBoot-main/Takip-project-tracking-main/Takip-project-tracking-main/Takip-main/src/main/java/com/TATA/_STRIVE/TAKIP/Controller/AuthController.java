package com.TATA._STRIVE.TAKIP.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @GetMapping("/auth/login")
    public String login(Authentication authentication) {
        // authentication object is populated by Spring Security
        return authentication.getAuthorities().toString();
        // Example: [ROLE_CEO], [ROLE_MANAGER], etc.
    }
}
