package com.icsebank.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "syllabus_units_topics")
public class SyllabusTopic {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "chapter_id", nullable = false)
  private Chapter chapter;

  @Column(name = "unit_title", nullable = false, length = 160)
  private String unitTitle;

  @Column(name = "topic_title", nullable = false, length = 200)
  private String topicTitle;

  @Column(name = "subtopic_title", nullable = false, length = 250)
  private String subtopicTitle;

  @Column(name = "learning_objective", nullable = false, columnDefinition = "TEXT")
  private String learningObjective;

  @Column(name = "resource_mapped", nullable = false)
  private boolean resourceMapped = true;

  @Column(name = "has_diagram", nullable = false)
  private boolean hasDiagram = true;

  @Column(name = "has_example", nullable = false)
  private boolean hasExample = true;

  @Column(name = "has_question", nullable = false)
  private boolean hasQuestion = true;

  @Column(name = "verification_status", nullable = false, length = 40)
  private String verificationStatus = "VERIFIED_2027";

  @Column(name = "display_order", nullable = false)
  private int displayOrder = 1;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Chapter getChapter() { return chapter; }
  public void setChapter(Chapter chapter) { this.chapter = chapter; }
  public String getUnitTitle() { return unitTitle; }
  public void setUnitTitle(String unitTitle) { this.unitTitle = unitTitle; }
  public String getTopicTitle() { return topicTitle; }
  public void setTopicTitle(String topicTitle) { this.topicTitle = topicTitle; }
  public String getSubtopicTitle() { return subtopicTitle; }
  public void setSubtopicTitle(String subtopicTitle) { this.subtopicTitle = subtopicTitle; }
  public String getLearningObjective() { return learningObjective; }
  public void setLearningObjective(String learningObjective) { this.learningObjective = learningObjective; }
  public boolean isResourceMapped() { return resourceMapped; }
  public void setResourceMapped(boolean resourceMapped) { this.resourceMapped = resourceMapped; }
  public boolean isHasDiagram() { return hasDiagram; }
  public void setHasDiagram(boolean hasDiagram) { this.hasDiagram = hasDiagram; }
  public boolean isHasExample() { return hasExample; }
  public void setHasExample(boolean hasExample) { this.hasExample = hasExample; }
  public boolean isHasQuestion() { return hasQuestion; }
  public void setHasQuestion(boolean hasQuestion) { this.hasQuestion = hasQuestion; }
  public String getVerificationStatus() { return verificationStatus; }
  public void setVerificationStatus(String verificationStatus) { this.verificationStatus = verificationStatus; }
  public int getDisplayOrder() { return displayOrder; }
  public void setDisplayOrder(int displayOrder) { this.displayOrder = displayOrder; }
}
