package com.icsebank.controller;

import com.icsebank.dto.AcademicDtos.QuestionDto;
import com.icsebank.dto.AdminAndSupportDtos.*;
import com.icsebank.service.AdminAndSupportService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AdminAndSupportController {

  private final AdminAndSupportService service;

  public AdminAndSupportController(AdminAndSupportService service) {
    this.service = service;
  }

  @GetMapping("/admin/syllabus-coverage")
  public ResponseEntity<AdminSyllabusCoverageDto> getSyllabusCoverage() {
    return ResponseEntity.ok(service.getSyllabusCoverage());
  }

  @PutMapping("/admin/chapters/{chapterId}/status")
  public ResponseEntity<ChapterChecklistDto> updateChapterStatus(
      @PathVariable Long chapterId,
      @Valid @RequestBody UpdateChapterStatusRequest request) {
    return ResponseEntity.ok(service.updateChapterStatus(chapterId, request));
  }

  @PostMapping("/admin/questions")
  public ResponseEntity<QuestionDto> createQuestion(@Valid @RequestBody CreateQuestionRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(service.createQuestion(request));
  }

  @GetMapping("/admin/support-tickets")
  public ResponseEntity<List<SupportTicketDto>> listSupportTickets() {
    return ResponseEntity.ok(service.listSupportTickets());
  }

  @GetMapping("/admin/email-logs")
  public ResponseEntity<List<EmailLogDto>> listEmailLogs() {
    return ResponseEntity.ok(service.listRecentEmailLogs());
  }

  @PostMapping("/support/tickets")
  public ResponseEntity<SupportTicketDto> submitSupportTicket(
      Authentication auth,
      @Valid @RequestBody SupportTicketRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(service.submitSupportTicket(auth != null ? auth.getName() : null, request));
  }
}
