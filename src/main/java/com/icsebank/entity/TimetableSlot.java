package com.icsebank.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "timetable_slots")
public class TimetableSlot {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "study_plan_id", nullable = false)
  private StudyPlan studyPlan;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @Column(name = "day_of_week", nullable = false, length = 15)
  private String dayOfWeek;

  @Column(name = "slot_order", nullable = false)
  private int slotOrder = 1;

  @Column(name = "start_time", nullable = false, length = 12)
  private String startTime;

  @Column(name = "end_time", nullable = false, length = 12)
  private String endTime;

  @Column(name = "subject_code", nullable = false, length = 20)
  private String subjectCode;

  @Column(name = "activity_type", nullable = false, length = 30)
  private String activityType;

  @Column(nullable = false, length = 180)
  private String title;

  @Column(name = "chapter_focus", length = 180)
  private String chapterFocus;

  @Column(name = "completed_this_week", nullable = false)
  private boolean completedThisWeek = false;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public StudyPlan getStudyPlan() { return studyPlan; }
  public void setStudyPlan(StudyPlan studyPlan) { this.studyPlan = studyPlan; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }
  public String getDayOfWeek() { return dayOfWeek; }
  public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }
  public int getSlotOrder() { return slotOrder; }
  public void setSlotOrder(int slotOrder) { this.slotOrder = slotOrder; }
  public String getStartTime() { return startTime; }
  public void setStartTime(String startTime) { this.startTime = startTime; }
  public String getEndTime() { return endTime; }
  public void setEndTime(String endTime) { this.endTime = endTime; }
  public String getSubjectCode() { return subjectCode; }
  public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }
  public String getActivityType() { return activityType; }
  public void setActivityType(String activityType) { this.activityType = activityType; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getChapterFocus() { return chapterFocus; }
  public void setChapterFocus(String chapterFocus) { this.chapterFocus = chapterFocus; }
  public boolean isCompletedThisWeek() { return completedThisWeek; }
  public void setCompletedThisWeek(boolean completedThisWeek) { this.completedThisWeek = completedThisWeek; }
}
