package com.codivora.education.structuredlogging.controller;

import com.codivora.education.structuredlogging.dto.CreateUserRequest;
import com.codivora.education.structuredlogging.dto.UserResponse;
import com.codivora.education.structuredlogging.service.UserLookupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserLookupController {
  private final UserLookupService userLookupService;

  public UserLookupController(UserLookupService userLookupService) {
    this.userLookupService = userLookupService;
  }

  // Triggers an INFO line, then either a WARN + 404 (unknown id) or a DEBUG line (known id).
  @GetMapping("/{id}")
  public UserResponse find(@PathVariable long id) {
    return new UserResponse(id, userLookupService.findUser(id));
  }

  // Triggers an INFO line on success, or an ERROR line (with stack trace) + 409 on a duplicate id.
  @PostMapping
  public ResponseEntity<UserResponse> create(@RequestBody CreateUserRequest request) {
    String name = userLookupService.createUser(request.id(), request.name());
    return ResponseEntity.status(HttpStatus.CREATED).body(new UserResponse(request.id(), name));
  }
}
