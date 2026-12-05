package com.icsebank.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Forwards all 24 clean frontend SPA routes to index.html so direct page loads and browser refreshes work seamlessly.
 */
@Controller
public class SpaViewController {

  @GetMapping({
      "/about",
      "/register",
      "/login",
      "/verify-email",
      "/dashboard",
      "/subjects/{slug}",
      "/chapters",
      "/notes",
      "/notes/{slug}",
      "/practice",
      "/exam",
      "/results",
      "/results/{id}",
      "/marksheet",
      "/marksheet/{id}",
      "/planner",
      "/timetable",
      "/analytics",
      "/leaderboard",
      "/profile",
      "/admin",
      "/contact",
      "/privacy",
      "/terms"
  })
  public String forwardSpa() {
    return "forward:/index.html";
  }
}
