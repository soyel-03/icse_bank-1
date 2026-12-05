package com.icsebank.seed;

import com.icsebank.dto.ExamAndPlannerDtos.StudyPlanRequest;
import com.icsebank.entity.*;
import com.icsebank.mapper.AcademicMapper;
import com.icsebank.repository.*;
import com.icsebank.service.PlannerAndAnalyticsService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Idempotently populates all 36 chapter notes, question bank, demo student/admin accounts,
 * leaderboard peers, and starter study plan/attempt on startup.
 */
@Component
public class AcademicContentSeeder implements ApplicationRunner {

  private static final Logger log = LoggerFactory.getLogger(AcademicContentSeeder.class);

  private final ChapterRepository chapterRepository;
  private final SyllabusTopicRepository topicRepository;
  private final ChapterNoteRepository noteRepository;
  private final QuestionRepository questionRepository;
  private final UserRepository userRepository;
  private final StudentTopicProgressRepository progressRepository;
  private final ExamAttemptRepository attemptRepository;
  private final ExamAnswerRepository answerRepository;
  private final PlannerAndAnalyticsService plannerService;
  private final PasswordEncoder passwordEncoder;
  private final AcademicMapper mapper;

  public AcademicContentSeeder(
      ChapterRepository chapterRepository,
      SyllabusTopicRepository topicRepository,
      ChapterNoteRepository noteRepository,
      QuestionRepository questionRepository,
      UserRepository userRepository,
      StudentTopicProgressRepository progressRepository,
      ExamAttemptRepository attemptRepository,
      ExamAnswerRepository answerRepository,
      PlannerAndAnalyticsService plannerService,
      PasswordEncoder passwordEncoder,
      AcademicMapper mapper) {
    this.chapterRepository = chapterRepository;
    this.topicRepository = topicRepository;
    this.noteRepository = noteRepository;
    this.questionRepository = questionRepository;
    this.userRepository = userRepository;
    this.progressRepository = progressRepository;
    this.attemptRepository = attemptRepository;
    this.answerRepository = answerRepository;
    this.plannerService = plannerService;
    this.passwordEncoder = passwordEncoder;
    this.mapper = mapper;
  }

  @Override
  @Transactional
  public void run(ApplicationArguments args) {
    seedChapterNotesAndQuestions();
    seedUsersAndSampleActivity();
  }

  private void seedChapterNotesAndQuestions() {
    List<Chapter> chapters = chapterRepository.findAllWithSubjectOrdered();
    int notesCreated = 0;
    int questionsCreated = 0;

    for (Chapter ch : chapters) {
      List<SyllabusTopic> topics = topicRepository.findByChapterIdOrderByDisplayOrderAsc(ch.getId());
      if (!noteRepository.existsByChapterId(ch.getId())) {
        ChapterNote note = new ChapterNote();
        String code = ch.getSubject().getCode();
        switch (code) {
          case "PHY" -> PhysicsContentPack.buildNoteForChapter(ch, note, topics);
          case "CHEM" -> ChemistryContentPack.buildNoteForChapter(ch, note, topics);
          default -> MathematicsContentPack.buildNoteForChapter(ch, note, topics);
        }
        noteRepository.save(note);
        notesCreated++;
      }

      if (questionRepository.countByChapterId(ch.getId()) == 0) {
        List<Question> qs = QuestionBankPack.buildQuestionsForChapter(ch, topics);
        questionRepository.saveAll(qs);
        questionsCreated += qs.size();
      }
    }

    if (notesCreated > 0 || questionsCreated > 0) {
      log.info("Seeded {} chapter notes and {} verified ICSE 2027 questions.", notesCreated, questionsCreated);
    }
  }

  private void seedUsersAndSampleActivity() {
    if (userRepository.count() > 0) return;

    User admin = createVerifiedUser("Dr. Meera Iyer", "Academic Admin", "admin@icsebank.edu",
        "Admin@2027", Role.ADMIN, "ICSE BANK Academic Board", 100, 14, false);
    User arjun = createVerifiedUser("Arjun Mehta", "Arjun M.", "arjun.mehta@icsebank.edu",
        "Student@2027", Role.STUDENT, "St. Xavier's Collegiate School", 96, 9, false);
    User ananya = createVerifiedUser("Ananya Sen", "Ananya S.", "ananya.sen@icsebank.edu",
        "Student@2027", Role.STUDENT, "La Martiniere for Girls", 98, 16, false);
    User rohan = createVerifiedUser("Rohan Kapoor", "Rohan K.", "rohan.kapoor@icsebank.edu",
        "Student@2027", Role.STUDENT, "Cathedral & John Connon", 95, 11, true);
    User diya = createVerifiedUser("Diya Sharma", "Diya S.", "diya.sharma@icsebank.edu",
        "Student@2027", Role.STUDENT, "Bishop Cotton School", 94, 7, false);

    userRepository.saveAll(List.of(admin, arjun, ananya, rohan, diya));

    // Seed topic completions & evaluated attempts so leaderboard & analytics are immediately informative
    List<SyllabusTopic> allTopics = topicRepository.findAll();
    markTopicsDone(ananya, allTopics, 18);
    markTopicsDone(arjun, allTopics, 10);
    markTopicsDone(rohan, allTopics, 12);
    markTopicsDone(diya, allTopics, 8);

    List<Chapter> chapters = chapterRepository.findAllWithSubjectOrdered();
    Chapter phyCh1 = chapters.stream().filter(c -> "phy-force-work-energy".equals(c.getSlug())).findFirst().orElse(chapters.get(0));
    Chapter chemCh1 = chapters.stream().filter(c -> "chem-periodic-table".equals(c.getSlug())).findFirst().orElse(chapters.get(0));
    Chapter mathCh1 = chapters.stream().filter(c -> "math-gst".equals(c.getSlug())).findFirst().orElse(chapters.get(0));

    createSampleAttempt(ananya, phyCh1, 94.0, "A1", "ICSE27-SEED-101");
    createSampleAttempt(rohan, chemCh1, 88.0, "A2", "ICSE27-SEED-102");
    createSampleAttempt(arjun, phyCh1, 82.0, "A2", "ICSE27-SEED-103");
    createSampleAttempt(arjun, mathCh1, 90.0, "A1", "ICSE27-SEED-104");
    createSampleAttempt(diya, chemCh1, 79.0, "B1", "ICSE27-SEED-105");

    plannerService.generateOrUpdateStudyPlan(
        arjun.getEmail(),
        new StudyPlanRequest(LocalDate.of(2027, 2, 22), 3.0, 6, 70, 65, 75)
    );
    log.info("Seeded verified demo student (arjun.mehta@icsebank.edu / Student@2027) and admin (admin@icsebank.edu / Admin@2027).");
  }

  private User createVerifiedUser(String fullName, String displayName, String email, String rawPass,
      Role role, String school, int targetPct, int streak, boolean pseudonymous) {
    User u = new User();
    u.setFullName(fullName);
    u.setDisplayName(displayName);
    u.setEmail(email);
    u.setPasswordHash(passwordEncoder.encode(rawPass));
    u.setRole(role);
    u.setEmailVerified(true);
    u.setSchoolName(school);
    u.setTargetBoardPercentage(targetPct);
    u.setStreakDays(streak);
    u.setPseudonymousLeaderboard(pseudonymous);
    u.setLeaderboardOptIn(true);
    u.setGmailNotificationsEnabled(true);
    return u;
  }

  private void markTopicsDone(User user, List<SyllabusTopic> topics, int count) {
    List<StudentTopicProgress> list = new ArrayList<>();
    for (int i = 0; i < Math.min(count, topics.size()); i++) {
      SyllabusTopic t = topics.get(i);
      StudentTopicProgress p = new StudentTopicProgress();
      p.setUser(user);
      p.setTopic(t);
      p.setChapter(t.getChapter());
      p.setCompleted(true);
      p.setCompletedAt(LocalDateTime.now().minusDays(i % 5));
      list.add(p);
    }
    progressRepository.saveAll(list);
  }

  private void createSampleAttempt(User user, Chapter chapter, double pct, String grade, String marksheetNo) {
    List<Question> qs = questionRepository.findByChapterIdWithContext(chapter.getId());
    if (qs.isEmpty()) return;
    double total = qs.stream().mapToDouble(Question::getMarks).sum();
    double obtained = Math.round((total * pct / 100.0) * 10.0) / 10.0;

    ExamAttempt attempt = new ExamAttempt();
    attempt.setUser(user);
    attempt.setSubject(chapter.getSubject());
    attempt.setChapter(chapter);
    attempt.setExamTitle(chapter.getSubject().getName() + " — " + chapter.getTitle() + " (Chapter Test)");
    attempt.setExamMode(ExamMode.CHAPTER_TEST);
    attempt.setTotalMarks(total);
    attempt.setObtainedMarks(obtained);
    attempt.setPercentage(pct);
    attempt.setGrade(grade);
    attempt.setDurationSecondsTaken(420);
    attempt.setTimeLimitSeconds(900);
    attempt.setStatus(AttemptStatus.EVALUATED);
    attempt.setMarksheetNumber(marksheetNo);
    attempt.setWeakTopicsJson(mapper.writeJson(pct < 85 ? List.of(chapter.getTitle() + " Numericals") : List.of()));
    attempt.setRecommendationsJson(mapper.writeJson(List.of("Continue practising structured board questions for " + chapter.getTitle() + ".")));
    attempt.setSubmittedAt(LocalDateTime.now().minusHours(6));
    ExamAttempt saved = attemptRepository.save(attempt);

    List<ExamAnswer> answers = new ArrayList<>();
    for (int i = 0; i < qs.size(); i++) {
      Question q = qs.get(i);
      boolean correct = !(pct < 85 && i == qs.size() - 1);
      ExamAnswer ans = new ExamAnswer();
      ans.setAttempt(saved);
      ans.setQuestion(q);
      ans.setStudentAnswer(correct ? q.getCorrectAnswer() : "Partial attempt");
      ans.setCorrect(correct);
      ans.setMaxMarks(q.getMarks());
      ans.setMarksAwarded(correct ? q.getMarks() : 0.0);
      ans.setEvaluationFeedback(correct ? "Correct answer." : "Review worked example and formula steps.");
      answers.add(ans);
    }
    answerRepository.saveAll(answers);
  }
}
