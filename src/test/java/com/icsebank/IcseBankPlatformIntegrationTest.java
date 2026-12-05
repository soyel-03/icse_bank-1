package com.icsebank;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;
import java.util.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class IcseBankPlatformIntegrationTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  void syllabusAndAll36ChaptersSeededCorrectly() throws Exception {
    mockMvc.perform(get("/api/health"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.status").value("UP"));

    MvcResult subjectsRes = mockMvc.perform(get("/api/subjects"))
        .andExpect(status().isOk())
        .andReturn();
    JsonNode subjects = objectMapper.readTree(subjectsRes.getResponse().getContentAsString());
    assertThat(subjects).hasSize(3);

    MvcResult chaptersRes = mockMvc.perform(get("/api/chapters"))
        .andExpect(status().isOk())
        .andReturn();
    JsonNode chapters = objectMapper.readTree(chaptersRes.getResponse().getContentAsString());
    assertThat(chapters).hasSize(36);

    mockMvc.perform(get("/api/chapters/slug/phy-refraction-lenses"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.chapter.title").value("Refraction of Light and Lenses"))
        .andExpect(jsonPath("$.notes.formulae").isArray())
        .andExpect(jsonPath("$.notes.solvedExamples").isArray())
        .andExpect(jsonPath("$.notes.visuals[0].svg").exists());

    mockMvc.perform(get("/api/chapters/search").param("q", "Cryolite"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].chapterSlug").value("chem-metallurgy"));

    MvcResult pdfRes = mockMvc.perform(get("/api/chapters/1/notes.pdf"))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_PDF))
        .andReturn();
    String pdfHeader = new String(Arrays.copyOfRange(pdfRes.getResponse().getContentAsByteArray(), 0, 5), StandardCharsets.US_ASCII);
    assertThat(pdfHeader).isEqualTo("%PDF-");
  }

  @Test
  void registerVerifyLoginExamEvaluatePdfMarksheetAndAnalyticsFlow() throws Exception {
    // 1. Unauthenticated protected route returns 401
    mockMvc.perform(post("/api/exams/start")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"examMode\":\"CHAPTER_TEST\",\"chapterId\":1,\"questionCount\":3}"))
        .andExpect(status().isUnauthorized());

    // 2. Register new student
    String uniqueEmail = "tester" + System.nanoTime() + "@gmail.com";
    MvcResult regRes = mockMvc.perform(post("/api/auth/register")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(Map.of(
                "fullName", "Siddharth Bose",
                "displayName", "Siddharth B.",
                "email", uniqueEmail,
                "password", "BoardPrep@2027",
                "schoolName", "South Point High School",
                "targetBoardPercentage", 96
            ))))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.user.emailVerified").value(false))
        .andReturn();

    JsonNode regJson = objectMapper.readTree(regRes.getResponse().getContentAsString());
    String token = regJson.get("token").asText();
    String otp = regJson.get("devVerificationOtpPreview").asText();
    assertThat(otp).hasSize(6);

    // 3. Verify email OTP
    mockMvc.perform(post("/api/auth/verify-email")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(Map.of("email", uniqueEmail, "otp", otp))))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.emailVerified").value(true));

    // 4. Student cannot access Admin endpoint (403)
    mockMvc.perform(get("/api/admin/syllabus-coverage")
            .header("Authorization", "Bearer " + token))
        .andExpect(status().isForbidden());

    // 5. Start Chapter Exam on Physics Ch. 1
    MvcResult startRes = mockMvc.perform(post("/api/exams/start")
            .header("Authorization", "Bearer " + token)
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"examMode\":\"CHAPTER_TEST\",\"chapterId\":1,\"questionCount\":3}"))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.questions").isArray())
        .andReturn();

    JsonNode session = objectMapper.readTree(startRes.getResponse().getContentAsString());
    long attemptId = session.get("attemptId").asLong();
    List<Map<String, Object>> answers = new ArrayList<>();
    for (JsonNode q : session.get("questions")) {
      String type = q.get("questionType").asText();
      String ans = "MCQ".equals(type) ? "N·m" : ("NUMERICAL".equals(type) ? "200 J" : "centripetal force changes velocity direction");
      answers.add(Map.of("questionId", q.get("id").asLong(), "answer", ans));
    }

    // 6. Submit Exam -> Auto Evaluate + Store Marksheet + Simulated Gmail Log
    MvcResult subRes = mockMvc.perform(post("/api/exams/" + attemptId + "/submit")
            .header("Authorization", "Bearer " + token)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(Map.of(
                "durationSecondsTaken", 120,
                "sendEmailReport", true,
                "answers", answers
            ))))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.status").value("EVALUATED"))
        .andExpect(jsonPath("$.percentage").value(100.0))
        .andExpect(jsonPath("$.grade").value("A1"))
        .andExpect(jsonPath("$.emailedToStudent").value(true))
        .andReturn();

    assertThat(objectMapper.readTree(subRes.getResponse().getContentAsString()).get("marksheetNumber").asText())
        .startsWith("ICSE27-");

    // 7. Download Marksheet PDF
    MvcResult msPdf = mockMvc.perform(get("/api/exams/" + attemptId + "/marksheet.pdf")
            .header("Authorization", "Bearer " + token))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_PDF))
        .andReturn();
    String msHeader = new String(Arrays.copyOfRange(msPdf.getResponse().getContentAsByteArray(), 0, 5), StandardCharsets.US_ASCII);
    assertThat(msHeader).isEqualTo("%PDF-");

    // 8. Planner + Analytics Dashboard
    mockMvc.perform(post("/api/planner")
            .header("Authorization", "Bearer " + token)
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"targetExamDate\":\"2027-02-22\",\"dailyLectureHours\":4.0,\"studyDaysPerWeek\":6,\"physicsRemainingPct\":60,\"chemistryRemainingPct\":70,\"mathematicsRemainingPct\":80}"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.weeklyHoursTotal").value(24.0))
        .andExpect(jsonPath("$.timetableSlots").isArray());

    mockMvc.perform(get("/api/analytics/dashboard")
            .header("Authorization", "Bearer " + token))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.totalExamsCompleted").value(1))
        .andExpect(jsonPath("$.averageExamScorePercent").value(100.0));
  }

  @Test
  void adminDashboardLeaderboardSupportAndSpaRoutesWork() throws Exception {
    MvcResult loginRes = mockMvc.perform(post("/api/auth/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"email\":\"admin@icsebank.edu\",\"password\":\"Admin@2027\"}"))
        .andExpect(status().isOk())
        .andReturn();
    String adminToken = objectMapper.readTree(loginRes.getResponse().getContentAsString()).get("token").asText();

    mockMvc.perform(get("/api/admin/syllabus-coverage")
            .header("Authorization", "Bearer " + adminToken))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.totalPrescribedChapters").value(36))
        .andExpect(jsonPath("$.completedChapters").value(36));

    mockMvc.perform(get("/api/leaderboard"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].rank").value(1));

    mockMvc.perform(post("/api/support/tickets")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"name\":\"Parent\",\"email\":\"parent@gmail.com\",\"category\":\"ACADEMIC_DOUBT\",\"subject\":\"Selina Ray Diagram Question\",\"message\":\"Please clarify sign convention for concave lens virtual image.\"}"))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.status").value("OPEN"));

    String[] spaRoutes = {
        "/", "/about", "/register", "/login", "/verify-email", "/dashboard",
        "/subjects/physics", "/subjects/chemistry", "/subjects/mathematics",
        "/chapters", "/notes/phy-force-work-energy", "/practice", "/exam",
        "/results", "/marksheet", "/planner", "/timetable", "/analytics",
        "/leaderboard", "/profile", "/admin", "/contact", "/privacy", "/terms"
    };
    for (String route : spaRoutes) {
      mockMvc.perform(get(route)).andExpect(status().isOk());
    }
  }
}
