package com.codivora.education.sessionauthentication.controller;

import com.codivora.education.sessionauthentication.dto.LoginRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final AuthenticationManager authenticationManager;
  private final SecurityContextRepository securityContextRepository =
      new HttpSessionSecurityContextRepository();

  public AuthController(AuthenticationManager authenticationManager) {
    this.authenticationManager = authenticationManager;
  }

  /**
   * Authenticates the credentials, then EXPLICITLY persists the resulting SecurityContext into the
   * HttpSession via the SecurityContextRepository.
   *
   * <p>This explicit save is required under Spring Security 6.x: the modern {@code
   * SecurityContextHolderFilter} only LOADS the context from the session at the start of a request
   * -- unlike the older (pre-5.7) {@code SecurityContextPersistenceFilter}, it does not auto-save
   * anything back at the end. Skip this line and login looks like it "succeeds" (you get a 200 back
   * and a Set-Cookie header still appears because the servlet container opens a session), but the
   * very next request comes back anonymous because nothing was ever written into that session -- a
   * common Spring Security 6.x migration pitfall.
   */
  @PostMapping("/login")
  public ResponseEntity<Map<String, String>> login(
      @RequestBody LoginRequest request,
      HttpServletRequest httpRequest,
      HttpServletResponse httpResponse) {
    try {
      Authentication authenticationRequest =
          new UsernamePasswordAuthenticationToken(request.username(), request.password());
      Authentication authenticationResult =
          authenticationManager.authenticate(authenticationRequest);

      SecurityContext context = SecurityContextHolder.createEmptyContext();
      context.setAuthentication(authenticationResult);
      SecurityContextHolder.setContext(context);
      securityContextRepository.saveContext(context, httpRequest, httpResponse);

      return ResponseEntity.ok(
          Map.of("username", authenticationResult.getName(), "status", "logged in"));
    } catch (BadCredentialsException ex) {
      return ResponseEntity.status(401).build();
    }
  }

  /**
   * Invalidates the HttpSession server-side -- immediately and for real. Unlike the
   * jwt-authentication module's tokens (which stay valid until their exp claim passes, no matter
   * what the client does), any request that arrives after this call with the same JSESSIONID cookie
   * is treated as anonymous, because the session record it referenced no longer exists on the
   * server. This is the concrete revocation advantage sessions have over stateless JWTs -- see both
   * modules' READMEs.
   */
  @PostMapping("/logout")
  public ResponseEntity<Void> logout(HttpServletRequest request) {
    HttpSession session = request.getSession(false);
    if (session != null) {
      session.invalidate();
    }
    SecurityContextHolder.clearContext();
    return ResponseEntity.ok().build();
  }
}
