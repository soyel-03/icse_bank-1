package com.icsebank.service;

import com.icsebank.dto.ExamAndPlannerDtos.*;
import com.icsebank.entity.*;
import com.icsebank.exception.ApiException;
import com.icsebank.exception.ResourceNotFoundException;
import com.icsebank.mapper.AcademicMapper;
import com.icsebank.repository.*;
import com.icsebank.storage.StorageService;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ExamService {

  private static final Pattern NUMBER_PATTERN = Pattern.compile("[-+]?\\d*\\.?\\d+");

  private final QuestionRepository questionRepository;
  private final ChapterRepository chapterRepository;
  private final SubjectRepository subjectRepository;
  private final ExamAttemptRepository attemptRepository;
  private final ExamAnswerRepository answerRepository;
  private final UserRepository userRepository;
  private final PdfService pdfService;
  private final EmailService emailService;
  private final StorageService storageService;
  private final AcademicMapper mapper;

  public ExamService(
      QuestionRepository questionRepository,
      ChapterRepository chapterRepository,
      SubjectRepository subjectRepository,
      ExamAttemptRepository attemptRepository,
      ExamAnswerRepository answerRepository,
      UserRepository userRepository,
      PdfService pdfService,
      EmailService emailService,
      StorageService storageService,
      AcademicMapper mapper) {
    this.questionRepository = questionRepository;
    this.chapterRepository = chapterRepository;
    this.subjectRepository = subjectRepository;
    this.attemptRepository = attemptRepository;
    this.answerRepository = answerRepository;
    this.userRepository = userRepository;
    this.pdfService = pdfService;
    this.emailService = emailService;
    this.storageService = storageService;
    this.mapper = mapper;
  }

  @Transactional
  public ExamSessionDto startExam(String userEmail, StartExamRequest req) {
    User user = requireUser(userEmail);
    ExamMode mode = ExamMode.valueOf(req.examMode().toUpperCase());
    int count = req.questionCount() != null ? req.questionCount() : 10;

    Chapter chapter = req.chapterId() != null
        ? chapterRepository.findByIdWithSubject(req.chapterId())
            .orElseThrow(() -> new ResourceNotFoundException("Chapter not found"))
        : null;

    Subject subject = chapter != null ? chapter.getSubject()
        : (req.subjectId() != null
            ? subjectRepository.findById(req.subjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"))
            : null);

    List<Question> pool;
    if (chapter != null) {
      pool = new ArrayList<>(questionRepository.findByChapterIdWithContext(chapter.getId()));
    } else if (subject != null) {
      pool = new ArrayList<>(questionRepository.findBySubjectSlugWithContext(subject.getSlug()));
    } else {
      pool = new ArrayList<>(questionRepository.findAll());
    }

    pool = pool.stream()
        .filter(q -> q.getUsageMode() == UsageMode.EXAM || q.getUsageMode() == UsageMode.BOTH)
        .collect(java.util.stream.Collectors.toCollection(ArrayList::new));

    if (pool.isEmpty()) {
      throw new ApiException(HttpStatus.BAD_REQUEST, "No exam questions available for the selected scope yet.");
    }

    Collections.shuffle(pool);
    List<Question> selected = pool.subList(0, Math.min(count, pool.size()));
    double totalMarks = selected.stream().mapToDouble(Question::getMarks).sum();
    int timeLimitSeconds = Math.max(300, selected.size() * 120);

    String title = chapter != null
        ? chapter.getSubject().getName() + " — " + chapter.getTitle() + " (" + modeLabel(mode) + ")"
        : (subject != null ? subject.getName() + " Full " + modeLabel(mode) : "ICSE 2027 Combined " + modeLabel(mode));

    ExamAttempt attempt = new ExamAttempt();
    attempt.setUser(user);
    attempt.setSubject(subject);
    attempt.setChapter(chapter);
    attempt.setExamTitle(title);
    attempt.setExamMode(mode);
    attempt.setTotalMarks(totalMarks);
    attempt.setObtainedMarks(0);
    attempt.setPercentage(0);
    attempt.setTimeLimitSeconds(timeLimitSeconds);
    attempt.setStatus(AttemptStatus.IN_PROGRESS);
    attempt.setMarksheetNumber("ICSE27-" + System.currentTimeMillis() + "-" + user.getId());

    ExamAttempt savedAttempt = attemptRepository.save(attempt);

    List<ExamAnswer> placeholders = selected.stream().map(q -> {
      ExamAnswer ans = new ExamAnswer();
      ans.setAttempt(savedAttempt);
      ans.setQuestion(q);
      ans.setMaxMarks(q.getMarks());
      ans.setMarksAwarded(0);
      ans.setCorrect(false);
      return ans;
    }).toList();
    answerRepository.saveAll(placeholders);

    return new ExamSessionDto(
        savedAttempt.getId(),
        savedAttempt.getMarksheetNumber(),
        savedAttempt.getExamTitle(),
        savedAttempt.getExamMode().name(),
        savedAttempt.getTotalMarks(),
        savedAttempt.getTimeLimitSeconds(),
        savedAttempt.getStartedAt(),
        selected.stream().map(mapper::toExamQuestionView).toList()
    );
  }

  @Transactional
  public ExamResultDto submitExam(String userEmail, Long attemptId, SubmitExamRequest req) {
    User user = requireUser(userEmail);
    ExamAttempt attempt = attemptRepository.findByIdWithDetails(attemptId)
        .orElseThrow(() -> new ResourceNotFoundException("Exam attempt not found"));

    if (!attempt.getUser().getId().equals(user.getId())) {
      throw new ApiException(HttpStatus.FORBIDDEN, "You cannot submit another student's exam attempt.");
    }
    if (attempt.getStatus() == AttemptStatus.EVALUATED) {
      return mapper.toExamResultDto(attempt, answerRepository.findByAttemptIdWithQuestion(attemptId));
    }

    Map<Long, String> submittedByQ = new HashMap<>();
    for (AnswerSubmission sub : req.answers()) {
      submittedByQ.put(sub.questionId(), sub.answer() == null ? "" : sub.answer().trim());
    }

    List<ExamAnswer> answers = answerRepository.findByAttemptIdWithQuestion(attemptId);
    double totalObtained = 0;
    Map<String, double[]> topicScores = new LinkedHashMap<>();

    for (ExamAnswer ans : answers) {
      Question q = ans.getQuestion();
      String studentResp = submittedByQ.getOrDefault(q.getId(), "");
      ans.setStudentAnswer(studentResp);

      EvaluationOutcome outcome = evaluateQuestion(q, studentResp);
      ans.setMarksAwarded(outcome.marksAwarded());
      ans.setCorrect(outcome.correct());
      ans.setEvaluationFeedback(outcome.feedback());
      totalObtained += outcome.marksAwarded();

      String topicName = q.getTopic() != null ? q.getTopic().getTopicTitle() : q.getChapter().getTitle();
      topicScores.computeIfAbsent(topicName, k -> new double[]{0, 0});
      topicScores.get(topicName)[0] += outcome.marksAwarded();
      topicScores.get(topicName)[1] += q.getMarks();
    }
    answerRepository.saveAll(answers);

    double totalMarks = Math.max(1.0, attempt.getTotalMarks());
    double pct = Math.round((totalObtained * 1000.0) / totalMarks) / 10.0;

    List<String> weakTopics = new ArrayList<>();
    List<String> recommendations = new ArrayList<>();
    for (Map.Entry<String, double[]> entry : topicScores.entrySet()) {
      double topicPct = entry.getValue()[1] > 0 ? (entry.getValue()[0] * 100.0 / entry.getValue()[1]) : 100.0;
      if (topicPct < 60.0) {
        weakTopics.add(entry.getKey() + " (" + Math.round(topicPct) + "% accuracy)");
        recommendations.add("Revisit Complete Notes & Solved Examples for '" + entry.getKey()
            + "' and solve 5 intermediate practice questions.");
      }
    }
    if (recommendations.isEmpty()) {
      recommendations.add("Excellent accuracy! Attempt an Advanced / HOTS timed mock set to push towards 95%+.");
    }

    attempt.setObtainedMarks(Math.round(totalObtained * 10.0) / 10.0);
    attempt.setPercentage(pct);
    attempt.setGrade(computeIcseGrade(pct));
    attempt.setDurationSecondsTaken(Math.min(attempt.getTimeLimitSeconds(), req.durationSecondsTaken()));
    attempt.setStatus(AttemptStatus.EVALUATED);
    attempt.setSubmittedAt(LocalDateTime.now());
    attempt.setWeakTopicsJson(mapper.writeJson(weakTopics));
    attempt.setRecommendationsJson(mapper.writeJson(recommendations));

    ExamAttempt saved = attemptRepository.save(attempt);
    ExamResultDto resultDto = mapper.toExamResultDto(saved, answers);

    byte[] pdfBytes = pdfService.generateMarksheetPdf(resultDto);
    storageService.storeBytes("marksheets", saved.getMarksheetNumber() + ".pdf", pdfBytes);

    if (req.sendEmailReport() && user.isGmailNotificationsEnabled()) {
      emailService.sendExamMarksheetEmail(user, saved, pdfBytes);
      saved.setEmailedToStudent(true);
      saved.setEmailedAt(LocalDateTime.now());
      attemptRepository.save(saved);
      resultDto = mapper.toExamResultDto(saved, answers);
    }

    return resultDto;
  }

  @Transactional(readOnly = true)
  public ExamResultDto getExamResult(String userEmail, Long attemptId) {
    User user = requireUser(userEmail);
    ExamAttempt attempt = attemptRepository.findByIdWithDetails(attemptId)
        .orElseThrow(() -> new ResourceNotFoundException("Exam attempt not found"));
    if (!attempt.getUser().getId().equals(user.getId()) && user.getRole() != Role.ADMIN) {
      throw new ApiException(HttpStatus.FORBIDDEN, "Access denied to this exam result.");
    }
    return mapper.toExamResultDto(attempt, answerRepository.findByAttemptIdWithQuestion(attemptId));
  }

  @Transactional(readOnly = true)
  public List<ExamResultDto> listMyAttempts(String userEmail) {
    User user = requireUser(userEmail);
    return attemptRepository.findByUserIdOrderByStartedAtDesc(user.getId()).stream()
        .filter(a -> a.getStatus() == AttemptStatus.EVALUATED)
        .map(a -> mapper.toExamResultDto(a, answerRepository.findByAttemptIdWithQuestion(a.getId())))
        .toList();
  }

  @Transactional
  public byte[] getOrGenerateMarksheetPdf(String userEmail, Long attemptId) {
    ExamResultDto result = getExamResult(userEmail, attemptId);
    byte[] pdf = pdfService.generateMarksheetPdf(result);
    storageService.storeBytes("marksheets", result.marksheetNumber() + ".pdf", pdf);
    return pdf;
  }

  @Transactional
  public ExamResultDto emailMarksheetToStudent(String userEmail, Long attemptId) {
    User user = requireUser(userEmail);
    ExamAttempt attempt = attemptRepository.findByIdWithDetails(attemptId)
        .orElseThrow(() -> new ResourceNotFoundException("Exam attempt not found"));
    if (!attempt.getUser().getId().equals(user.getId()) && user.getRole() != Role.ADMIN) {
      throw new ApiException(HttpStatus.FORBIDDEN, "Access denied.");
    }
    List<ExamAnswer> answers = answerRepository.findByAttemptIdWithQuestion(attemptId);
    ExamResultDto resultDto = mapper.toExamResultDto(attempt, answers);
    byte[] pdf = pdfService.generateMarksheetPdf(resultDto);
    emailService.sendExamMarksheetEmail(attempt.getUser(), attempt, pdf);
    attempt.setEmailedToStudent(true);
    attempt.setEmailedAt(LocalDateTime.now());
    attemptRepository.save(attempt);
    return mapper.toExamResultDto(attempt, answers);
  }

  private EvaluationOutcome evaluateQuestion(Question q, String rawStudentAnswer) {
    if (rawStudentAnswer == null || rawStudentAnswer.isBlank()) {
      return new EvaluationOutcome(false, 0.0, "No answer submitted. Expected: " + q.getCorrectAnswer());
    }

    String normalized = rawStudentAnswer.trim().toLowerCase();
    String expected = q.getCorrectAnswer().trim().toLowerCase();

    if (q.getQuestionType() == QuestionType.MCQ) {
      boolean match = normalized.equals(expected);
      return match
          ? new EvaluationOutcome(true, q.getMarks(), "Correct option selected.")
          : new EvaluationOutcome(false, 0.0, "Incorrect. Expected answer: " + q.getCorrectAnswer());
    }

    if (q.getQuestionType() == QuestionType.NUMERICAL && q.getNumericAnswer() != null) {
      Matcher matcher = NUMBER_PATTERN.matcher(normalized.replace(",", ""));
      if (matcher.find()) {
        double parsed = Double.parseDouble(matcher.group());
        double tol = q.getNumericTolerance() != null ? q.getNumericTolerance() : 0.05;
        if (Math.abs(parsed - q.getNumericAnswer()) <= tol) {
          return new EvaluationOutcome(true, q.getMarks(),
              "Numerically accurate" + (q.getAnswerUnit() != null ? " (unit: " + q.getAnswerUnit() + ")." : "."));
        }
      }
      return new EvaluationOutcome(false, 0.0,
          "Numerical mismatch. Expected " + q.getCorrectAnswer()
              + (q.getAnswerUnit() != null ? " (" + q.getAnswerUnit() + ")" : ""));
    }

    if (normalized.equals(expected) || normalized.contains(expected)) {
      return new EvaluationOutcome(true, q.getMarks(), "Full marks awarded — matches key concept.");
    }

    List<String> keywords = mapper.readStringList(q.getAcceptableKeywordsJson());
    if (!keywords.isEmpty()) {
      long matchedCount = keywords.stream()
          .filter(kw -> normalized.contains(kw.toLowerCase()))
          .count();
      if (matchedCount > 0) {
        double ratio = (double) matchedCount / keywords.size();
        double awarded = Math.round((q.getMarks() * ratio) * 2.0) / 2.0;
        if (awarded >= q.getMarks() * 0.8) {
          return new EvaluationOutcome(true, q.getMarks(),
              "Full marks: covered " + matchedCount + "/" + keywords.size() + " key marking points.");
        }
        if (awarded > 0) {
          return new EvaluationOutcome(false, awarded,
              "Partial credit (" + matchedCount + "/" + keywords.size() + " key terms). Review full marking points.");
        }
      }
    }

    return new EvaluationOutcome(false, 0.0,
        "Key ICSE marking points missing. Expected: " + q.getCorrectAnswer());
  }

  private String computeIcseGrade(double pct) {
    if (pct >= 90) return "A1";
    if (pct >= 80) return "A2";
    if (pct >= 70) return "B1";
    if (pct >= 60) return "B2";
    if (pct >= 50) return "C1";
    if (pct >= 35) return "D";
    return "E";
  }

  private String modeLabel(ExamMode mode) {
    return switch (mode) {
      case CHAPTER_TEST -> "Chapter Test";
      case SUBJECT_MOCK -> "Subject Mock Exam";
      case WEEKLY_ASSESSMENT -> "Weekly Assessment";
    };
  }

  private User requireUser(String email) {
    return userRepository.findByEmailIgnoreCase(email)
        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
  }

  private record EvaluationOutcome(boolean correct, double marksAwarded, String feedback) {}
}
