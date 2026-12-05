package com.icsebank.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "email_delivery_logs")
public class EmailDeliveryLog {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id")
  private User user;

  @Column(name = "recipient_email", nullable = false, length = 160)
  private String recipientEmail;

  @Column(name = "email_type", nullable = false, length = 40)
  private String emailType;

  @Column(nullable = false, length = 220)
  private String subject;

  @Column(name = "body_preview", nullable = false, columnDefinition = "TEXT")
  private String bodyPreview;

  @Column(name = "has_pdf_attachment", nullable = false)
  private boolean hasPdfAttachment = false;

  @Column(name = "delivery_status", nullable = false, length = 30)
  private String deliveryStatus;

  @Column(name = "error_message", columnDefinition = "TEXT")
  private String errorMessage;

  @Column(name = "created_at", nullable = false)
  private LocalDateTime createdAt;

  @PrePersist
  void onCreate() {
    if (createdAt == null) createdAt = LocalDateTime.now();
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }
  public String getRecipientEmail() { return recipientEmail; }
  public void setRecipientEmail(String recipientEmail) { this.recipientEmail = recipientEmail; }
  public String getEmailType() { return emailType; }
  public void setEmailType(String emailType) { this.emailType = emailType; }
  public String getSubject() { return subject; }
  public void setSubject(String subject) { this.subject = subject; }
  public String getBodyPreview() { return bodyPreview; }
  public void setBodyPreview(String bodyPreview) { this.bodyPreview = bodyPreview; }
  public boolean isHasPdfAttachment() { return hasPdfAttachment; }
  public void setHasPdfAttachment(boolean hasPdfAttachment) { this.hasPdfAttachment = hasPdfAttachment; }
  public String getDeliveryStatus() { return deliveryStatus; }
  public void setDeliveryStatus(String deliveryStatus) { this.deliveryStatus = deliveryStatus; }
  public String getErrorMessage() { return errorMessage; }
  public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
  public LocalDateTime getCreatedAt() { return createdAt; }
}
