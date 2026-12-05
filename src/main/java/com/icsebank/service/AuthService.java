package com.icsebank.service;

import com.icsebank.dto.AuthDtos.*;
import com.icsebank.entity.Role;
import com.icsebank.entity.User;
import com.icsebank.exception.ApiException;
import com.icsebank.exception.ResourceNotFoundException;
import com.icsebank.mapper.AcademicMapper;
import com.icsebank.repository.UserRepository;
import com.icsebank.security.JwtService;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;
  private final EmailService emailService;
  private final AcademicMapper mapper;
  private final boolean mailEnabled;
  private final SecureRandom random = new SecureRandom();

  public AuthService(
      UserRepository userRepository,
      PasswordEncoder passwordEncoder,
      AuthenticationManager authenticationManager,
      JwtService jwtService,
      EmailService emailService,
      AcademicMapper mapper,
      @Value("${app.mail.enabled:false}") boolean mailEnabled) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
    this.emailService = emailService;
    this.mapper = mapper;
    this.mailEnabled = mailEnabled;
  }

  @Transactional
  public AuthResponse register(RegisterRequest req) {
    if (userRepository.existsByEmailIgnoreCase(req.email().trim())) {
      throw new ApiException(HttpStatus.CONFLICT, "An account with this email already exists.");
    }

    User user = new User();
    user.setFullName(req.fullName().trim());
    String chosenDisplay = (req.displayName() != null && !req.displayName().isBlank())
        ? req.displayName().trim()
        : req.fullName().trim().split("\\s+")[0];
    user.setDisplayName(chosenDisplay);
    user.setEmail(req.email().trim().toLowerCase());
    user.setPasswordHash(passwordEncoder.encode(req.password()));
    user.setRole(Role.STUDENT);
    user.setSchoolName(req.schoolName() != null ? req.schoolName().trim() : "ICSE Class 10 School");
    user.setTargetBoardPercentage(req.targetBoardPercentage() != null ? req.targetBoardPercentage() : 95);
    user.setEmailVerified(false);
    issueVerificationCredentials(user);

    User saved = userRepository.save(user);
    emailService.sendVerificationEmail(saved);

    String jwt = jwtService.generateToken(saved.getEmail(), saved.getRole().name(), saved.getId());
    String previewOtp = mailEnabled ? null : saved.getVerificationOtp();

    return new AuthResponse(
        jwt,
        "Bearer",
        mapper.toUserProfile(saved),
        "Registration successful. Please verify your email using the 6-digit code.",
        previewOtp
    );
  }

  @Transactional
  public AuthResponse login(LoginRequest req) {
    String normalizedEmail = req.email().trim().toLowerCase();
    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(normalizedEmail, req.password())
    );

    User user = userRepository.findByEmailIgnoreCase(normalizedEmail)
        .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

    updateStreak(user);
    User saved = userRepository.save(user);
    String jwt = jwtService.generateToken(saved.getEmail(), saved.getRole().name(), saved.getId());

    return new AuthResponse(
        jwt,
        "Bearer",
        mapper.toUserProfile(saved),
        "Signed in successfully.",
        null
    );
  }

  @Transactional
  public UserProfileDto verifyEmail(VerifyEmailRequest req) {
    User user = null;
    if (req.token() != null && !req.token().isBlank()) {
      user = userRepository.findByVerificationToken(req.token().trim()).orElse(null);
    }
    if (user == null) {
      user = userRepository.findByEmailIgnoreCase(req.email().trim())
          .orElseThrow(() -> new ResourceNotFoundException("No account found for this email"));
    }

    if (user.isEmailVerified()) {
      return mapper.toUserProfile(user);
    }

    if (user.getVerificationExpiresAt() != null && user.getVerificationExpiresAt().isBefore(LocalDateTime.now())) {
      throw new ApiException(HttpStatus.BAD_REQUEST, "Verification code has expired. Please request a new code.");
    }

    boolean tokenMatch = req.token() != null && !req.token().isBlank() && req.token().trim().equals(user.getVerificationToken());
    boolean otpMatch = req.otp() != null && !req.otp().isBlank() && req.otp().trim().equals(user.getVerificationOtp());

    if (!tokenMatch && !otpMatch) {
      throw new ApiException(HttpStatus.BAD_REQUEST, "Invalid verification code or token.");
    }

    user.setEmailVerified(true);
    user.setVerificationOtp(null);
    user.setVerificationToken(null);
    user.setVerificationExpiresAt(null);
    return mapper.toUserProfile(userRepository.save(user));
  }

  @Transactional
  public AuthResponse resendVerification(ResendVerificationRequest req) {
    User user = userRepository.findByEmailIgnoreCase(req.email().trim())
        .orElseThrow(() -> new ResourceNotFoundException("No account found for this email"));

    if (user.isEmailVerified()) {
      return new AuthResponse(null, "Bearer", mapper.toUserProfile(user), "Email is already verified.", null);
    }

    issueVerificationCredentials(user);
    User saved = userRepository.save(user);
    emailService.sendVerificationEmail(saved);

    return new AuthResponse(
        null,
        "Bearer",
        mapper.toUserProfile(saved),
        "A new 6-digit verification code has been sent.",
        mailEnabled ? null : saved.getVerificationOtp()
    );
  }

  @Transactional(readOnly = true)
  public UserProfileDto getProfile(String email) {
    return mapper.toUserProfile(requireUserByEmail(email));
  }

  @Transactional
  public UserProfileDto updateProfile(String email, UpdateProfileRequest req) {
    User user = requireUserByEmail(email);
    user.setFullName(req.fullName().trim());
    user.setDisplayName(req.displayName().trim());
    user.setSchoolName(req.schoolName() != null ? req.schoolName().trim() : null);
    user.setTargetBoardPercentage(req.targetBoardPercentage());
    user.setGmailNotificationsEnabled(req.gmailNotificationsEnabled());
    user.setLeaderboardOptIn(req.leaderboardOptIn());
    user.setPseudonymousLeaderboard(req.pseudonymousLeaderboard());
    return mapper.toUserProfile(userRepository.save(user));
  }

  @Transactional
  public void changePassword(String email, ChangePasswordRequest req) {
    User user = requireUserByEmail(email);
    if (!passwordEncoder.matches(req.currentPassword(), user.getPasswordHash())) {
      throw new ApiException(HttpStatus.BAD_REQUEST, "Current password is incorrect.");
    }
    user.setPasswordHash(passwordEncoder.encode(req.newPassword()));
    userRepository.save(user);
  }

  public User requireUserByEmail(String email) {
    return userRepository.findByEmailIgnoreCase(email)
        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
  }

  private void issueVerificationCredentials(User user) {
    int code = 100000 + random.nextInt(900000);
    user.setVerificationOtp(String.valueOf(code));
    user.setVerificationToken(UUID.randomUUID().toString());
    user.setVerificationExpiresAt(LocalDateTime.now().plusHours(24));
  }

  private void updateStreak(User user) {
    LocalDate today = LocalDate.now();
    LocalDate last = user.getLastActiveDate();
    if (last == null) {
      user.setStreakDays(1);
    } else if (last.equals(today.minusDays(1))) {
      user.setStreakDays(user.getStreakDays() + 1);
    } else if (last.isBefore(today.minusDays(1))) {
      user.setStreakDays(1);
    }
    user.setLastActiveDate(today);
  }
}
