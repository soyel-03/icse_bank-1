package com.icsebank.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "subjects")
public class Subject {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, length = 20)
  private String code;

  @Column(nullable = false, length = 80)
  private String name;

  @Column(nullable = false, unique = true, length = 60)
  private String slug;

  @Column(name = "paper_code", nullable = false, length = 40)
  private String paperCode;

  @Column(name = "textbook_reference", nullable = false, length = 200)
  private String textbookReference;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String description;

  @Column(name = "external_marks", nullable = false)
  private int externalMarks = 80;

  @Column(name = "internal_marks", nullable = false)
  private int internalMarks = 20;

  @Column(name = "exam_duration_minutes", nullable = false)
  private int examDurationMinutes = 120;

  @Column(name = "display_order", nullable = false)
  private int displayOrder = 1;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getCode() { return code; }
  public void setCode(String code) { this.code = code; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getSlug() { return slug; }
  public void setSlug(String slug) { this.slug = slug; }
  public String getPaperCode() { return paperCode; }
  public void setPaperCode(String paperCode) { this.paperCode = paperCode; }
  public String getTextbookReference() { return textbookReference; }
  public void setTextbookReference(String textbookReference) { this.textbookReference = textbookReference; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public int getExternalMarks() { return externalMarks; }
  public void setExternalMarks(int externalMarks) { this.externalMarks = externalMarks; }
  public int getInternalMarks() { return internalMarks; }
  public void setInternalMarks(int internalMarks) { this.internalMarks = internalMarks; }
  public int getExamDurationMinutes() { return examDurationMinutes; }
  public void setExamDurationMinutes(int examDurationMinutes) { this.examDurationMinutes = examDurationMinutes; }
  public int getDisplayOrder() { return displayOrder; }
  public void setDisplayOrder(int displayOrder) { this.displayOrder = displayOrder; }
}
