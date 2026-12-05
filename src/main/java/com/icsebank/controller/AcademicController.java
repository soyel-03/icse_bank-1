package com.icsebank.controller;

import com.icsebank.dto.AcademicDtos.*;
import com.icsebank.service.AcademicService;
import com.icsebank.service.PdfService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AcademicController {

  private final AcademicService academicService;
  private final PdfService pdfService;

  public AcademicController(AcademicService academicService, PdfService pdfService) {
    this.academicService = academicService;
    this.pdfService = pdfService;
  }

  @GetMapping("/health")
  public ResponseEntity<Map<String, Object>> health() {
    return ResponseEntity.ok(Map.of(
        "status", "UP",
        "platform", "ICSE BANK 2027",
        "tagline", "Learn Smart. Practise Hard. Achieve More.",
        "syllabusAuthority", "CISCE Class 10 (2027)"
    ));
  }

  @GetMapping("/subjects")
  public ResponseEntity<List<SubjectDto>> listSubjects(Authentication auth) {
    return ResponseEntity.ok(academicService.listSubjects(auth != null ? auth.getName() : null));
  }

  @GetMapping("/chapters")
  public ResponseEntity<List<ChapterSummaryDto>> listChapters(
      @RequestParam(required = false) String subject,
      Authentication auth) {
    return ResponseEntity.ok(academicService.listChapters(subject, auth != null ? auth.getName() : null));
  }

  @GetMapping("/chapters/{chapterId}")
  public ResponseEntity<ChapterDetailDto> getChapterById(@PathVariable Long chapterId, Authentication auth) {
    return ResponseEntity.ok(academicService.getChapterDetail(chapterId, auth != null ? auth.getName() : null));
  }

  @GetMapping("/chapters/slug/{slug}")
  public ResponseEntity<ChapterDetailDto> getChapterBySlug(@PathVariable String slug, Authentication auth) {
    return ResponseEntity.ok(academicService.getChapterDetailBySlug(slug, auth != null ? auth.getName() : null));
  }

  @GetMapping("/chapters/{chapterId}/notes.pdf")
  public ResponseEntity<byte[]> downloadChapterNotesPdf(@PathVariable Long chapterId, Authentication auth) {
    ChapterDetailDto detail = academicService.getChapterDetail(chapterId, auth != null ? auth.getName() : null);
    byte[] pdf = pdfService.generateChapterNotesPdf(detail);
    String filename = "ICSE-BANK-2027-" + detail.chapter().slug() + ".pdf";
    return ResponseEntity.ok()
        .contentType(MediaType.APPLICATION_PDF)
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
        .body(pdf);
  }

  @GetMapping("/chapters/search")
  public ResponseEntity<List<NotesSearchResultDto>> searchNotes(@RequestParam("q") String query) {
    return ResponseEntity.ok(academicService.searchWithinNotes(query));
  }

  @GetMapping("/questions")
  public ResponseEntity<List<QuestionDto>> listQuestions(
      @RequestParam(required = false) Long chapterId,
      @RequestParam(required = false) String subject,
      @RequestParam(required = false) String type,
      @RequestParam(required = false) String difficulty) {
    return ResponseEntity.ok(academicService.searchPracticeQuestions(chapterId, subject, type, difficulty));
  }

  @PostMapping("/progress/topics")
  public ResponseEntity<SyllabusTopicDto> toggleTopicProgress(
      Authentication auth,
      @Valid @RequestBody TopicProgressRequest request) {
    return ResponseEntity.ok(academicService.toggleTopicCompletion(auth.getName(), request));
  }

  @GetMapping("/bookmarks")
  public ResponseEntity<List<BookmarkDto>> listBookmarks(Authentication auth) {
    return ResponseEntity.ok(academicService.listBookmarks(auth.getName()));
  }

  @PostMapping("/bookmarks")
  public ResponseEntity<BookmarkDto> createBookmark(
      Authentication auth,
      @Valid @RequestBody CreateBookmarkRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(academicService.createBookmark(auth.getName(), request));
  }

  @DeleteMapping("/bookmarks/{bookmarkId}")
  public ResponseEntity<Void> deleteBookmark(Authentication auth, @PathVariable Long bookmarkId) {
    academicService.deleteBookmark(auth.getName(), bookmarkId);
    return ResponseEntity.noContent().build();
  }
}
