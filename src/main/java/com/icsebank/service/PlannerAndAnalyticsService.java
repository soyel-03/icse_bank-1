package com.icsebank.service;

import com.icsebank.dto.ExamAndPlannerDtos.*;
import com.icsebank.entity.*;
import com.icsebank.exception.ResourceNotFoundException;
import com.icsebank.mapper.AcademicMapper;
import com.icsebank.repository.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PlannerAndAnalyticsService {

  private final StudyPlanRepository planRepository;
  private final TimetableSlotRepository slotRepository;
  private final UserRepository userRepository;
  private final SubjectRepository subjectRepository;
  private final ChapterRepository chapterRepository;
  private final SyllabusTopicRepository topicRepository;
  private final StudentTopicProgressRepository progressRepository;
  private final StudentBookmarkRepository bookmarkRepository;
  private final ExamAttemptRepository attemptRepository;
  private final ExamAnswerRepository answerRepository;
  private final AcademicMapper mapper;

  public PlannerAndAnalyticsService(
      StudyPlanRepository planRepository,
      TimetableSlotRepository slotRepository,
      UserRepository userRepository,
      SubjectRepository subjectRepository,
      ChapterRepository chapterRepository,
      SyllabusTopicRepository topicRepository,
      StudentTopicProgressRepository progressRepository,
      StudentBookmarkRepository bookmarkRepository,
      ExamAttemptRepository attemptRepository,
      ExamAnswerRepository answerRepository,
      AcademicMapper mapper) {
    this.planRepository = planRepository;
    this.slotRepository = slotRepository;
    this.userRepository = userRepository;
    this.subjectRepository = subjectRepository;
    this.chapterRepository = chapterRepository;
    this.topicRepository = topicRepository;
    this.progressRepository = progressRepository;
    this.bookmarkRepository = bookmarkRepository;
    this.attemptRepository = attemptRepository;
    this.answerRepository = answerRepository;
    this.mapper = mapper;
  }

  @Transactional
  public StudyPlanDto generateOrUpdateStudyPlan(String userEmail, StudyPlanRequest req) {
    User user = requireUser(userEmail);
    int p = clamp(req.physicsRemainingPct());
    int c = clamp(req.chemistryRemainingPct());
    int m = clamp(req.mathematicsRemainingPct());
    int totalRemaining = Math.max(1, p + c + m);

    double weeklyHours = Math.round((req.dailyLectureHours() * req.studyDaysPerWeek()) * 10.0) / 10.0;
    Map<String, Double> allocations = new LinkedHashMap<>();
    allocations.put("Physics", round1(weeklyHours * p / totalRemaining));
    allocations.put("Chemistry", round1(weeklyHours * c / totalRemaining));
    allocations.put("Mathematics", round1(weeklyHours * m / totalRemaining));

    StudyPlan plan = planRepository.findTopByUserIdOrderByUpdatedAtDesc(user.getId())
        .orElseGet(StudyPlan::new);
    plan.setUser(user);
    plan.setTargetExamDate(req.targetExamDate());
    plan.setDailyLectureHours(req.dailyLectureHours());
    plan.setStudyDaysPerWeek(req.studyDaysPerWeek());
    plan.setPhysicsRemainingPct(p);
    plan.setChemistryRemainingPct(c);
    plan.setMathematicsRemainingPct(m);
    plan.setWeeklyHoursTotal(weeklyHours);
    plan.setSubjectAllocationsJson(mapper.writeJson(allocations));

    StudyPlan savedPlan = planRepository.save(plan);
    slotRepository.deleteByStudyPlanId(savedPlan.getId());

    List<TimetableSlot> slots = buildWeeklyTimetable(savedPlan, user, req.studyDaysPerWeek());
    List<TimetableSlot> savedSlots = slotRepository.saveAll(slots);
    return mapper.toStudyPlanDto(savedPlan, savedSlots);
  }

  @Transactional
  public StudyPlanDto getMyStudyPlan(String userEmail) {
    User user = requireUser(userEmail);
    Optional<StudyPlan> existing = planRepository.findTopByUserIdOrderByUpdatedAtDesc(user.getId());
    if (existing.isEmpty()) {
      return generateOrUpdateStudyPlan(userEmail, new StudyPlanRequest(
          LocalDate.of(2027, 2, 22), 3.0, 6, 70, 70, 75));
    }
    List<TimetableSlot> slots = slotRepository.findByStudyPlanIdOrderBySlotOrderAsc(existing.get().getId());
    return mapper.toStudyPlanDto(existing.get(), slots);
  }

  @Transactional
  public TimetableSlotDto toggleSlotCompletion(String userEmail, Long slotId, boolean completed) {
    User user = requireUser(userEmail);
    TimetableSlot slot = slotRepository.findById(slotId)
        .orElseThrow(() -> new ResourceNotFoundException("Timetable slot not found"));
    if (!slot.getUser().getId().equals(user.getId())) {
      throw new ResourceNotFoundException("Timetable slot not found");
    }
    slot.setCompletedThisWeek(completed);
    TimetableSlot saved = slotRepository.save(slot);
    return new TimetableSlotDto(
        saved.getId(), saved.getDayOfWeek(), saved.getSlotOrder(),
        saved.getStartTime(), saved.getEndTime(), saved.getSubjectCode(),
        saved.getActivityType(), saved.getTitle(), saved.getChapterFocus(),
        saved.isCompletedThisWeek()
    );
  }

  @Transactional(readOnly = true)
  public AnalyticsDashboardDto getStudentAnalytics(String userEmail) {
    User user = requireUser(userEmail);
    List<Subject> subjects = subjectRepository.findAllByOrderByDisplayOrderAsc();
    Set<Long> completedTopics = progressRepository.findByUserId(user.getId()).stream()
        .filter(StudentTopicProgress::isCompleted)
        .map(p -> p.getTopic().getId())
        .collect(Collectors.toSet());

    List<ExamAttempt> evaluated = attemptRepository.findByUserIdOrderByStartedAtDesc(user.getId()).stream()
        .filter(a -> a.getStatus() == AttemptStatus.EVALUATED)
        .toList();

    List<SubjectPerformanceDto> subjectBreakdown = new ArrayList<>();
    int totalTopicsAll = 0;
    int completedTopicsAll = 0;

    for (Subject sub : subjects) {
      List<Chapter> chapters = chapterRepository.findBySubjectSlugOrdered(sub.getSlug());
      int subTotalTopics = 0;
      int subDoneTopics = 0;
      for (Chapter ch : chapters) {
        List<SyllabusTopic> topics = topicRepository.findByChapterIdOrderByDisplayOrderAsc(ch.getId());
        subTotalTopics += topics.size();
        for (SyllabusTopic t : topics) {
          if (completedTopics.contains(t.getId())) subDoneTopics++;
        }
      }
      totalTopicsAll += subTotalTopics;
      completedTopicsAll += subDoneTopics;

      List<ExamAttempt> subAttempts = evaluated.stream()
          .filter(a -> a.getSubject() != null && a.getSubject().getId().equals(sub.getId()))
          .toList();
      double avgExam = subAttempts.isEmpty() ? 0.0
          : round1(subAttempts.stream().mapToDouble(ExamAttempt::getPercentage).average().orElse(0.0));
      double topicPct = subTotalTopics == 0 ? 0.0 : (subDoneTopics * 100.0 / subTotalTopics);
      double prepPct = subAttempts.isEmpty() ? round1(topicPct) : round1(0.55 * topicPct + 0.45 * avgExam);

      subjectBreakdown.add(new SubjectPerformanceDto(
          sub.getCode(), sub.getName(), prepPct, avgExam,
          subAttempts.size(), subDoneTopics, subTotalTopics
      ));
    }

    double overallAvgExam = evaluated.isEmpty() ? 0.0
        : round1(evaluated.stream().mapToDouble(ExamAttempt::getPercentage).average().orElse(0.0));
    double overallTopicPct = totalTopicsAll == 0 ? 0.0 : (completedTopicsAll * 100.0 / totalTopicsAll);
    double overallPrep = evaluated.isEmpty() ? round1(overallTopicPct)
        : round1(0.55 * overallTopicPct + 0.45 * overallAvgExam);

    List<ExamResultDto> recentResults = evaluated.stream().limit(6)
        .map(a -> mapper.toExamResultDto(a, answerRepository.findByAttemptIdWithQuestion(a.getId())))
        .toList();

    LinkedHashSet<String> weaknesses = new LinkedHashSet<>();
    LinkedHashSet<String> recs = new LinkedHashSet<>();
    for (ExamResultDto res : recentResults) {
      weaknesses.addAll(res.weakTopics());
      recs.addAll(res.recommendations());
    }
    if (weaknesses.isEmpty()) {
      weaknesses.add("No major weak topics flagged yet — keep completing chapter tests to diagnose gaps.");
    }
    if (recs.isEmpty()) {
      recs.add("Complete at least one Chapter Test per subject this week to unlock personalised weakness insights.");
    }

    Map<String, Double> scoreTrend = new LinkedHashMap<>();
    List<ExamAttempt> chronological = new ArrayList<>(evaluated);
    Collections.reverse(chronological);
    int idx = 1;
    for (ExamAttempt a : chronological) {
      String label = "#" + (idx++) + " " + (a.getSubject() != null ? a.getSubject().getCode() : "MIX");
      scoreTrend.put(label, a.getPercentage());
    }

    long bookmarksCount = bookmarkRepository.findByUserIdWithChapter(user.getId()).size();

    return new AnalyticsDashboardDto(
        overallPrep,
        overallAvgExam,
        evaluated.size(),
        user.getStreakDays(),
        bookmarksCount,
        subjectBreakdown,
        recentResults,
        new ArrayList<>(weaknesses),
        new ArrayList<>(recs),
        scoreTrend
    );
  }

  @Transactional(readOnly = true)
  public List<LeaderboardEntryDto> getGlobalLeaderboard(String subjectSlug) {
    List<User> users = userRepository.findByLeaderboardOptInTrue();
    List<ExamAttempt> allEvaluated = attemptRepository.findAllEvaluatedWithUserAndSubject();
    long totalTopics = Math.max(1, topicRepository.count());

    List<LeaderboardEntryDto> raw = new ArrayList<>();
    for (User u : users) {
      if (u.getRole() == Role.ADMIN) continue;
      List<ExamAttempt> userAttempts = allEvaluated.stream()
          .filter(a -> a.getUser().getId().equals(u.getId()))
          .filter(a -> subjectSlug == null || subjectSlug.isBlank()
              || (a.getSubject() != null && a.getSubject().getSlug().equalsIgnoreCase(subjectSlug)))
          .toList();

      double avgScore = userAttempts.isEmpty() ? 0.0
          : round1(userAttempts.stream().mapToDouble(ExamAttempt::getPercentage).average().orElse(0.0));
      long doneTopics = progressRepository.countByUserIdAndCompletedTrue(u.getId());
      double prepPct = round1(Math.min(100.0, (doneTopics * 100.0 / totalTopics) * 0.5 + avgScore * 0.5));
      double points = round1(avgScore * 1.5 + prepPct + userAttempts.size() * 8.0 + u.getStreakDays() * 2.0);

      String nameShown = u.isPseudonymousLeaderboard()
          ? "Scholar-" + String.format("%04d", u.getId() * 17 + 103)
          : u.getDisplayName();

      raw.add(new LeaderboardEntryDto(
          0,
          nameShown,
          u.isPseudonymousLeaderboard() ? "Anonymous ICSE School" : (u.getSchoolName() != null ? u.getSchoolName() : "ICSE Candidate"),
          avgScore,
          prepPct,
          userAttempts.size(),
          u.getStreakDays(),
          points
      ));
    }

    raw.sort(Comparator.comparingDouble(LeaderboardEntryDto::compositePoints).reversed());
    List<LeaderboardEntryDto> ranked = new ArrayList<>();
    for (int i = 0; i < raw.size(); i++) {
      LeaderboardEntryDto e = raw.get(i);
      ranked.add(new LeaderboardEntryDto(
          i + 1, e.displayName(), e.schoolName(), e.averageScorePercent(),
          e.preparationPercent(), e.examsCompleted(), e.streakDays(), e.compositePoints()
      ));
    }
    return ranked;
  }

  private List<TimetableSlot> buildWeeklyTimetable(StudyPlan plan, User user, int studyDays) {
    List<TimetableSlot> slots = new ArrayList<>();
    String[][] schedule = {
        {"MONDAY", "16:30", "17:45", "PHY", "LECTURE", "Physics Concept Lecture & Notes", "Force, Work, Power & Ray Diagrams"},
        {"MONDAY", "18:00", "19:15", "MATH", "PRACTICE", "Mathematics Method Drill", "GST, Banking & Quadratic Equations"},
        {"TUESDAY", "16:30", "17:45", "CHEM", "LECTURE", "Chemistry Theory & Equations", "Periodic Table & Chemical Bonding"},
        {"TUESDAY", "18:00", "19:15", "PHY", "PRACTICE", "Physics Numerical Workshop", "Given-Required-Formula-Unit Practice"},
        {"WEDNESDAY", "16:30", "17:45", "MATH", "LECTURE", "Mathematics Theorem & Proofs", "Similarity, Circles & Coordinate Geometry"},
        {"WEDNESDAY", "18:00", "19:15", "CHEM", "PRACTICE", "Chemistry Stoichiometry & Ions", "Mole Concept & Analytical Chemistry"},
        {"THURSDAY", "16:30", "17:45", "PHY", "LECTURE", "Electricity & Electromagnetism", "Circuits, Fleming Rules & Transformers"},
        {"THURSDAY", "18:00", "19:15", "MATH", "PRACTICE", "Trigonometry & Mensuration Sets", "Identities & 3D Combined Solids"},
        {"FRIDAY", "16:30", "17:45", "CHEM", "LECTURE", "Study of Compounds & Organic", "HCl, NH3, HNO3, H2SO4 & IUPAC"},
        {"FRIDAY", "18:00", "19:15", "PHY", "REVISION", "Formula Sheet & Diagram Recall", "Mind Maps & Calorimetry Revision"},
        {"SATURDAY", "10:00", "11:30", "MIX", "WEEKLY_ASSESSMENT", "Weekly Timed Board Assessment", "30-Mark Mixed ICSE 2027 Chapter Exam"},
        {"SATURDAY", "12:00", "13:00", "MIX", "ERROR_REVIEW", "Marksheet Review & Weakness Fix", "Review Automated Feedback & Notes"},
        {"SUNDAY", "10:30", "11:30", "MATH", "REVISION", "Light Formula Recall & Ogive Practice", "Statistics & Probability Quick Check"}
    };

    int order = 1;
    for (String[] row : schedule) {
      if ("SUNDAY".equals(row[0]) && studyDays < 7) continue;
      if ("SATURDAY".equals(row[0]) && studyDays < 6) continue;
      TimetableSlot slot = new TimetableSlot();
      slot.setStudyPlan(plan);
      slot.setUser(user);
      slot.setDayOfWeek(row[0]);
      slot.setSlotOrder(order++);
      slot.setStartTime(row[1]);
      slot.setEndTime(row[2]);
      slot.setSubjectCode(row[3]);
      slot.setActivityType(row[4]);
      slot.setTitle(row[5]);
      slot.setChapterFocus(row[6]);
      slot.setCompletedThisWeek(false);
      slots.add(slot);
    }
    return slots;
  }

  private User requireUser(String email) {
    return userRepository.findByEmailIgnoreCase(email)
        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
  }

  private int clamp(int n) { return Math.max(0, Math.min(100, n)); }
  private double round1(double n) { return Math.round(n * 10.0) / 10.0; }
}
