package com.ulch.recordrant.auth;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ulch.recordrant.security.jwt.JwtService;
import com.ulch.recordrant.user.User;
import com.ulch.recordrant.user.UserRepository;

@Service
public class AuthService {
  private final UserRepository users;
  private final PasswordEncoder encoder;
  private final JwtService jwt;

  public AuthService(UserRepository users, PasswordEncoder encoder, JwtService jwt) {
    this.users = users; this.encoder = encoder; this.jwt = jwt;
  }

  public AuthResponse register(RegisterRequest req) {
    if (users.findByEmail(req.email()).isPresent())
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
    if (users.findByUsername(req.username()).isPresent())
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already in use");

    var u = new User();
    u.setEmail(req.email());
    u.setUsername(req.username());
    u.setPasswordHash(encoder.encode(req.password()));
    users.save(u);

    String token = jwt.generate(u.getUsername());
    return new AuthResponse(token, u.getUsername());
  }

  public AuthResponse login(LoginRequest req) {
    var u = users.findByEmail(req.email())
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

    if (!encoder.matches(req.password(), u.getPasswordHash()))
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");

    String token = jwt.generate(u.getUsername());
    return new AuthResponse(token, u.getUsername());
  }
}
