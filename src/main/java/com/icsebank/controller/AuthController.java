package com.icsebank.controller;

import com.icsebank.dto.AuthDtos.*;
import com.icsebank.service.AuthService;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/register")
  public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
  }

  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
    return ResponseEntity.ok(authService.login(request));
  }

  @PostMapping("/verify-email")
  public ResponseEntity<UserProfileDto> verifyEmail(@Valid @RequestBody VerifyEmailRequest request) {
    return ResponseEntity.ok(authService.verifyEmail(request));
  }

  @PostMapping("/resend-verification")
  public ResponseEntity<AuthResponse> resendVerification(@Valid @RequestBody ResendVerificationRequest request) {
    return ResponseEntity.ok(authService.resendVerification(request));
  }

  @GetMapping("/me")
  public ResponseEntity<UserProfileDto> me(Authentication authentication) {
    return ResponseEntity.ok(authService.getProfile(authentication.getName()));
  }

  @PutMapping("/profile")
  public ResponseEntity<UserProfileDto> updateProfile(
      Authentication authentication,
      @Valid @RequestBody UpdateProfileRequest request) {
    return ResponseEntity.ok(authService.updateProfile(authentication.getName(), request));
  }

  @PostMapping("/change-password")
  public ResponseEntity<Map<String, String>> changePassword(
      Authentication authentication,
      @Valid @RequestBody ChangePasswordRequest request) {
    authService.changePassword(authentication.getName(), request);
    return ResponseEntity.ok(Map.of("message", "Password updated successfully."));
  }
}
