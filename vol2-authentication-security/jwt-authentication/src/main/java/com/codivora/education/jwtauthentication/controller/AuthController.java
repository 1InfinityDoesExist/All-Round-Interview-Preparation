package com.codivora.education.jwtauthentication.controller;

import com.codivora.education.jwtauthentication.dto.LoginRequest;
import com.codivora.education.jwtauthentication.dto.LoginResponse;
import com.codivora.education.jwtauthentication.service.DemoUserStore;
import com.codivora.education.jwtauthentication.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final DemoUserStore userStore;
  private final JwtService jwtService;

  public AuthController(DemoUserStore userStore, JwtService jwtService) {
    this.userStore = userStore;
    this.jwtService = jwtService;
  }

  /**
   * Issues a signed JWT (subject=username, issuedAt, exp ~15 minutes) if the credentials match the
   * demo user store. Once issued, this token remains valid for its full 15-minute lifetime purely
   * on the strength of its signature -- see the README's "Revocation" section for the implication
   * of that at logout time.
   */
  @PostMapping("/login")
  public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
    if (!userStore.isValidCredentials(request.username(), request.password())) {
      return ResponseEntity.status(401).build();
    }
    String token = jwtService.generateToken(request.username());
    return ResponseEntity.ok(new LoginResponse(token));
  }
}
