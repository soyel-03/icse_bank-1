package com.icsebank.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "full_name", nullable = false, length = 120)
  private String fullName;

  @Column(name = "display_name", nullable = false, length = 80)
  private String displayName;

  @Column(nullable = false, unique = true, length = 160)
  private String email;

  @Column(name = "password_hash", nullable = false)
  private String passwordHash;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 30)
  private Role role = Role.STUDENT;

  @Column(name = "email_verified", nullable = false)
  private boolean emailVerified = false;

  @Column(name = "verification_token", length = 120)
  private String verificationToken;

  @Column(name = "verification_otp", length = 12)
  private String verificationOtp;

  @Column(name = "verification_expires_at")
  private LocalDateTime verificationExpiresAt;

  @Column(name = "school_name", length = 160)
  private String schoolName;

  @Column(name = "target_board_percentage", nullable = false)
  private int targetBoardPercentage = 95;

  @Column(name = "gmail_notifications_enabled", nullable = false)
  private boolean gmailNotificationsEnabled = true;

  @Column(name = "leaderboard_opt_in", nullable = false)
  private boolean leaderboardOptIn = true;

  @Column(name = "pseudonymous_leaderboard", nullable = false)
  private boolean pseudonymousLeaderboard = false;

  @Column(name = "streak_days", nullable = false)
  private int streakDays = 1;

  @Column(name = "last_active_date")
  private LocalDate lastActiveDate;

  @Column(name = "created_at", nullable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;

  @PrePersist
  void onCreate() {
    LocalDateTime now = LocalDateTime.now();
    if (createdAt == null) createdAt = now;
    if (updatedAt == null) updatedAt = now;
    if (lastActiveDate == null) lastActiveDate = LocalDate.now();
  }

  @PreUpdate
  void onUpdate() {
    updatedAt = LocalDateTime.now();
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getFullName() { return fullName; }
  public void setFullName(String fullName) { this.fullName = fullName; }
  public String getDisplayName() { return displayName; }
  public void setDisplayName(String displayName) { this.displayName = displayName; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getPasswordHash() { return passwordHash; }
  public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
  public Role getRole() { return role; }
  public void setRole(Role role) { this.role = role; }
  public boolean isEmailVerified() { return emailVerified; }
  public void setEmailVerified(boolean emailVerified) { this.emailVerified = emailVerified; }
  public String getVerificationToken() { return verificationToken; }
  public void setVerificationToken(String verificationToken) { this.verificationToken = verificationToken; }
  public String getVerificationOtp() { return verificationOtp; }
  public void setVerificationOtp(String verificationOtp) { this.verificationOtp = verificationOtp; }
  public LocalDateTime getVerificationExpiresAt() { return verificationExpiresAt; }
  public void setVerificationExpiresAt(LocalDateTime verificationExpiresAt) { this.verificationExpiresAt = verificationExpiresAt; }
  public String getSchoolName() { return schoolName; }
  public void setSchoolName(String schoolName) { this.schoolName = schoolName; }
  public int getTargetBoardPercentage() { return targetBoardPercentage; }
  public void setTargetBoardPercentage(int targetBoardPercentage) { this.targetBoardPercentage = targetBoardPercentage; }
  public boolean isGmailNotificationsEnabled() { return gmailNotificationsEnabled; }
  public void setGmailNotificationsEnabled(boolean gmailNotificationsEnabled) { this.gmailNotificationsEnabled = gmailNotificationsEnabled; }
  public boolean isLeaderboardOptIn() { return leaderboardOptIn; }
  public void setLeaderboardOptIn(boolean leaderboardOptIn) { this.leaderboardOptIn = leaderboardOptIn; }
  public boolean isPseudonymousLeaderboard() { return pseudonymousLeaderboard; }
  public void setPseudonymousLeaderboard(boolean pseudonymousLeaderboard) { this.pseudonymousLeaderboard = pseudonymousLeaderboard; }
  public int getStreakDays() { return streakDays; }
  public void setStreakDays(int streakDays) { this.streakDays = streakDays; }
  public LocalDate getLastActiveDate() { return lastActiveDate; }
  public void setLastActiveDate(LocalDate lastActiveDate) { this.lastActiveDate = lastActiveDate; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public LocalDateTime getUpdatedAt() { return updatedAt; }
}
