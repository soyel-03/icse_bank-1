package com.icsebank.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

public final class AdminAndSupportDtos {
  private AdminAndSupportDtos() {}

  public record ChapterChecklistDto(
      Long chapterId,
      String subjectCode,
      String subjectName,
      int chapterNumber,
      String title,
      String syllabusStatus,
      String completenessStatus,
      boolean hasTheory,
      boolean hasDiagrams,
      boolean hasFormulae,
      boolean hasSolvedExamples,
      boolean hasPracticeQuestions,
      boolean hasExamQuestions,
      boolean hasRevision,
      boolean academicReviewed,
      long totalTopics,
      long topicsMissingDiagrams,
      long topicsMissingExamples,
      long topicsMissingQuestions,
      long topicsAwaitingReview,
      long topicsAwaitingVerification,
      long questionCount
  ) {}

  public record AdminSyllabusCoverageDto(
      long totalPrescribedChapters,
      long completedChapters,
      long chaptersUnderDevelopment,
      long totalTopics,
      long topicsNotCovered,
      long topicsAwaitingReview,
      long topicsMissingDiagrams,
      long topicsMissingExamples,
      long topicsMissingQuestions,
      long topicsAwaitingVerification,
      long totalQuestions,
      long totalStudents,
      long totalExamAttempts,
      List<ChapterChecklistDto> chapterChecklists
  ) {}

  public record UpdateChapterStatusRequest(
      @NotBlank String syllabusStatus,
      @NotBlank String completenessStatus,
      boolean hasTheory,
      boolean hasDiagrams,
      boolean hasFormulae,
      boolean hasSolvedExamples,
      boolean hasPracticeQuestions,
      boolean hasExamQuestions,
      boolean hasRevision,
      boolean academicReviewed
  ) {}

  public record CreateQuestionRequest(
      @NotNull Long chapterId,
      Long topicId,
      @NotBlank String questionType,
      @NotBlank String difficulty,
      @NotBlank String usageMode,
      @NotBlank String promptText,
      List<String> options,
      @NotBlank String correctAnswer,
      List<String> acceptableKeywords,
      Double numericAnswer,
      Double numericTolerance,
      String answerUnit,
      @NotNull @Min(1) @Max(20) Integer marks,
      @NotBlank String explanationStep
  ) {}

  public record SupportTicketRequest(
      @NotBlank @Size(min = 2, max = 120) String name,
      @NotBlank @Email @Size(max = 160) String email,
      @NotBlank String category,
      @NotBlank @Size(min = 3, max = 200) String subject,
      @NotBlank @Size(min = 10, max = 4000) String message
  ) {}

  public record SupportTicketDto(
      Long id,
      String name,
      String email,
      String category,
      String subject,
      String message,
      String status,
      LocalDateTime createdAt
  ) {}

  public record EmailLogDto(
      Long id,
      String recipientEmail,
      String emailType,
      String subject,
      String bodyPreview,
      boolean hasPdfAttachment,
      String deliveryStatus,
      LocalDateTime createdAt
  ) {}
}
