package com.codivora.education.jwtauthentication.controller;

import java.util.Map;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Protected endpoint. Reachable only if {@code JwtAuthenticationFilter} already validated a bearer
 * token and populated the SecurityContext for this request -- otherwise SecurityConfig's
 * authorizeHttpRequests() rule rejects it (401/403) before this controller is ever invoked.
 */
@RestController
public class ProfileController {

  @GetMapping("/api/profile")
  public Map<String, String> profile() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    return Map.of("username", authentication.getName());
  }
}
