package com.codivora.education.sessionauthentication.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Traditional, stateful, server-side session configuration. SessionCreationPolicy.IF_REQUIRED
 * (Spring Security's default -- spelled out explicitly here for clarity) lets the container create
 * an HttpSession the first time something needs to store state in it, which happens the moment
 * {@code AuthController#login} saves an authenticated SecurityContext into it. The session ID is
 * handed back to the client as a JSESSIONID cookie by the servlet container.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

  /**
   * Demo credentials: alice/alice123, bob/bob123, carol/carol123 -- same accounts as the sibling
   * jwt-authentication module, so the two are directly comparable with the same login call.
   */
  @Bean
  public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
    UserDetails alice =
        User.withUsername("alice")
            .password(passwordEncoder.encode("alice123"))
            .roles("USER")
            .build();
    UserDetails bob =
        User.withUsername("bob").password(passwordEncoder.encode("bob123")).roles("USER").build();
    UserDetails carol =
        User.withUsername("carol")
            .password(passwordEncoder.encode("carol123"))
            .roles("USER")
            .build();
    return new InMemoryUserDetailsManager(alice, bob, carol);
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)
      throws Exception {
    return configuration.getAuthenticationManager();
  }

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        // This demo is driven entirely by curl, not a browser rendering forms, so CSRF
        // protection is switched off purely to keep the curl sequence simple. A REAL
        // session-cookie web app must NOT do this -- keep CSRF protection on (Spring
        // Security enables it by default) and issue CSRF tokens to your forms/SPA, since
        // the browser attaches the session cookie automatically to every request,
        // including ones a malicious third-party site could trigger.
        .csrf(csrf -> csrf.disable())
        .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
        .authorizeHttpRequests(
            auth -> auth.requestMatchers("/auth/login").permitAll().anyRequest().authenticated());

    return http.build();
  }
}
