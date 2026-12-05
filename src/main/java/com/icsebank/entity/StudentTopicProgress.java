package com.icsebank.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "student_topic_progress",
       uniqueConstraints = @UniqueConstraint(name = "uk_user_topic", columnNames = {"user_id", "topic_id"}))
public class StudentTopicProgress {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "topic_id", nullable = false)
  private SyllabusTopic topic;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "chapter_id", nullable = false)
  private Chapter chapter;

  @Column(nullable = false)
  private boolean completed = false;

  @Column(name = "completed_at")
  private LocalDateTime completedAt;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }
  public SyllabusTopic getTopic() { return topic; }
  public void setTopic(SyllabusTopic topic) { this.topic = topic; }
  public Chapter getChapter() { return chapter; }
  public void setChapter(Chapter chapter) { this.chapter = chapter; }
  public boolean isCompleted() { return completed; }
  public void setCompleted(boolean completed) { this.completed = completed; }
  public LocalDateTime getCompletedAt() { return completedAt; }
  public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
}
