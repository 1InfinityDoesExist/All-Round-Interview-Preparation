package com.codivora.education.sessionauthentication.controller;

import java.util.Map;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Protected endpoint. Reachable only with a valid, non-invalidated HttpSession -- Spring Security's
 * SecurityContextHolderFilter reloads the Authentication from that session on every request via the
 * SecurityContextRepository configured in SecurityConfig.
 */
@RestController
public class ProfileController {

  @GetMapping("/api/profile")
  public Map<String, String> profile() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    return Map.of("username", authentication.getName());
  }
}
