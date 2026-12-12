package com.codivora.education.userservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

  @GetMapping("/api/users/{id}")
  public User getUserById(@PathVariable Long id) {
    return new User(id, "User-" + id, "user" + id + "@example.com");
  }
}
