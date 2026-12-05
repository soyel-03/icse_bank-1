package com.icsebank.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "questions")
public class Question {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "chapter_id", nullable = false)
  private Chapter chapter;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "topic_id")
  private SyllabusTopic topic;

  @Enumerated(EnumType.STRING)
  @Column(name = "question_type", nullable = false, length = 30)
  private QuestionType questionType;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private Difficulty difficulty;

  @Enumerated(EnumType.STRING)
  @Column(name = "usage_mode", nullable = false, length = 20)
  private UsageMode usageMode = UsageMode.BOTH;

  @Column(name = "prompt_text", nullable = false, columnDefinition = "TEXT")
  private String promptText;

  @Column(name = "diagram_svg", columnDefinition = "LONGTEXT")
  private String diagramSvg;

  @Column(name = "options_json", columnDefinition = "TEXT")
  private String optionsJson;

  @Column(name = "correct_answer", nullable = false, length = 500)
  private String correctAnswer;

  @Column(name = "acceptable_keywords_json", columnDefinition = "TEXT")
  private String acceptableKeywordsJson;

  @Column(name = "numeric_answer")
  private Double numericAnswer;

  @Column(name = "numeric_tolerance")
  private Double numericTolerance;

  @Column(name = "answer_unit", length = 40)
  private String answerUnit;

  @Column(name = "solution_steps_json", nullable = false, columnDefinition = "LONGTEXT")
  private String solutionStepsJson;

  @Column(name = "marking_points_json", columnDefinition = "TEXT")
  private String markingPointsJson;

  @Column(nullable = false)
  private int marks = 1;

  @Column(name = "verified_2027", nullable = false)
  private boolean verified2027 = true;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Chapter getChapter() { return chapter; }
  public void setChapter(Chapter chapter) { this.chapter = chapter; }
  public SyllabusTopic getTopic() { return topic; }
  public void setTopic(SyllabusTopic topic) { this.topic = topic; }
  public QuestionType getQuestionType() { return questionType; }
  public void setQuestionType(QuestionType questionType) { this.questionType = questionType; }
  public Difficulty getDifficulty() { return difficulty; }
  public void setDifficulty(Difficulty difficulty) { this.difficulty = difficulty; }
  public UsageMode getUsageMode() { return usageMode; }
  public void setUsageMode(UsageMode usageMode) { this.usageMode = usageMode; }
  public String getPromptText() { return promptText; }
  public void setPromptText(String promptText) { this.promptText = promptText; }
  public String getDiagramSvg() { return diagramSvg; }
  public void setDiagramSvg(String diagramSvg) { this.diagramSvg = diagramSvg; }
  public String getOptionsJson() { return optionsJson; }
  public void setOptionsJson(String optionsJson) { this.optionsJson = optionsJson; }
  public String getCorrectAnswer() { return correctAnswer; }
  public void setCorrectAnswer(String correctAnswer) { this.correctAnswer = correctAnswer; }
  public String getAcceptableKeywordsJson() { return acceptableKeywordsJson; }
  public void setAcceptableKeywordsJson(String acceptableKeywordsJson) { this.acceptableKeywordsJson = acceptableKeywordsJson; }
  public Double getNumericAnswer() { return numericAnswer; }
  public void setNumericAnswer(Double numericAnswer) { this.numericAnswer = numericAnswer; }
  public Double getNumericTolerance() { return numericTolerance; }
  public void setNumericTolerance(Double numericTolerance) { this.numericTolerance = numericTolerance; }
  public String getAnswerUnit() { return answerUnit; }
  public void setAnswerUnit(String answerUnit) { this.answerUnit = answerUnit; }
  public String getSolutionStepsJson() { return solutionStepsJson; }
  public void setSolutionStepsJson(String solutionStepsJson) { this.solutionStepsJson = solutionStepsJson; }
  public String getMarkingPointsJson() { return markingPointsJson; }
  public void setMarkingPointsJson(String markingPointsJson) { this.markingPointsJson = markingPointsJson; }
  public int getMarks() { return marks; }
  public void setMarks(int marks) { this.marks = marks; }
  public boolean isVerified2027() { return verified2027; }
  public void setVerified2027(boolean verified2027) { this.verified2027 = verified2027; }
}
