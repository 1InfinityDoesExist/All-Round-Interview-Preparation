package com.codivora.education.jwtauthentication.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;

/**
 * Issues and validates HS256-signed JWTs.
 *
 * <p>DEMO ONLY: the signing key below is a hardcoded, base64-encoded 256-bit constant so this
 * module compiles and runs standalone with zero external configuration. A real system must NEVER
 * hardcode a signing secret in source code -- it should be loaded at startup from a secrets manager
 * (AWS Secrets Manager, HashiCorp Vault, GCP Secret Manager, etc.) or an environment variable
 * injected by the deployment platform, and rotated periodically. Anyone who reads this key out of
 * the repo (or a compiled jar) can forge arbitrarily-valid tokens for any user -- see the README
 * "Key leakage is catastrophic" pitfall.
 */
@Service
public class JwtService {

  // 256 bits, generated once via `openssl rand -base64 32`. Demo-only, see class Javadoc above.
  private static final String DEMO_SECRET_BASE64 = "Pd7ENIm7Ktp51detE4DGXHU1ZImO19bqLfYpmgy/MwA=";

  private static final long EXPIRATION_MINUTES = 15;

  private final SecretKey signingKey =
      Keys.hmacShaKeyFor(Decoders.BASE64.decode(DEMO_SECRET_BASE64));

  public String generateToken(String username) {
    Instant now = Instant.now();
    return Jwts.builder()
        .subject(username)
        .issuedAt(Date.from(now))
        .expiration(Date.from(now.plus(EXPIRATION_MINUTES, ChronoUnit.MINUTES)))
        .signWith(signingKey)
        .compact();
  }

  /**
   * Parses and validates the token's signature and expiry. Throws {@link JwtException} (or a
   * subclass, e.g. {@code ExpiredJwtException}, {@code SignatureException}, {@code
   * MalformedJwtException}) if the token has been tampered with, is malformed, or has expired.
   */
  public Claims parseAndValidate(String token) {
    return Jwts.parser().verifyWith(signingKey).build().parseSignedClaims(token).getPayload();
  }

  public String extractUsername(String token) {
    return parseAndValidate(token).getSubject();
  }
}
