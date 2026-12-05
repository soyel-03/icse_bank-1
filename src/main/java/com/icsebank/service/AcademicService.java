package com.icsebank.service;

import com.icsebank.dto.AcademicDtos.*;
import com.icsebank.entity.*;
import com.icsebank.exception.ResourceNotFoundException;
import com.icsebank.mapper.AcademicMapper;
import com.icsebank.repository.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AcademicService {

  private final SubjectRepository subjectRepository;
  private final ChapterRepository chapterRepository;
  private final SyllabusTopicRepository topicRepository;
  private final ChapterNoteRepository noteRepository;
  private final QuestionRepository questionRepository;
  private final StudentTopicProgressRepository progressRepository;
  private final StudentBookmarkRepository bookmarkRepository;
  private final UserRepository userRepository;
  private final AcademicMapper mapper;

  public AcademicService(
      SubjectRepository subjectRepository,
      ChapterRepository chapterRepository,
      SyllabusTopicRepository topicRepository,
      ChapterNoteRepository noteRepository,
      QuestionRepository questionRepository,
      StudentTopicProgressRepository progressRepository,
      StudentBookmarkRepository bookmarkRepository,
      UserRepository userRepository,
      AcademicMapper mapper) {
    this.subjectRepository = subjectRepository;
    this.chapterRepository = chapterRepository;
    this.topicRepository = topicRepository;
    this.noteRepository = noteRepository;
    this.questionRepository = questionRepository;
    this.progressRepository = progressRepository;
    this.bookmarkRepository = bookmarkRepository;
    this.userRepository = userRepository;
    this.mapper = mapper;
  }

  @Transactional(readOnly = true)
  public List<SubjectDto> listSubjects(String userEmail) {
    User student = resolveOptionalUser(userEmail);
    Set<Long> completedTopicIds = student == null ? Set.of() :
        progressRepository.findByUserId(student.getId()).stream()
            .filter(StudentTopicProgress::isCompleted)
            .map(p -> p.getTopic().getId())
            .collect(Collectors.toSet());

    List<Chapter> allChapters = chapterRepository.findAllWithSubjectOrdered();
    Map<Long, List<Chapter>> chaptersBySubject = allChapters.stream()
        .collect(Collectors.groupingBy(c -> c.getSubject().getId()));

    return subjectRepository.findAllByOrderByDisplayOrderAsc().stream().map(s -> {
      List<Chapter> chs = chaptersBySubject.getOrDefault(s.getId(), List.of());
      int totalTopics = 0;
      int completed = 0;
      for (Chapter ch : chs) {
        List<SyllabusTopic> topics = topicRepository.findByChapterIdOrderByDisplayOrderAsc(ch.getId());
        totalTopics += topics.size();
        for (SyllabusTopic t : topics) {
          if (completedTopicIds.contains(t.getId())) completed++;
        }
      }
      return mapper.toSubjectDto(s, chs.size(), completed, totalTopics);
    }).toList();
  }

  @Transactional(readOnly = true)
  public List<ChapterSummaryDto> listChapters(String subjectSlug, String userEmail) {
    User student = resolveOptionalUser(userEmail);
    Set<Long> completedTopicIds = student == null ? Set.of() :
        progressRepository.findByUserId(student.getId()).stream()
            .filter(StudentTopicProgress::isCompleted)
            .map(p -> p.getTopic().getId())
            .collect(Collectors.toSet());

    List<Chapter> chapters = (subjectSlug == null || subjectSlug.isBlank())
        ? chapterRepository.findAllWithSubjectOrdered()
        : chapterRepository.findBySubjectSlugOrdered(subjectSlug);

    return chapters.stream().map(ch -> {
      List<SyllabusTopic> topics = topicRepository.findByChapterIdOrderByDisplayOrderAsc(ch.getId());
      int done = (int) topics.stream().filter(t -> completedTopicIds.contains(t.getId())).count();
      long qCount = questionRepository.countByChapterId(ch.getId());
      return mapper.toChapterSummary(ch, topics.size(), done, qCount);
    }).toList();
  }

  @Transactional(readOnly = true)
  public ChapterDetailDto getChapterDetail(Long chapterId, String userEmail) {
    Chapter ch = chapterRepository.findByIdWithSubject(chapterId)
        .orElseThrow(() -> new ResourceNotFoundException("Chapter not found: " + chapterId));
    return buildChapterDetail(ch, userEmail);
  }

  @Transactional(readOnly = true)
  public ChapterDetailDto getChapterDetailBySlug(String slug, String userEmail) {
    Chapter ch = chapterRepository.findBySlugWithSubject(slug)
        .orElseThrow(() -> new ResourceNotFoundException("Chapter not found: " + slug));
    return buildChapterDetail(ch, userEmail);
  }

  private ChapterDetailDto buildChapterDetail(Chapter ch, String userEmail) {
    User student = resolveOptionalUser(userEmail);
    Set<Long> completedIds = student == null ? Set.of() :
        progressRepository.findByUserIdAndChapterId(student.getId(), ch.getId()).stream()
            .filter(StudentTopicProgress::isCompleted)
            .map(p -> p.getTopic().getId())
            .collect(Collectors.toSet());

    List<SyllabusTopicDto> topicDtos = topicRepository.findByChapterIdOrderByDisplayOrderAsc(ch.getId()).stream()
        .map(t -> mapper.toTopicDto(t, completedIds.contains(t.getId())))
        .toList();

    ChapterNoteDto noteDto = noteRepository.findByChapterId(ch.getId())
        .map(mapper::toChapterNoteDto)
        .orElse(null);

    List<QuestionDto> practiceQuestions = questionRepository.findByChapterIdWithContext(ch.getId()).stream()
        .filter(q -> q.getUsageMode() == UsageMode.PRACTICE || q.getUsageMode() == UsageMode.BOTH)
        .map(mapper::toQuestionDto)
        .toList();

    List<BookmarkDto> bookmarks = student == null ? List.of() :
        bookmarkRepository.findByUserIdAndChapterIdOrderByCreatedAtDesc(student.getId(), ch.getId()).stream()
            .map(mapper::toBookmarkDto)
            .toList();

    int doneCount = (int) topicDtos.stream().filter(SyllabusTopicDto::completedByStudent).count();
    ChapterSummaryDto summary = mapper.toChapterSummary(ch, topicDtos.size(), doneCount,
        questionRepository.countByChapterId(ch.getId()));

    return new ChapterDetailDto(summary, topicDtos, noteDto, practiceQuestions, bookmarks);
  }

  @Transactional(readOnly = true)
  public List<QuestionDto> searchPracticeQuestions(Long chapterId, String subjectSlug, String type, String difficulty) {
    QuestionType qType = (type != null && !type.isBlank()) ? QuestionType.valueOf(type.toUpperCase()) : null;
    Difficulty diff = (difficulty != null && !difficulty.isBlank()) ? Difficulty.valueOf(difficulty.toUpperCase()) : null;
    String normalizedSlug = (subjectSlug != null && !subjectSlug.isBlank()) ? subjectSlug.trim() : null;

    return questionRepository.searchQuestions(chapterId, normalizedSlug, qType, diff, UsageMode.PRACTICE).stream()
        .map(mapper::toQuestionDto)
        .toList();
  }

  @Transactional(readOnly = true)
  public List<NotesSearchResultDto> searchWithinNotes(String query) {
    if (query == null || query.trim().length() < 2) return List.of();
    String qLower = query.trim().toLowerCase();
    List<NotesSearchResultDto> results = new ArrayList<>();

    for (Chapter ch : chapterRepository.findAllWithSubjectOrdered()) {
      Optional<ChapterNote> optNote = noteRepository.findByChapterId(ch.getId());
      if (optNote.isEmpty()) continue;
      ChapterNote n = optNote.get();

      String plainTheory = n.getSec2TheoryHtml().replaceAll("<[^>]+>", " ");
      String[] sections = {
          "Chapter Overview", n.getSec1OverviewJson(),
          "Complete Theory", plainTheory,
          "Formulae & Facts", n.getSec4FormulaeJson(),
          "Solved Examples", n.getSec5SolvedExamplesJson(),
          "Quick Revision", n.getSec9RevisionJson()
      };

      for (int i = 0; i < sections.length; i += 2) {
        String secName = sections[i];
        String text = sections[i + 1];
        int idx = text.toLowerCase().indexOf(qLower);
        if (idx >= 0) {
          int start = Math.max(0, idx - 55);
          int end = Math.min(text.length(), idx + qLower.length() + 95);
          String snippet = (start > 0 ? "..." : "") + text.substring(start, end).replaceAll("\\s+", " ").trim() + (end < text.length() ? "..." : "");
          results.add(new NotesSearchResultDto(
              ch.getId(),
              ch.getSlug(),
              ch.getTitle(),
              ch.getSubject().getName(),
              secName,
              snippet
          ));
          if (results.size() >= 25) return results;
          break;
        }
      }
    }
    return results;
  }

  @Transactional
  public SyllabusTopicDto toggleTopicCompletion(String userEmail, TopicProgressRequest req) {
    User user = userRepository.findByEmailIgnoreCase(userEmail)
        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    SyllabusTopic topic = topicRepository.findById(req.topicId())
        .orElseThrow(() -> new ResourceNotFoundException("Syllabus topic not found"));

    StudentTopicProgress progress = progressRepository.findByUserIdAndTopicId(user.getId(), topic.getId())
        .orElseGet(() -> {
          StudentTopicProgress p = new StudentTopicProgress();
          p.setUser(user);
          p.setTopic(topic);
          p.setChapter(topic.getChapter());
          return p;
        });

    progress.setCompleted(req.completed());
    progress.setCompletedAt(req.completed() ? LocalDateTime.now() : null);
    progressRepository.save(progress);
    return mapper.toTopicDto(topic, req.completed());
  }

  @Transactional(readOnly = true)
  public List<BookmarkDto> listBookmarks(String userEmail) {
    User user = userRepository.findByEmailIgnoreCase(userEmail)
        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    return bookmarkRepository.findByUserIdWithChapter(user.getId()).stream()
        .map(mapper::toBookmarkDto)
        .toList();
  }

  @Transactional
  public BookmarkDto createBookmark(String userEmail, CreateBookmarkRequest req) {
    User user = userRepository.findByEmailIgnoreCase(userEmail)
        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    Chapter chapter = chapterRepository.findByIdWithSubject(req.chapterId())
        .orElseThrow(() -> new ResourceNotFoundException("Chapter not found"));

    StudentBookmark bm = new StudentBookmark();
    bm.setUser(user);
    bm.setChapter(chapter);
    bm.setSectionKey(req.sectionKey().trim());
    bm.setTitle(req.title().trim());
    bm.setHighlightText(req.highlightText());
    bm.setNoteComment(req.noteComment());
    return mapper.toBookmarkDto(bookmarkRepository.save(bm));
  }

  @Transactional
  public void deleteBookmark(String userEmail, Long bookmarkId) {
    User user = userRepository.findByEmailIgnoreCase(userEmail)
        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    StudentBookmark bm = bookmarkRepository.findById(bookmarkId)
        .orElseThrow(() -> new ResourceNotFoundException("Bookmark not found"));
    if (!bm.getUser().getId().equals(user.getId())) {
      throw new ResourceNotFoundException("Bookmark not found");
    }
    bookmarkRepository.delete(bm);
  }

  private User resolveOptionalUser(String email) {
    if (email == null || email.isBlank() || "anonymousUser".equals(email)) {
      return null;
    }
    return userRepository.findByEmailIgnoreCase(email).orElse(null);
  }
}
