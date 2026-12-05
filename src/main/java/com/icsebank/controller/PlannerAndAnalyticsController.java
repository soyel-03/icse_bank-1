package com.icsebank.controller;

import com.icsebank.dto.ExamAndPlannerDtos.*;
import com.icsebank.service.PlannerAndAnalyticsService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PlannerAndAnalyticsController {

  private final PlannerAndAnalyticsService service;

  public PlannerAndAnalyticsController(PlannerAndAnalyticsService service) {
    this.service = service;
  }

  @GetMapping("/planner")
  public ResponseEntity<StudyPlanDto> getMyStudyPlan(Authentication auth) {
    return ResponseEntity.ok(service.getMyStudyPlan(auth.getName()));
  }

  @PostMapping("/planner")
  public ResponseEntity<StudyPlanDto> saveStudyPlan(
      Authentication auth,
      @Valid @RequestBody StudyPlanRequest request) {
    return ResponseEntity.ok(service.generateOrUpdateStudyPlan(auth.getName(), request));
  }

  @PatchMapping("/planner/slots/{slotId}")
  public ResponseEntity<TimetableSlotDto> toggleSlot(
      Authentication auth,
      @PathVariable Long slotId,
      @RequestParam boolean completed) {
    return ResponseEntity.ok(service.toggleSlotCompletion(auth.getName(), slotId, completed));
  }

  @GetMapping("/analytics/dashboard")
  public ResponseEntity<AnalyticsDashboardDto> getDashboardAnalytics(Authentication auth) {
    return ResponseEntity.ok(service.getStudentAnalytics(auth.getName()));
  }

  @GetMapping("/leaderboard")
  public ResponseEntity<List<LeaderboardEntryDto>> getLeaderboard(
      @RequestParam(required = false) String subject) {
    return ResponseEntity.ok(service.getGlobalLeaderboard(subject));
  }
}
