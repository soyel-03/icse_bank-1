package com.icsebank.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "study_plans")
public class StudyPlan {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @Column(name = "target_exam_date", nullable = false)
  private LocalDate targetExamDate;

  @Column(name = "daily_lecture_hours", nullable = false)
  private double dailyLectureHours = 3.0;

  @Column(name = "study_days_per_week", nullable = false)
  private int studyDaysPerWeek = 6;

  @Column(name = "physics_remaining_pct", nullable = false)
  private int physicsRemainingPct = 70;

  @Column(name = "chemistry_remaining_pct", nullable = false)
  private int chemistryRemainingPct = 70;

  @Column(name = "mathematics_remaining_pct", nullable = false)
  private int mathematicsRemainingPct = 75;

  @Column(name = "weekly_hours_total", nullable = false)
  private double weeklyHoursTotal = 18.0;

  @Column(name = "subject_allocations_json", nullable = false, columnDefinition = "TEXT")
  private String subjectAllocationsJson;

  @Column(name = "created_at", nullable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;

  @PrePersist
  void onCreate() {
    LocalDateTime now = LocalDateTime.now();
    if (createdAt == null) createdAt = now;
    if (updatedAt == null) updatedAt = now;
  }

  @PreUpdate
  void onUpdate() {
    updatedAt = LocalDateTime.now();
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }
  public LocalDate getTargetExamDate() { return targetExamDate; }
  public void setTargetExamDate(LocalDate targetExamDate) { this.targetExamDate = targetExamDate; }
  public double getDailyLectureHours() { return dailyLectureHours; }
  public void setDailyLectureHours(double dailyLectureHours) { this.dailyLectureHours = dailyLectureHours; }
  public int getStudyDaysPerWeek() { return studyDaysPerWeek; }
  public void setStudyDaysPerWeek(int studyDaysPerWeek) { this.studyDaysPerWeek = studyDaysPerWeek; }
  public int getPhysicsRemainingPct() { return physicsRemainingPct; }
  public void setPhysicsRemainingPct(int physicsRemainingPct) { this.physicsRemainingPct = physicsRemainingPct; }
  public int getChemistryRemainingPct() { return chemistryRemainingPct; }
  public void setChemistryRemainingPct(int chemistryRemainingPct) { this.chemistryRemainingPct = chemistryRemainingPct; }
  public int getMathematicsRemainingPct() { return mathematicsRemainingPct; }
  public void setMathematicsRemainingPct(int mathematicsRemainingPct) { this.mathematicsRemainingPct = mathematicsRemainingPct; }
  public double getWeeklyHoursTotal() { return weeklyHoursTotal; }
  public void setWeeklyHoursTotal(double weeklyHoursTotal) { this.weeklyHoursTotal = weeklyHoursTotal; }
  public String getSubjectAllocationsJson() { return subjectAllocationsJson; }
  public void setSubjectAllocationsJson(String subjectAllocationsJson) { this.subjectAllocationsJson = subjectAllocationsJson; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public LocalDateTime getUpdatedAt() { return updatedAt; }
}
