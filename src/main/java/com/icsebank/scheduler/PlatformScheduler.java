package com.icsebank.scheduler;

import com.icsebank.entity.User;
import com.icsebank.repository.UserRepository;
import com.icsebank.service.EmailService;
import java.time.LocalDateTime;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class PlatformScheduler {

  private static final Logger log = LoggerFactory.getLogger(PlatformScheduler.class);

  private final UserRepository userRepository;
  private final EmailService emailService;

  public PlatformScheduler(UserRepository userRepository, EmailService emailService) {
    this.userRepository = userRepository;
    this.emailService = emailService;
  }

  /**
   * Weekly assessment reminder job every Saturday at 08:30 AM IST.
   */
  @Scheduled(cron = "0 30 8 ? * SAT", zone = "Asia/Kolkata")
  @Transactional
  public void sendWeeklyAssessmentReminders() {
    List<User> subscribers = userRepository.findAll().stream()
        .filter(u -> u.isEmailVerified() && u.isGmailNotificationsEnabled())
        .toList();
    for (User student : subscribers) {
      emailService.sendStudyReminder(
          student,
          "Weekly ICSE 2027 Assessment Reminder",
          "Hello " + student.getFullName() + ",\n\n"
              + "Your weekly timed ICSE 2027 assessment window is open on ICSE BANK. "
              + "Complete your 30-mark evaluation and receive your updated PDF marksheet!"
      );
    }
    log.info("Weekly assessment reminder task executed for {} verified students", subscribers.size());
  }

  /**
   * Daily cleanup of expired verification tokens at 02:00 AM IST.
   */
  @Scheduled(cron = "0 0 2 * * ?", zone = "Asia/Kolkata")
  @Transactional
  public void clearExpiredVerificationTokens() {
    List<User> expired = userRepository.findByEmailVerifiedFalseAndVerificationExpiresAtBefore(LocalDateTime.now());
    for (User u : expired) {
      u.setVerificationOtp(null);
      u.setVerificationToken(null);
    }
    userRepository.saveAll(expired);
    if (!expired.isEmpty()) {
      log.info("Cleared {} expired verification tokens", expired.size());
    }
  }
}
