package com.codivora.education.jwtauthentication.service;

import java.util.Map;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * A hardcoded, in-memory user store standing in for a real user database. Three demo accounts.
 * Passwords are still BCrypt-hashed (never compared as plaintext) even though the store itself is a
 * toy -- that habit is the part worth keeping when you swap this for a real repository-backed
 * store.
 *
 * <p>Demo credentials: alice/alice123, bob/bob123, carol/carol123.
 */
@Component
public class DemoUserStore {

  private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  private final Map<String, String> usernameToPasswordHash =
      Map.of(
          "alice", passwordEncoder.encode("alice123"),
          "bob", passwordEncoder.encode("bob123"),
          "carol", passwordEncoder.encode("carol123"));

  public boolean isValidCredentials(String username, String rawPassword) {
    String hash = usernameToPasswordHash.get(username);
    return hash != null && passwordEncoder.matches(rawPassword, hash);
  }
}
