package com.icsebank.service;

import com.icsebank.entity.EmailDeliveryLog;
import com.icsebank.entity.ExamAttempt;
import com.icsebank.entity.User;
import com.icsebank.repository.EmailDeliveryLogRepository;
import jakarta.mail.internet.MimeMessage;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmailService {

  private static final Logger log = LoggerFactory.getLogger(EmailService.class);

  private final Optional<JavaMailSender> mailSender;
  private final EmailDeliveryLogRepository emailLogRepository;
  private final boolean mailEnabled;
  private final String fromAddress;
  private final String baseUrl;

  public EmailService(
      Optional<JavaMailSender> mailSender,
      EmailDeliveryLogRepository emailLogRepository,
      @Value("${app.mail.enabled:false}") boolean mailEnabled,
      @Value("${app.mail.from:ICSE BANK 2027 <no-reply@icsebank.edu>}") String fromAddress,
      @Value("${app.base-url:http://localhost:8080}") String baseUrl) {
    this.mailSender = mailSender;
    this.emailLogRepository = emailLogRepository;
    this.mailEnabled = mailEnabled;
    this.fromAddress = fromAddress;
    this.baseUrl = baseUrl;
  }

  @Transactional
  public void sendVerificationEmail(User user) {
    String subject = "Verify your ICSE BANK 2027 account";
    String verifyUrl = baseUrl + "/verify-email?email=" + user.getEmail() + "&token=" + user.getVerificationToken();
    String body = "Hello " + user.getFullName() + ",\n\n"
        + "Welcome to ICSE BANK 2027 — Learn Smart. Practise Hard. Achieve More.\n"
        + "Your 6-digit verification code is: " + user.getVerificationOtp() + "\n"
        + "Or open this verification link: " + verifyUrl + "\n\n"
        + "This code expires in 24 hours.";

    dispatchEmail(user, user.getEmail(), "VERIFICATION", subject, body, null, null);
  }

  @Transactional
  public EmailDeliveryLog sendExamMarksheetEmail(User user, ExamAttempt attempt, byte[] pdfBytes) {
    String subject = "ICSE BANK 2027 Marksheet: " + attempt.getExamTitle() + " (" + attempt.getPercentage() + "%)";
    String body = "Dear " + user.getFullName() + ",\n\n"
        + "Your automated evaluation for '" + attempt.getExamTitle() + "' is complete.\n"
        + "Marksheet No: " + attempt.getMarksheetNumber() + "\n"
        + "Score: " + attempt.getObtainedMarks() + " / " + attempt.getTotalMarks()
        + " (" + attempt.getPercentage() + "%, Grade " + attempt.getGrade() + ")\n\n"
        + "Your official PDF marksheet is attached.\n"
        + "Keep practising with ICSE BANK 2027!";

    return dispatchEmail(
        user,
        user.getEmail(),
        "EXAM_MARKSHEET",
        subject,
        body,
        "Marksheet-" + attempt.getMarksheetNumber() + ".pdf",
        pdfBytes
    );
  }

  @Transactional
  public EmailDeliveryLog sendStudyReminder(User user, String subject, String body) {
    return dispatchEmail(user, user.getEmail(), "WEEKLY_REMINDER", subject, body, null, null);
  }

  private EmailDeliveryLog dispatchEmail(
      User user,
      String recipient,
      String emailType,
      String subject,
      String body,
      String attachmentName,
      byte[] attachmentBytes) {

    EmailDeliveryLog entry = new EmailDeliveryLog();
    entry.setUser(user);
    entry.setRecipientEmail(recipient);
    entry.setEmailType(emailType);
    entry.setSubject(subject);
    entry.setBodyPreview(body.length() > 450 ? body.substring(0, 450) + "..." : body);
    entry.setHasPdfAttachment(attachmentBytes != null && attachmentBytes.length > 0);

    if (mailEnabled && mailSender.isPresent()) {
      try {
        MimeMessage mimeMessage = mailSender.get().createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, attachmentBytes != null);
        helper.setFrom(fromAddress);
        helper.setTo(recipient);
        helper.setSubject(subject);
        helper.setText(body, false);
        if (attachmentBytes != null && attachmentName != null) {
          helper.addAttachment(attachmentName, new ByteArrayResource(attachmentBytes));
        }
        mailSender.get().send(mimeMessage);
        entry.setDeliveryStatus("SENT_SMTP");
        log.info("Sent {} email via SMTP to {}", emailType, recipient);
      } catch (Exception ex) {
        entry.setDeliveryStatus("FAILED");
        entry.setErrorMessage(ex.getMessage());
        log.warn("SMTP delivery failed for {}: {}", recipient, ex.getMessage());
      }
    } else {
      entry.setDeliveryStatus("SIMULATED_LOCAL");
      log.info("[LOCAL EMAIL PREVIEW] Type={} To={} Subject={} Attachment={}",
          emailType, recipient, subject, attachmentName != null ? attachmentName : "none");
    }

    return emailLogRepository.save(entry);
  }
}
