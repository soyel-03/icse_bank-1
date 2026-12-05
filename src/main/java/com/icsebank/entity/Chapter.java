package com.icsebank.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chapters")
public class Chapter {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "subject_id", nullable = false)
  private Subject subject;

  @Column(name = "chapter_number", nullable = false)
  private int chapterNumber;

  @Column(nullable = false, length = 180)
  private String title;

  @Column(nullable = false, unique = true, length = 120)
  private String slug;

  @Column(name = "unit_name", nullable = false, length = 140)
  private String unitName;

  @Column(name = "textbook_chapter_ref", nullable = false, length = 160)
  private String textbookChapterRef;

  @Column(name = "syllabus_status", nullable = false, length = 40)
  private String syllabusStatus = "VERIFIED_2027";

  @Column(name = "completeness_status", nullable = false, length = 40)
  private String completenessStatus = "COMPLETE";

  @Column(name = "excluded_topics_note", columnDefinition = "TEXT")
  private String excludedTopicsNote;

  @Column(name = "estimated_reading_minutes", nullable = false)
  private int estimatedReadingMinutes = 45;

  @Column(name = "estimated_practice_minutes", nullable = false)
  private int estimatedPracticeMinutes = 60;

  @Column(name = "weightage_marks", nullable = false)
  private int weightageMarks = 10;

  @Column(name = "has_theory", nullable = false)
  private boolean hasTheory = true;

  @Column(name = "has_diagrams", nullable = false)
  private boolean hasDiagrams = true;

  @Column(name = "has_formulae", nullable = false)
  private boolean hasFormulae = true;

  @Column(name = "has_solved_examples", nullable = false)
  private boolean hasSolvedExamples = true;

  @Column(name = "has_practice_questions", nullable = false)
  private boolean hasPracticeQuestions = true;

  @Column(name = "has_exam_questions", nullable = false)
  private boolean hasExamQuestions = true;

  @Column(name = "has_revision", nullable = false)
  private boolean hasRevision = true;

  @Column(name = "academic_reviewed", nullable = false)
  private boolean academicReviewed = true;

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
  public Subject getSubject() { return subject; }
  public void setSubject(Subject subject) { this.subject = subject; }
  public int getChapterNumber() { return chapterNumber; }
  public void setChapterNumber(int chapterNumber) { this.chapterNumber = chapterNumber; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getSlug() { return slug; }
  public void setSlug(String slug) { this.slug = slug; }
  public String getUnitName() { return unitName; }
  public void setUnitName(String unitName) { this.unitName = unitName; }
  public String getTextbookChapterRef() { return textbookChapterRef; }
  public void setTextbookChapterRef(String textbookChapterRef) { this.textbookChapterRef = textbookChapterRef; }
  public String getSyllabusStatus() { return syllabusStatus; }
  public void setSyllabusStatus(String syllabusStatus) { this.syllabusStatus = syllabusStatus; }
  public String getCompletenessStatus() { return completenessStatus; }
  public void setCompletenessStatus(String completenessStatus) { this.completenessStatus = completenessStatus; }
  public String getExcludedTopicsNote() { return excludedTopicsNote; }
  public void setExcludedTopicsNote(String excludedTopicsNote) { this.excludedTopicsNote = excludedTopicsNote; }
  public int getEstimatedReadingMinutes() { return estimatedReadingMinutes; }
  public void setEstimatedReadingMinutes(int estimatedReadingMinutes) { this.estimatedReadingMinutes = estimatedReadingMinutes; }
  public int getEstimatedPracticeMinutes() { return estimatedPracticeMinutes; }
  public void setEstimatedPracticeMinutes(int estimatedPracticeMinutes) { this.estimatedPracticeMinutes = estimatedPracticeMinutes; }
  public int getWeightageMarks() { return weightageMarks; }
  public void setWeightageMarks(int weightageMarks) { this.weightageMarks = weightageMarks; }
  public boolean isHasTheory() { return hasTheory; }
  public void setHasTheory(boolean hasTheory) { this.hasTheory = hasTheory; }
  public boolean isHasDiagrams() { return hasDiagrams; }
  public void setHasDiagrams(boolean hasDiagrams) { this.hasDiagrams = hasDiagrams; }
  public boolean isHasFormulae() { return hasFormulae; }
  public void setHasFormulae(boolean hasFormulae) { this.hasFormulae = hasFormulae; }
  public boolean isHasSolvedExamples() { return hasSolvedExamples; }
  public void setHasSolvedExamples(boolean hasSolvedExamples) { this.hasSolvedExamples = hasSolvedExamples; }
  public boolean isHasPracticeQuestions() { return hasPracticeQuestions; }
  public void setHasPracticeQuestions(boolean hasPracticeQuestions) { this.hasPracticeQuestions = hasPracticeQuestions; }
  public boolean isHasExamQuestions() { return hasExamQuestions; }
  public void setHasExamQuestions(boolean hasExamQuestions) { this.hasExamQuestions = hasExamQuestions; }
  public boolean isHasRevision() { return hasRevision; }
  public void setHasRevision(boolean hasRevision) { this.hasRevision = hasRevision; }
  public boolean isAcademicReviewed() { return academicReviewed; }
  public void setAcademicReviewed(boolean academicReviewed) { this.academicReviewed = academicReviewed; }
}
