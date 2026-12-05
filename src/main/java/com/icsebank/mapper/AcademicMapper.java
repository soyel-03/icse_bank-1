package com.icsebank.mapper;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.icsebank.dto.AcademicDtos.*;
import com.icsebank.dto.AdminAndSupportDtos.*;
import com.icsebank.dto.AuthDtos.UserProfileDto;
import com.icsebank.dto.ExamAndPlannerDtos.*;
import com.icsebank.entity.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import org.springframework.stereotype.Component;

@Component
public class AcademicMapper {
  private final ObjectMapper objectMapper;

  public AcademicMapper(ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
  }

  public UserProfileDto toUserProfile(User u) {
    return new UserProfileDto(
        u.getId(),
        u.getFullName(),
        u.getDisplayName(),
        u.getEmail(),
        u.getRole().name(),
        u.isEmailVerified(),
        u.getSchoolName(),
        u.getTargetBoardPercentage(),
        u.isGmailNotificationsEnabled(),
        u.isLeaderboardOptIn(),
        u.isPseudonymousLeaderboard(),
        u.getStreakDays(),
        u.getLastActiveDate(),
        u.getCreatedAt()
    );
  }

  public SubjectDto toSubjectDto(Subject s, int chapterCount, int completedTopics, int totalTopics) {
    double mastery = totalTopics == 0 ? 0.0 : Math.round((completedTopics * 1000.0) / totalTopics) / 10.0;
    return new SubjectDto(
        s.getId(),
        s.getCode(),
        s.getName(),
        s.getSlug(),
        s.getPaperCode(),
        s.getTextbookReference(),
        s.getDescription(),
        s.getExternalMarks(),
        s.getInternalMarks(),
        s.getExamDurationMinutes(),
        chapterCount,
        completedTopics,
        totalTopics,
        mastery
    );
  }

  public ChapterSummaryDto toChapterSummary(Chapter c, int topicCount, int completedTopicCount, long questionCount) {
    return new ChapterSummaryDto(
        c.getId(),
        c.getSubject().getId(),
        c.getSubject().getCode(),
        c.getSubject().getName(),
        c.getSubject().getSlug(),
        c.getChapterNumber(),
        c.getTitle(),
        c.getSlug(),
        c.getUnitName(),
        c.getTextbookChapterRef(),
        c.getSyllabusStatus(),
        c.getCompletenessStatus(),
        c.getExcludedTopicsNote(),
        c.getEstimatedReadingMinutes(),
        c.getEstimatedPracticeMinutes(),
        c.getWeightageMarks(),
        topicCount,
        completedTopicCount,
        questionCount
    );
  }

  public SyllabusTopicDto toTopicDto(SyllabusTopic t, boolean completed) {
    return new SyllabusTopicDto(
        t.getId(),
        t.getChapter().getId(),
        t.getUnitTitle(),
        t.getTopicTitle(),
        t.getSubtopicTitle(),
        t.getLearningObjective(),
        t.isResourceMapped(),
        t.isHasDiagram(),
        t.isHasExample(),
        t.isHasQuestion(),
        t.getVerificationStatus(),
        t.getDisplayOrder(),
        completed
    );
  }

  public ChapterNoteDto toChapterNoteDto(ChapterNote note) {
    return new ChapterNoteDto(
        readMap(note.getSec1OverviewJson()),
        note.getSec2TheoryHtml(),
        readListOfMaps(note.getSec3VisualsJson()),
        readListOfMaps(note.getSec4FormulaeJson()),
        readListOfMaps(note.getSec5SolvedExamplesJson()),
        readMap(note.getSec6ExamPrepJson()),
        note.getSec7PracticeSummary(),
        note.getSec8AnswerKeyNotes(),
        readMap(note.getSec9RevisionJson()),
        note.getUpdatedAt()
    );
  }

  public QuestionDto toQuestionDto(Question q) {
    return new QuestionDto(
        q.getId(),
        q.getChapter().getId(),
        q.getChapter().getTitle(),
        q.getChapter().getSubject().getCode(),
        q.getChapter().getSubject().getName(),
        q.getTopic() != null ? q.getTopic().getId() : null,
        q.getTopic() != null ? q.getTopic().getTopicTitle() : q.getChapter().getUnitName(),
        q.getQuestionType().name(),
        q.getDifficulty().name(),
        q.getUsageMode().name(),
        q.getPromptText(),
        q.getDiagramSvg(),
        readStringList(q.getOptionsJson()),
        q.getCorrectAnswer(),
        q.getAnswerUnit(),
        readListOfStringMaps(q.getSolutionStepsJson()),
        readStringList(q.getMarkingPointsJson()),
        q.getMarks(),
        q.isVerified2027()
    );
  }

  public ExamQuestionView toExamQuestionView(Question q) {
    return new ExamQuestionView(
        q.getId(),
        q.getQuestionType().name(),
        q.getDifficulty().name(),
        q.getTopic() != null ? q.getTopic().getTopicTitle() : q.getChapter().getTitle(),
        q.getPromptText(),
        q.getDiagramSvg(),
        readStringList(q.getOptionsJson()),
        q.getAnswerUnit(),
        q.getMarks()
    );
  }

  public BookmarkDto toBookmarkDto(StudentBookmark b) {
    return new BookmarkDto(
        b.getId(),
        b.getChapter().getId(),
        b.getChapter().getTitle(),
        b.getChapter().getSubject().getName(),
        b.getSectionKey(),
        b.getTitle(),
        b.getHighlightText(),
        b.getNoteComment(),
        b.getCreatedAt()
    );
  }

  public ExamResultDto toExamResultDto(ExamAttempt attempt, List<ExamAnswer> answers) {
    List<AnswerReviewDto> reviewDtos = answers.stream().map(a -> new AnswerReviewDto(
        a.getQuestion().getId(),
        a.getQuestion().getQuestionType().name(),
        a.getQuestion().getTopic() != null ? a.getQuestion().getTopic().getTopicTitle() : attempt.getExamTitle(),
        a.getQuestion().getPromptText(),
        a.getStudentAnswer(),
        a.getQuestion().getCorrectAnswer(),
        a.isCorrect(),
        a.getMarksAwarded(),
        a.getMaxMarks(),
        a.getEvaluationFeedback(),
        readListOfStringMaps(a.getQuestion().getSolutionStepsJson()),
        readStringList(a.getQuestion().getMarkingPointsJson())
    )).toList();

    return new ExamResultDto(
        attempt.getId(),
        attempt.getMarksheetNumber(),
        attempt.getUser().getFullName(),
        attempt.getUser().getEmail(),
        attempt.getUser().getSchoolName(),
        attempt.getSubject() != null ? attempt.getSubject().getName() : "Mixed Subjects",
        attempt.getChapter() != null ? attempt.getChapter().getTitle() : "Comprehensive Assessment",
        attempt.getExamTitle(),
        attempt.getExamMode().name(),
        attempt.getTotalMarks(),
        attempt.getObtainedMarks(),
        attempt.getPercentage(),
        attempt.getGrade(),
        attempt.getDurationSecondsTaken(),
        attempt.getStatus().name(),
        readStringList(attempt.getWeakTopicsJson()),
        readStringList(attempt.getRecommendationsJson()),
        attempt.isEmailedToStudent(),
        attempt.getEmailedAt(),
        attempt.getSubmittedAt(),
        reviewDtos
    );
  }

  public StudyPlanDto toStudyPlanDto(StudyPlan plan, List<TimetableSlot> slots) {
    long daysLeft = Math.max(0, ChronoUnit.DAYS.between(LocalDate.now(), plan.getTargetExamDate()));
    List<TimetableSlotDto> slotDtos = slots.stream().map(s -> new TimetableSlotDto(
        s.getId(),
        s.getDayOfWeek(),
        s.getSlotOrder(),
        s.getStartTime(),
        s.getEndTime(),
        s.getSubjectCode(),
        s.getActivityType(),
        s.getTitle(),
        s.getChapterFocus(),
        s.isCompletedThisWeek()
    )).toList();

    return new StudyPlanDto(
        plan.getId(),
        plan.getTargetExamDate(),
        daysLeft,
        plan.getDailyLectureHours(),
        plan.getStudyDaysPerWeek(),
        plan.getWeeklyHoursTotal(),
        plan.getPhysicsRemainingPct(),
        plan.getChemistryRemainingPct(),
        plan.getMathematicsRemainingPct(),
        readDoubleMap(plan.getSubjectAllocationsJson()),
        slotDtos,
        plan.getUpdatedAt()
    );
  }

  public SupportTicketDto toSupportTicketDto(SupportTicket t) {
    return new SupportTicketDto(
        t.getId(),
        t.getName(),
        t.getEmail(),
        t.getCategory(),
        t.getSubject(),
        t.getMessage(),
        t.getStatus(),
        t.getCreatedAt()
    );
  }

  public EmailLogDto toEmailLogDto(EmailDeliveryLog e) {
    return new EmailLogDto(
        e.getId(),
        e.getRecipientEmail(),
        e.getEmailType(),
        e.getSubject(),
        e.getBodyPreview(),
        e.isHasPdfAttachment(),
        e.getDeliveryStatus(),
        e.getCreatedAt()
    );
  }

  public String writeJson(Object value) {
    try {
      return objectMapper.writeValueAsString(value);
    } catch (Exception e) {
      throw new IllegalStateException("JSON serialization error", e);
    }
  }

  public Map<String, Object> readMap(String json) {
    if (json == null || json.isBlank()) return Map.of();
    try {
      return objectMapper.readValue(json, new TypeReference<LinkedHashMap<String, Object>>() {});
    } catch (Exception e) {
      return Map.of();
    }
  }

  public Map<String, Double> readDoubleMap(String json) {
    if (json == null || json.isBlank()) return Map.of();
    try {
      return objectMapper.readValue(json, new TypeReference<LinkedHashMap<String, Double>>() {});
    } catch (Exception e) {
      return Map.of();
    }
  }

  public List<Map<String, Object>> readListOfMaps(String json) {
    if (json == null || json.isBlank()) return List.of();
    try {
      return objectMapper.readValue(json, new TypeReference<List<Map<String, Object>>>() {});
    } catch (Exception e) {
      return List.of();
    }
  }

  public List<Map<String, String>> readListOfStringMaps(String json) {
    if (json == null || json.isBlank()) return List.of();
    try {
      return objectMapper.readValue(json, new TypeReference<List<Map<String, String>>>() {});
    } catch (Exception e) {
      return List.of();
    }
  }

  public List<String> readStringList(String json) {
    if (json == null || json.isBlank()) return List.of();
    try {
      return objectMapper.readValue(json, new TypeReference<List<String>>() {});
    } catch (Exception e) {
      return List.of();
    }
  }
}
