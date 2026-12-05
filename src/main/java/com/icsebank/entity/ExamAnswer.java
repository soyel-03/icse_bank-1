package com.icsebank.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "exam_answers")
public class ExamAnswer {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "attempt_id", nullable = false)
  private ExamAttempt attempt;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "question_id", nullable = false)
  private Question question;

  @Column(name = "student_answer", columnDefinition = "TEXT")
  private String studentAnswer;

  @Column(name = "is_correct", nullable = false)
  private boolean correct = false;

  @Column(name = "marks_awarded", nullable = false)
  private double marksAwarded;

  @Column(name = "max_marks", nullable = false)
  private double maxMarks;

  @Column(name = "evaluation_feedback", columnDefinition = "TEXT")
  private String evaluationFeedback;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public ExamAttempt getAttempt() { return attempt; }
  public void setAttempt(ExamAttempt attempt) { this.attempt = attempt; }
  public Question getQuestion() { return question; }
  public void setQuestion(Question question) { this.question = question; }
  public String getStudentAnswer() { return studentAnswer; }
  public void setStudentAnswer(String studentAnswer) { this.studentAnswer = studentAnswer; }
  public boolean isCorrect() { return correct; }
  public void setCorrect(boolean correct) { this.correct = correct; }
  public double getMarksAwarded() { return marksAwarded; }
  public void setMarksAwarded(double marksAwarded) { this.marksAwarded = marksAwarded; }
  public double getMaxMarks() { return maxMarks; }
  public void setMaxMarks(double maxMarks) { this.maxMarks = maxMarks; }
  public String getEvaluationFeedback() { return evaluationFeedback; }
  public void setEvaluationFeedback(String evaluationFeedback) { this.evaluationFeedback = evaluationFeedback; }
}
