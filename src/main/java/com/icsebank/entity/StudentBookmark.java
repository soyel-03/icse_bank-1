package com.icsebank.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "student_bookmarks")
public class StudentBookmark {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "chapter_id", nullable = false)
  private Chapter chapter;

  @Column(name = "section_key", nullable = false, length = 40)
  private String sectionKey;

  @Column(nullable = false, length = 180)
  private String title;

  @Column(name = "highlight_text", columnDefinition = "TEXT")
  private String highlightText;

  @Column(name = "note_comment", columnDefinition = "TEXT")
  private String noteComment;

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
  public Chapter getChapter() { return chapter; }
  public void setChapter(Chapter chapter) { this.chapter = chapter; }
  public String getSectionKey() { return sectionKey; }
  public void setSectionKey(String sectionKey) { this.sectionKey = sectionKey; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getHighlightText() { return highlightText; }
  public void setHighlightText(String highlightText) { this.highlightText = highlightText; }
  public String getNoteComment() { return noteComment; }
  public void setNoteComment(String noteComment) { this.noteComment = noteComment; }
  public LocalDateTime getCreatedAt() { return createdAt; }
}
