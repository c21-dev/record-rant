package com.ulch.recordrant.security.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtService {

  @Value("${app.jwt.secret}") private String secret;
  @Value("${app.jwt.expirationMinutes:60}") private long expirationMinutes;

  public String generate(String subject) {
    Instant now = Instant.now();
    return Jwts.builder()
      .setSubject(subject)
      .setIssuedAt(Date.from(now))
      .setExpiration(Date.from(now.plus(Duration.ofMinutes(expirationMinutes))))
      .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
      .compact();
  }

  public String subject(String token) {
    return Jwts.parserBuilder()
      .setSigningKey(secret.getBytes(StandardCharsets.UTF_8))
      .build()
      .parseClaimsJws(token)
      .getBody()
      .getSubject();
  }
}
