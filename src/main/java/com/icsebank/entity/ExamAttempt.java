package com.icsebank.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "exam_attempts")
public class ExamAttempt {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "subject_id")
  private Subject subject;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "chapter_id")
  private Chapter chapter;

  @Column(name = "exam_title", nullable = false, length = 180)
  private String examTitle;

  @Enumerated(EnumType.STRING)
  @Column(name = "exam_mode", nullable = false, length = 30)
  private ExamMode examMode = ExamMode.CHAPTER_TEST;

  @Column(name = "total_marks", nullable = false)
  private double totalMarks;

  @Column(name = "obtained_marks", nullable = false)
  private double obtainedMarks;

  @Column(nullable = false)
  private double percentage;

  @Column(length = 10)
  private String grade;

  @Column(name = "duration_seconds_taken", nullable = false)
  private int durationSecondsTaken;

  @Column(name = "time_limit_seconds", nullable = false)
  private int timeLimitSeconds = 1800;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 25)
  private AttemptStatus status = AttemptStatus.IN_PROGRESS;

  @Column(name = "weak_topics_json", columnDefinition = "TEXT")
  private String weakTopicsJson;

  @Column(name = "recommendations_json", columnDefinition = "TEXT")
  private String recommendationsJson;

  @Column(name = "marksheet_number", nullable = false, unique = true, length = 60)
  private String marksheetNumber;

  @Column(name = "emailed_to_student", nullable = false)
  private boolean emailedToStudent = false;

  @Column(name = "emailed_at")
  private LocalDateTime emailedAt;

  @Column(name = "started_at", nullable = false)
  private LocalDateTime startedAt;

  @Column(name = "submitted_at")
  private LocalDateTime submittedAt;

  @PrePersist
  void onCreate() {
    if (startedAt == null) startedAt = LocalDateTime.now();
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }
  public Subject getSubject() { return subject; }
  public void setSubject(Subject subject) { this.subject = subject; }
  public Chapter getChapter() { return chapter; }
  public void setChapter(Chapter chapter) { this.chapter = chapter; }
  public String getExamTitle() { return examTitle; }
  public void setExamTitle(String examTitle) { this.examTitle = examTitle; }
  public ExamMode getExamMode() { return examMode; }
  public void setExamMode(ExamMode examMode) { this.examMode = examMode; }
  public double getTotalMarks() { return totalMarks; }
  public void setTotalMarks(double totalMarks) { this.totalMarks = totalMarks; }
  public double getObtainedMarks() { return obtainedMarks; }
  public void setObtainedMarks(double obtainedMarks) { this.obtainedMarks = obtainedMarks; }
  public double getPercentage() { return percentage; }
  public void setPercentage(double percentage) { this.percentage = percentage; }
  public String getGrade() { return grade; }
  public void setGrade(String grade) { this.grade = grade; }
  public int getDurationSecondsTaken() { return durationSecondsTaken; }
  public void setDurationSecondsTaken(int durationSecondsTaken) { this.durationSecondsTaken = durationSecondsTaken; }
  public int getTimeLimitSeconds() { return timeLimitSeconds; }
  public void setTimeLimitSeconds(int timeLimitSeconds) { this.timeLimitSeconds = timeLimitSeconds; }
  public AttemptStatus getStatus() { return status; }
  public void setStatus(AttemptStatus status) { this.status = status; }
  public String getWeakTopicsJson() { return weakTopicsJson; }
  public void setWeakTopicsJson(String weakTopicsJson) { this.weakTopicsJson = weakTopicsJson; }
  public String getRecommendationsJson() { return recommendationsJson; }
  public void setRecommendationsJson(String recommendationsJson) { this.recommendationsJson = recommendationsJson; }
  public String getMarksheetNumber() { return marksheetNumber; }
  public void setMarksheetNumber(String marksheetNumber) { this.marksheetNumber = marksheetNumber; }
  public boolean isEmailedToStudent() { return emailedToStudent; }
  public void setEmailedToStudent(boolean emailedToStudent) { this.emailedToStudent = emailedToStudent; }
  public LocalDateTime getEmailedAt() { return emailedAt; }
  public void setEmailedAt(LocalDateTime emailedAt) { this.emailedAt = emailedAt; }
  public LocalDateTime getStartedAt() { return startedAt; }
  public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }
  public LocalDateTime getSubmittedAt() { return submittedAt; }
  public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }
}
