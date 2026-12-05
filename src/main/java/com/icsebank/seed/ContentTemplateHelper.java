package com.icsebank.seed;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.icsebank.entity.*;
import java.util.*;

public final class ContentTemplateHelper {

  private static final ObjectMapper JSON = new ObjectMapper();

  private ContentTemplateHelper() {}

  public record ChapterSpec(
      String introduction,
      String importance,
      String prerequisites,
      String theoryHtml,
      String svgDiagram,
      String diagramTitle,
      List<Map<String, Object>> formulae,
      List<Map<String, Object>> solvedExamples,
      List<String> commonExamTopics,
      List<String> commonMistakes
  ) {}

  public static void populateStructuredPhysicsChapter(
      Chapter ch, ChapterNote note, List<SyllabusTopic> topics, ChapterSpec spec) {
    populateStructuredChapter(ch, note, topics, spec,
        "Always write Physics numericals in 7 steps: Given → Required → Formula → Substitution → Calculation → Final Answer with SI Unit → Explanation.",
        "Every Physics ray/circuit/pulley diagram must include arrowheads, proper labels, and direction conventions.");
  }

  public static void populateStructuredChapter(
      Chapter ch, ChapterNote note, List<SyllabusTopic> topics, ChapterSpec spec,
      String subjectAnswerGuidance, String subjectVisualNote) {

    List<String> topicTitles = topics.stream().map(SyllabusTopic::getTopicTitle).toList();
    List<String> objectives = topics.stream().map(SyllabusTopic::getLearningObjective).toList();

    Map<String, Object> sec1 = new LinkedHashMap<>();
    sec1.put("introduction", spec.introduction());
    sec1.put("importance", spec.importance());
    sec1.put("learningObjectives", objectives);
    sec1.put("prerequisites", spec.prerequisites());
    sec1.put("topicsCovered", topicTitles);
    sec1.put("estimatedReadingMinutes", ch.getEstimatedReadingMinutes());
    sec1.put("estimatedPracticeMinutes", ch.getEstimatedPracticeMinutes());
    sec1.put("textbookReference", ch.getTextbookChapterRef());
    sec1.put("excludedTopicsNote", ch.getExcludedTopicsNote());

    List<Map<String, Object>> sec3 = List.of(
        Map.of(
            "title", spec.diagramTitle(),
            "type", "Scientific / Concept Diagram",
            "svg", spec.svgDiagram(),
            "explanation", subjectVisualNote + " Click 'Zoom Diagram' to inspect all labels clearly."
        )
    );

    Map<String, Object> sec6 = new LinkedHashMap<>();
    sec6.put("importantTopics", spec.commonExamTopics());
    sec6.put("commonMistakes", spec.commonMistakes());
    sec6.put("answerWritingGuidance", subjectAnswerGuidance);
    sec6.put("markingSchemeExpectations", "CISCE awards step marks for correct formula/equation, proper substitution, accurate SI units/states, and labelled sketches. Note: Never assume any specific board question is guaranteed.");

    Map<String, Object> sec9 = new LinkedHashMap<>();
    sec9.put("summary", spec.introduction() + " Review every formula, diagram, and exception in this chapter before attempting the timed chapter exam.");
    sec9.put("quickRevisionPoints", spec.commonExamTopics());
    sec9.put("formulaSheet", spec.formulae());
    sec9.put("mindMapNodes", topicTitles);
    sec9.put("finalChecklist", List.of(
        "Read all Section 2 theory definitions and laws",
        "Practised drawing and labelling the Section 3 diagram",
        "Memorised Section 4 formulae with SI units and sign conventions",
        "Solved Section 5 worked examples without looking at the solution",
        "Completed Practice Questions & scored ≥ 75% in the Chapter Online Exam"
    ));

    note.setChapter(ch);
    note.setSec1OverviewJson(toJson(sec1));
    note.setSec2TheoryHtml(spec.theoryHtml());
    note.setSec3VisualsJson(toJson(sec3));
    note.setSec4FormulaeJson(toJson(spec.formulae()));
    note.setSec5SolvedExamplesJson(toJson(spec.solvedExamples()));
    note.setSec6ExamPrepJson(toJson(sec6));
    note.setSec7PracticeSummary("Attempt MCQs, Numericals, Short-Answer, Structured, Diagram-Based, and HOTS questions linked to " + ch.getTitle() + " in the Practice Arena.");
    note.setSec8AnswerKeyNotes("Every question includes CISCE marking-scheme step points, accepted alternative methods, and final answer verification.");
    note.setSec9RevisionJson(toJson(sec9));
  }

  public static Map<String, Object> formula(
      String name, String formula, String symbols, String siUnit,
      String condition, String signConvention, String derivation, String usageExample) {
    Map<String, Object> m = new LinkedHashMap<>();
    m.put("name", name);
    m.put("formula", formula);
    m.put("symbols", symbols);
    m.put("siUnit", siUnit);
    m.put("condition", condition);
    m.put("signConvention", signConvention);
    m.put("derivation", derivation);
    m.put("usageExample", usageExample);
    return m;
  }

  public static Map<String, Object> physicsNumerical(
      String level, String problem, String given, String required,
      String formula, String substitution, String calculation, String finalAnswer, String explanation) {
    Map<String, Object> m = new LinkedHashMap<>();
    m.put("level", level);
    m.put("problem", problem);
    m.put("given", given);
    m.put("required", required);
    m.put("formula", formula);
    m.put("substitution", substitution);
    m.put("calculation", calculation);
    m.put("finalAnswer", finalAnswer);
    m.put("solution", "Given: " + given + " | Formula: " + formula + " | Substitution: " + substitution + " | Final Answer: " + finalAnswer + ". " + explanation);
    return m;
  }

  public static Map<String, Object> example(String level, String problem, String solution) {
    Map<String, Object> m = new LinkedHashMap<>();
    m.put("level", level);
    m.put("problem", problem);
    m.put("solution", solution);
    return m;
  }

  public static String toJson(Object obj) {
    try {
      return JSON.writeValueAsString(obj);
    } catch (Exception e) {
      throw new IllegalStateException(e);
    }
  }
}
