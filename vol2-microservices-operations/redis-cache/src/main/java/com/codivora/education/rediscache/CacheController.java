package com.codivora.education.rediscache;

import java.time.Duration;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CacheController {

  private final UserService userService;
  private final RateLimiterService rateLimiterService;

  public CacheController(UserService userService, RateLimiterService rateLimiterService) {
    this.userService = userService;
    this.rateLimiterService = rateLimiterService;
  }

  @GetMapping("/users/{id}")
  public User getUser(@PathVariable Long id) {
    return userService.getUserById(id); // first call = DB "miss", repeats = Redis cache hit
  }

  @GetMapping("/users/{id}/db-hits")
  public int dbHits(@PathVariable Long id) {
    return userService.databaseHitCount();
  }

  @DeleteMapping("/users/{id}/cache")
  public String evict(@PathVariable Long id) {
    userService.invalidate(id);
    return "Evicted cache entry for user " + id;
  }

  @GetMapping("/rate-limit/{clientId}")
  public String rateLimit(@PathVariable String clientId) {
    boolean allowed = rateLimiterService.isAllowed(clientId, 5, Duration.ofMinutes(1));
    return allowed ? "ALLOWED" : "RATE_LIMITED";
  }
}
