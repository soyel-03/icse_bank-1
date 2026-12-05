package com.icsebank.service;

import com.icsebank.dto.AcademicDtos.QuestionDto;
import com.icsebank.dto.AdminAndSupportDtos.*;
import com.icsebank.entity.*;
import com.icsebank.exception.ResourceNotFoundException;
import com.icsebank.mapper.AcademicMapper;
import com.icsebank.repository.*;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminAndSupportService {

  private final ChapterRepository chapterRepository;
  private final SyllabusTopicRepository topicRepository;
  private final QuestionRepository questionRepository;
  private final UserRepository userRepository;
  private final ExamAttemptRepository attemptRepository;
  private final SupportTicketRepository ticketRepository;
  private final EmailDeliveryLogRepository emailLogRepository;
  private final AcademicMapper mapper;

  public AdminAndSupportService(
      ChapterRepository chapterRepository,
      SyllabusTopicRepository topicRepository,
      QuestionRepository questionRepository,
      UserRepository userRepository,
      ExamAttemptRepository attemptRepository,
      SupportTicketRepository ticketRepository,
      EmailDeliveryLogRepository emailLogRepository,
      AcademicMapper mapper) {
    this.chapterRepository = chapterRepository;
    this.topicRepository = topicRepository;
    this.questionRepository = questionRepository;
    this.userRepository = userRepository;
    this.attemptRepository = attemptRepository;
    this.ticketRepository = ticketRepository;
    this.emailLogRepository = emailLogRepository;
    this.mapper = mapper;
  }

  @Transactional(readOnly = true)
  public AdminSyllabusCoverageDto getSyllabusCoverage() {
    List<Chapter> chapters = chapterRepository.findAllWithSubjectOrdered();
    List<SyllabusTopic> allTopics = topicRepository.findAll();

    long completedChapters = chapters.stream()
        .filter(c -> "COMPLETE".equalsIgnoreCase(c.getCompletenessStatus()))
        .count();
    long underDevChapters = chapters.size() - completedChapters;

    long notCovered = allTopics.stream().filter(t -> !t.isResourceMapped()).count();
    long awaitingReview = allTopics.stream().filter(t -> "AWAITING_REVIEW".equalsIgnoreCase(t.getVerificationStatus())).count();
    long missingDiagrams = allTopics.stream().filter(t -> !t.isHasDiagram()).count();
    long missingExamples = allTopics.stream().filter(t -> !t.isHasExample()).count();
    long missingQuestions = allTopics.stream().filter(t -> !t.isHasQuestion()).count();
    long awaitingVerification = allTopics.stream().filter(t -> "AWAITING_VERIFICATION".equalsIgnoreCase(t.getVerificationStatus())).count();

    List<ChapterChecklistDto> checklists = chapters.stream().map(ch -> {
      List<SyllabusTopic> chTopics = topicRepository.findByChapterIdOrderByDisplayOrderAsc(ch.getId());
      return new ChapterChecklistDto(
          ch.getId(),
          ch.getSubject().getCode(),
          ch.getSubject().getName(),
          ch.getChapterNumber(),
          ch.getTitle(),
          ch.getSyllabusStatus(),
          ch.getCompletenessStatus(),
          ch.isHasTheory(),
          ch.isHasDiagrams(),
          ch.isHasFormulae(),
          ch.isHasSolvedExamples(),
          ch.isHasPracticeQuestions(),
          ch.isHasExamQuestions(),
          ch.isHasRevision(),
          ch.isAcademicReviewed(),
          chTopics.size(),
          chTopics.stream().filter(t -> !t.isHasDiagram()).count(),
          chTopics.stream().filter(t -> !t.isHasExample()).count(),
          chTopics.stream().filter(t -> !t.isHasQuestion()).count(),
          chTopics.stream().filter(t -> "AWAITING_REVIEW".equalsIgnoreCase(t.getVerificationStatus())).count(),
          chTopics.stream().filter(t -> "AWAITING_VERIFICATION".equalsIgnoreCase(t.getVerificationStatus())).count(),
          questionRepository.countByChapterId(ch.getId())
      );
    }).toList();

    return new AdminSyllabusCoverageDto(
        chapters.size(),
        completedChapters,
        underDevChapters,
        allTopics.size(),
        notCovered,
        awaitingReview,
        missingDiagrams,
        missingExamples,
        missingQuestions,
        awaitingVerification,
        questionRepository.count(),
        userRepository.count(),
        attemptRepository.count(),
        checklists
    );
  }

  @Transactional
  public ChapterChecklistDto updateChapterStatus(Long chapterId, UpdateChapterStatusRequest req) {
    Chapter ch = chapterRepository.findByIdWithSubject(chapterId)
        .orElseThrow(() -> new ResourceNotFoundException("Chapter not found"));

    boolean allReady = req.hasTheory() && req.hasDiagrams() && req.hasFormulae()
        && req.hasSolvedExamples() && req.hasPracticeQuestions()
        && req.hasExamQuestions() && req.hasRevision() && req.academicReviewed();

    ch.setSyllabusStatus(req.syllabusStatus());
    ch.setCompletenessStatus(allReady ? req.completenessStatus() : "IN_PROGRESS");
    ch.setHasTheory(req.hasTheory());
    ch.setHasDiagrams(req.hasDiagrams());
    ch.setHasFormulae(req.hasFormulae());
    ch.setHasSolvedExamples(req.hasSolvedExamples());
    ch.setHasPracticeQuestions(req.hasPracticeQuestions());
    ch.setHasExamQuestions(req.hasExamQuestions());
    ch.setHasRevision(req.hasRevision());
    ch.setAcademicReviewed(req.academicReviewed());

    Chapter saved = chapterRepository.save(ch);
    List<SyllabusTopic> chTopics = topicRepository.findByChapterIdOrderByDisplayOrderAsc(saved.getId());
    return new ChapterChecklistDto(
        saved.getId(), saved.getSubject().getCode(), saved.getSubject().getName(),
        saved.getChapterNumber(), saved.getTitle(), saved.getSyllabusStatus(), saved.getCompletenessStatus(),
        saved.isHasTheory(), saved.isHasDiagrams(), saved.isHasFormulae(),
        saved.isHasSolvedExamples(), saved.isHasPracticeQuestions(), saved.isHasExamQuestions(),
        saved.isHasRevision(), saved.isAcademicReviewed(), chTopics.size(),
        chTopics.stream().filter(t -> !t.isHasDiagram()).count(),
        chTopics.stream().filter(t -> !t.isHasExample()).count(),
        chTopics.stream().filter(t -> !t.isHasQuestion()).count(),
        chTopics.stream().filter(t -> "AWAITING_REVIEW".equalsIgnoreCase(t.getVerificationStatus())).count(),
        chTopics.stream().filter(t -> "AWAITING_VERIFICATION".equalsIgnoreCase(t.getVerificationStatus())).count(),
        questionRepository.countByChapterId(saved.getId())
    );
  }

  @Transactional
  public QuestionDto createQuestion(CreateQuestionRequest req) {
    Chapter chapter = chapterRepository.findByIdWithSubject(req.chapterId())
        .orElseThrow(() -> new ResourceNotFoundException("Chapter not found"));
    SyllabusTopic topic = req.topicId() != null
        ? topicRepository.findById(req.topicId()).orElse(null)
        : null;

    Question q = new Question();
    q.setChapter(chapter);
    q.setTopic(topic);
    q.setQuestionType(QuestionType.valueOf(req.questionType().toUpperCase()));
    q.setDifficulty(Difficulty.valueOf(req.difficulty().toUpperCase()));
    q.setUsageMode(UsageMode.valueOf(req.usageMode().toUpperCase()));
    q.setPromptText(req.promptText().trim());
    q.setOptionsJson(mapper.writeJson(req.options() != null ? req.options() : List.of()));
    q.setCorrectAnswer(req.correctAnswer().trim());
    q.setAcceptableKeywordsJson(mapper.writeJson(req.acceptableKeywords() != null ? req.acceptableKeywords() : List.of()));
    q.setNumericAnswer(req.numericAnswer());
    q.setNumericTolerance(req.numericTolerance());
    q.setAnswerUnit(req.answerUnit());
    q.setMarks(req.marks());
    q.setSolutionStepsJson(mapper.writeJson(List.of(Map.of("label", "Step-by-Step Solution", "detail", req.explanationStep().trim()))));
    q.setMarkingPointsJson(mapper.writeJson(List.of("Accurate formula/method", "Correct final answer with unit")));
    q.setVerified2027(true);

    return mapper.toQuestionDto(questionRepository.save(q));
  }

  @Transactional
  public SupportTicketDto submitSupportTicket(String optionalEmail, SupportTicketRequest req) {
    SupportTicket ticket = new SupportTicket();
    if (optionalEmail != null && !optionalEmail.isBlank() && !"anonymousUser".equals(optionalEmail)) {
      userRepository.findByEmailIgnoreCase(optionalEmail).ifPresent(ticket::setUser);
    }
    ticket.setName(req.name().trim());
    ticket.setEmail(req.email().trim().toLowerCase());
    ticket.setCategory(req.category().trim());
    ticket.setSubject(req.subject().trim());
    ticket.setMessage(req.message().trim());
    ticket.setStatus("OPEN");
    return mapper.toSupportTicketDto(ticketRepository.save(ticket));
  }

  @Transactional(readOnly = true)
  public List<SupportTicketDto> listSupportTickets() {
    return ticketRepository.findAllByOrderByCreatedAtDesc().stream()
        .map(mapper::toSupportTicketDto)
        .toList();
  }

  @Transactional(readOnly = true)
  public List<EmailLogDto> listRecentEmailLogs() {
    return emailLogRepository.findTop50ByOrderByCreatedAtDesc().stream()
        .map(mapper::toEmailLogDto)
        .toList();
  }
}
