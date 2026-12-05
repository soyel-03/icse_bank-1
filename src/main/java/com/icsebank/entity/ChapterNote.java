package com.icsebank.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chapter_notes")
public class ChapterNote {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @OneToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "chapter_id", nullable = false, unique = true)
  private Chapter chapter;

  @Column(name = "sec1_overview_json", nullable = false, columnDefinition = "LONGTEXT")
  private String sec1OverviewJson;

  @Column(name = "sec2_theory_html", nullable = false, columnDefinition = "LONGTEXT")
  private String sec2TheoryHtml;

  @Column(name = "sec3_visuals_json", nullable = false, columnDefinition = "LONGTEXT")
  private String sec3VisualsJson;

  @Column(name = "sec4_formulae_json", nullable = false, columnDefinition = "LONGTEXT")
  private String sec4FormulaeJson;

  @Column(name = "sec5_solved_examples_json", nullable = false, columnDefinition = "LONGTEXT")
  private String sec5SolvedExamplesJson;

  @Column(name = "sec6_exam_prep_json", nullable = false, columnDefinition = "LONGTEXT")
  private String sec6ExamPrepJson;

  @Column(name = "sec7_practice_summary", nullable = false, columnDefinition = "TEXT")
  private String sec7PracticeSummary;

  @Column(name = "sec8_answer_key_notes", nullable = false, columnDefinition = "TEXT")
  private String sec8AnswerKeyNotes;

  @Column(name = "sec9_revision_json", nullable = false, columnDefinition = "LONGTEXT")
  private String sec9RevisionJson;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;

  @PrePersist
  @PreUpdate
  void touch() {
    updatedAt = LocalDateTime.now();
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Chapter getChapter() { return chapter; }
  public void setChapter(Chapter chapter) { this.chapter = chapter; }
  public String getSec1OverviewJson() { return sec1OverviewJson; }
  public void setSec1OverviewJson(String sec1OverviewJson) { this.sec1OverviewJson = sec1OverviewJson; }
  public String getSec2TheoryHtml() { return sec2TheoryHtml; }
  public void setSec2TheoryHtml(String sec2TheoryHtml) { this.sec2TheoryHtml = sec2TheoryHtml; }
  public String getSec3VisualsJson() { return sec3VisualsJson; }
  public void setSec3VisualsJson(String sec3VisualsJson) { this.sec3VisualsJson = sec3VisualsJson; }
  public String getSec4FormulaeJson() { return sec4FormulaeJson; }
  public void setSec4FormulaeJson(String sec4FormulaeJson) { this.sec4FormulaeJson = sec4FormulaeJson; }
  public String getSec5SolvedExamplesJson() { return sec5SolvedExamplesJson; }
  public void setSec5SolvedExamplesJson(String sec5SolvedExamplesJson) { this.sec5SolvedExamplesJson = sec5SolvedExamplesJson; }
  public String getSec6ExamPrepJson() { return sec6ExamPrepJson; }
  public void setSec6ExamPrepJson(String sec6ExamPrepJson) { this.sec6ExamPrepJson = sec6ExamPrepJson; }
  public String getSec7PracticeSummary() { return sec7PracticeSummary; }
  public void setSec7PracticeSummary(String sec7PracticeSummary) { this.sec7PracticeSummary = sec7PracticeSummary; }
  public String getSec8AnswerKeyNotes() { return sec8AnswerKeyNotes; }
  public void setSec8AnswerKeyNotes(String sec8AnswerKeyNotes) { this.sec8AnswerKeyNotes = sec8AnswerKeyNotes; }
  public String getSec9RevisionJson() { return sec9RevisionJson; }
  public void setSec9RevisionJson(String sec9RevisionJson) { this.sec9RevisionJson = sec9RevisionJson; }
  public LocalDateTime getUpdatedAt() { return updatedAt; }
}
