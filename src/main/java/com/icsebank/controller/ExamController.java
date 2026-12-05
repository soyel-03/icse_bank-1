package com.icsebank.controller;

import com.icsebank.dto.ExamAndPlannerDtos.*;
import com.icsebank.service.ExamService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/exams")
public class ExamController {

  private final ExamService examService;

  public ExamController(ExamService examService) {
    this.examService = examService;
  }

  @PostMapping("/start")
  public ResponseEntity<ExamSessionDto> startExam(
      Authentication auth,
      @Valid @RequestBody StartExamRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(examService.startExam(auth.getName(), request));
  }

  @PostMapping("/{attemptId}/submit")
  public ResponseEntity<ExamResultDto> submitExam(
      Authentication auth,
      @PathVariable Long attemptId,
      @Valid @RequestBody SubmitExamRequest request) {
    return ResponseEntity.ok(examService.submitExam(auth.getName(), attemptId, request));
  }

  @GetMapping("/{attemptId}")
  public ResponseEntity<ExamResultDto> getExamResult(Authentication auth, @PathVariable Long attemptId) {
    return ResponseEntity.ok(examService.getExamResult(auth.getName(), attemptId));
  }

  @GetMapping("/my-attempts")
  public ResponseEntity<List<ExamResultDto>> listMyAttempts(Authentication auth) {
    return ResponseEntity.ok(examService.listMyAttempts(auth.getName()));
  }

  @GetMapping("/{attemptId}/marksheet.pdf")
  public ResponseEntity<byte[]> downloadMarksheetPdf(Authentication auth, @PathVariable Long attemptId) {
    byte[] pdf = examService.getOrGenerateMarksheetPdf(auth.getName(), attemptId);
    return ResponseEntity.ok()
        .contentType(MediaType.APPLICATION_PDF)
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"ICSE-BANK-Marksheet-" + attemptId + ".pdf\"")
        .body(pdf);
  }

  @PostMapping("/{attemptId}/email-marksheet")
  public ResponseEntity<ExamResultDto> emailMarksheet(Authentication auth, @PathVariable Long attemptId) {
    return ResponseEntity.ok(examService.emailMarksheetToStudent(auth.getName(), attemptId));
  }
}
