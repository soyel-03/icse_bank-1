package com.icsebank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public final class AcademicDtos {
  private AcademicDtos() {}

  public record SubjectDto(
      Long id,
      String code,
      String name,
      String slug,
      String paperCode,
      String textbookReference,
      String description,
      int externalMarks,
      int internalMarks,
      int examDurationMinutes,
      int chapterCount,
      int completedTopicsCount,
      int totalTopicsCount,
      double masteryPercent
  ) {}

  public record SyllabusTopicDto(
      Long id,
      Long chapterId,
      String unitTitle,
      String topicTitle,
      String subtopicTitle,
      String learningObjective,
      boolean resourceMapped,
      boolean hasDiagram,
      boolean hasExample,
      boolean hasQuestion,
      String verificationStatus,
      int displayOrder,
      boolean completedByStudent
  ) {}

  public record ChapterSummaryDto(
      Long id,
      Long subjectId,
      String subjectCode,
      String subjectName,
      String subjectSlug,
      int chapterNumber,
      String title,
      String slug,
      String unitName,
      String textbookChapterRef,
      String syllabusStatus,
      String completenessStatus,
      String excludedTopicsNote,
      int estimatedReadingMinutes,
      int estimatedPracticeMinutes,
      int weightageMarks,
      int topicCount,
      int completedTopicCount,
      long questionCount
  ) {}

  public record ChapterNoteDto(
      Map<String, Object> overview,
      String theoryHtml,
      List<Map<String, Object>> visuals,
      List<Map<String, Object>> formulae,
      List<Map<String, Object>> solvedExamples,
      Map<String, Object> examPrep,
      String practiceSummary,
      String answerKeyNotes,
      Map<String, Object> revision,
      LocalDateTime updatedAt
  ) {}

  public record ChapterDetailDto(
      ChapterSummaryDto chapter,
      List<SyllabusTopicDto> topics,
      ChapterNoteDto notes,
      List<QuestionDto> practiceQuestions,
      List<BookmarkDto> bookmarks
  ) {}

  public record QuestionDto(
      Long id,
      Long chapterId,
      String chapterTitle,
      String subjectCode,
      String subjectName,
      Long topicId,
      String topicTitle,
      String questionType,
      String difficulty,
      String usageMode,
      String promptText,
      String diagramSvg,
      List<String> options,
      String correctAnswer,
      String answerUnit,
      List<Map<String, String>> solutionSteps,
      List<String> markingPoints,
      int marks,
      boolean verified2027
  ) {}

  public record BookmarkDto(
      Long id,
      Long chapterId,
      String chapterTitle,
      String subjectName,
      String sectionKey,
      String title,
      String highlightText,
      String noteComment,
      LocalDateTime createdAt
  ) {}

  public record CreateBookmarkRequest(
      @NotNull Long chapterId,
      @NotBlank String sectionKey,
      @NotBlank String title,
      String highlightText,
      String noteComment
  ) {}

  public record TopicProgressRequest(
      @NotNull Long topicId,
      boolean completed
  ) {}

  public record NotesSearchResultDto(
      Long chapterId,
      String chapterSlug,
      String chapterTitle,
      String subjectName,
      String sectionName,
      String snippet
  ) {}
}
