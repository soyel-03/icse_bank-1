package com.icsebank.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public final class ExamAndPlannerDtos {
  private ExamAndPlannerDtos() {}

  public record StartExamRequest(
      Long subjectId,
      Long chapterId,
      @NotBlank String examMode,
      @Min(3) @Max(30) Integer questionCount
  ) {}

  public record ExamQuestionView(
      Long id,
      String questionType,
      String difficulty,
      String topicTitle,
      String promptText,
      String diagramSvg,
      List<String> options,
      String answerUnit,
      int marks
  ) {}

  public record ExamSessionDto(
      Long attemptId,
      String marksheetNumber,
      String examTitle,
      String examMode,
      double totalMarks,
      int timeLimitSeconds,
      LocalDateTime startedAt,
      List<ExamQuestionView> questions
  ) {}

  public record AnswerSubmission(
      @NotNull Long questionId,
      String answer
  ) {}

  public record SubmitExamRequest(
      @Min(0) int durationSecondsTaken,
      @NotNull List<AnswerSubmission> answers,
      boolean sendEmailReport
  ) {}

  public record AnswerReviewDto(
      Long questionId,
      String questionType,
      String topicTitle,
      String promptText,
      String studentAnswer,
      String correctAnswer,
      boolean correct,
      double marksAwarded,
      double maxMarks,
      String evaluationFeedback,
      List<Map<String, String>> solutionSteps,
      List<String> markingPoints
  ) {}

  public record ExamResultDto(
      Long attemptId,
      String marksheetNumber,
      String studentName,
      String studentEmail,
      String schoolName,
      String subjectName,
      String chapterTitle,
      String examTitle,
      String examMode,
      double totalMarks,
      double obtainedMarks,
      double percentage,
      String grade,
      int durationSecondsTaken,
      String status,
      List<String> weakTopics,
      List<String> recommendations,
      boolean emailedToStudent,
      LocalDateTime emailedAt,
      LocalDateTime submittedAt,
      List<AnswerReviewDto> answers
  ) {}

  public record StudyPlanRequest(
      @NotNull LocalDate targetExamDate,
      @DecimalMin("1.0") @DecimalMax("12.0") double dailyLectureHours,
      @Min(5) @Max(7) int studyDaysPerWeek,
      @Min(0) @Max(100) int physicsRemainingPct,
      @Min(0) @Max(100) int chemistryRemainingPct,
      @Min(0) @Max(100) int mathematicsRemainingPct
  ) {}

  public record TimetableSlotDto(
      Long id,
      String dayOfWeek,
      int slotOrder,
      String startTime,
      String endTime,
      String subjectCode,
      String activityType,
      String title,
      String chapterFocus,
      boolean completedThisWeek
  ) {}

  public record StudyPlanDto(
      Long id,
      LocalDate targetExamDate,
      long daysRemaining,
      double dailyLectureHours,
      int studyDaysPerWeek,
      double weeklyHoursTotal,
      int physicsRemainingPct,
      int chemistryRemainingPct,
      int mathematicsRemainingPct,
      Map<String, Double> subjectAllocations,
      List<TimetableSlotDto> timetableSlots,
      LocalDateTime updatedAt
  ) {}

  public record SubjectPerformanceDto(
      String subjectCode,
      String subjectName,
      double preparationPercent,
      double averageExamPercent,
      long examsTaken,
      int completedTopics,
      int totalTopics
  ) {}

  public record AnalyticsDashboardDto(
      double overallPreparationPercent,
      double averageExamScorePercent,
      long totalExamsCompleted,
      int streakDays,
      long bookmarksCount,
      List<SubjectPerformanceDto> subjectBreakdown,
      List<ExamResultDto> recentAttempts,
      List<String> detectedWeaknesses,
      List<String> improvementRecommendations,
      Map<String, Double> scoreTrendLabelsAndValues
  ) {}

  public record LeaderboardEntryDto(
      int rank,
      String displayName,
      String schoolName,
      double averageScorePercent,
      double preparationPercent,
      long examsCompleted,
      int streakDays,
      double compositePoints
  ) {}
}
