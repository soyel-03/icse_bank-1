package com.icsebank.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public final class AuthDtos {
  private AuthDtos() {}

  public record RegisterRequest(
      @NotBlank @Size(min = 2, max = 120) String fullName,
      @Size(max = 80) String displayName,
      @NotBlank @Email @Size(max = 160) String email,
      @NotBlank @Size(min = 8, max = 72) String password,
      @Size(max = 160) String schoolName,
      @Min(50) @Max(100) Integer targetBoardPercentage
  ) {}

  public record LoginRequest(
      @NotBlank @Email String email,
      @NotBlank String password
  ) {}

  public record VerifyEmailRequest(
      @NotBlank @Email String email,
      String otp,
      String token
  ) {}

  public record ResendVerificationRequest(@NotBlank @Email String email) {}

  public record UpdateProfileRequest(
      @NotBlank @Size(min = 2, max = 120) String fullName,
      @NotBlank @Size(min = 2, max = 80) String displayName,
      @Size(max = 160) String schoolName,
      @Min(50) @Max(100) int targetBoardPercentage,
      boolean gmailNotificationsEnabled,
      boolean leaderboardOptIn,
      boolean pseudonymousLeaderboard
  ) {}

  public record ChangePasswordRequest(
      @NotBlank String currentPassword,
      @NotBlank @Size(min = 8, max = 72) String newPassword
  ) {}

  public record UserProfileDto(
      Long id,
      String fullName,
      String displayName,
      String email,
      String role,
      boolean emailVerified,
      String schoolName,
      int targetBoardPercentage,
      boolean gmailNotificationsEnabled,
      boolean leaderboardOptIn,
      boolean pseudonymousLeaderboard,
      int streakDays,
      LocalDate lastActiveDate,
      LocalDateTime createdAt
  ) {}

  public record AuthResponse(
      String token,
      String tokenType,
      UserProfileDto user,
      String message,
      String devVerificationOtpPreview
  ) {}
}
