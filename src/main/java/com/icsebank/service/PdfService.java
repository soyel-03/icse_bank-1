package com.icsebank.service;

import com.icsebank.dto.AcademicDtos.*;
import com.icsebank.dto.ExamAndPlannerDtos.AnswerReviewDto;
import com.icsebank.dto.ExamAndPlannerDtos.ExamResultDto;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class PdfService {

  private static final Color NAVY = new Color(11, 31, 58);
  private static final Color EMERALD = new Color(15, 138, 95);
  private static final Color GOLD = new Color(197, 155, 39);
  private static final Color SLATE_BG = new Color(243, 246, 250);
  private static final Color BORDER_GRAY = new Color(214, 221, 230);

  private static Font pdfFont(float size, boolean bold, Color color) {
    return new Font(Font.HELVETICA, size, bold ? Font.BOLD : Font.NORMAL, color);
  }

  public byte[] generateMarksheetPdf(ExamResultDto result) {
    try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
      Document doc = new Document(PageSize.A4, 36, 36, 36, 36);
      PdfWriter.getInstance(doc, out);
      doc.open();

      Font brandFont = pdfFont(18, true, Color.WHITE);
      Font subBrandFont = pdfFont(10, false, new Color(224, 234, 248));
      Font sectionTitleFont = pdfFont(12, true, NAVY);
      Font labelFont = pdfFont(9.5f, true, new Color(65, 80, 100));
      Font valueFont = pdfFont(10, false, Color.BLACK);
      Font smallFont = pdfFont(8.8f, false, new Color(75, 85, 99));

      // Header Banner
      PdfPTable banner = new PdfPTable(1);
      banner.setWidthPercentage(100);
      PdfPCell bannerCell = new PdfPCell();
      bannerCell.setBackgroundColor(NAVY);
      bannerCell.setPadding(16);
      bannerCell.setBorderColor(GOLD);
      bannerCell.setBorderWidthBottom(3f);
      Paragraph pTitle = new Paragraph("ICSE BANK 2027 — OFFICIAL ASSESSMENT MARKSHEET", brandFont);
      Paragraph pTag = new Paragraph("Learn Smart. Practise Hard. Achieve More. | Class 10 Board Preparation Platform", subBrandFont);
      bannerCell.addElement(pTitle);
      bannerCell.addElement(pTag);
      banner.addCell(bannerCell);
      doc.add(banner);
      doc.add(Chunk.NEWLINE);

      // Candidate & Assessment Details Table
      PdfPTable info = new PdfPTable(2);
      info.setWidthPercentage(100);
      info.setWidths(new float[]{1f, 1f});
      addInfoCell(info, "Candidate Name", result.studentName(), labelFont, valueFont);
      addInfoCell(info, "Marksheet Number", result.marksheetNumber(), labelFont, valueFont);
      addInfoCell(info, "Email", result.studentEmail(), labelFont, valueFont);
      addInfoCell(info, "School", result.schoolName() != null ? result.schoolName() : "ICSE Class 10 Candidate", labelFont, valueFont);
      addInfoCell(info, "Subject / Chapter", result.subjectName() + " — " + result.chapterTitle(), labelFont, valueFont);
      addInfoCell(info, "Evaluated On", result.submittedAt() != null
          ? result.submittedAt().format(DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm"))
          : "Completed", labelFont, valueFont);
      doc.add(info);
      doc.add(Chunk.NEWLINE);

      // Score Summary Strip
      PdfPTable scoreBar = new PdfPTable(4);
      scoreBar.setWidthPercentage(100);
      addScoreTile(scoreBar, "OBTAINED MARKS", String.format("%.1f / %.1f", result.obtainedMarks(), result.totalMarks()), NAVY);
      addScoreTile(scoreBar, "PERCENTAGE", String.format("%.1f%%", result.percentage()), EMERALD);
      addScoreTile(scoreBar, "ICSE GRADE", result.grade(), GOLD);
      addScoreTile(scoreBar, "TIME TAKEN", (result.durationSecondsTaken() / 60) + " min " + (result.durationSecondsTaken() % 60) + " sec", NAVY);
      doc.add(scoreBar);
      doc.add(Chunk.NEWLINE);

      // Question-by-Question Evaluation Table
      Paragraph qHeading = new Paragraph("Question-by-Question Evaluation Summary", sectionTitleFont);
      qHeading.setSpacingAfter(6f);
      doc.add(qHeading);

      PdfPTable qTable = new PdfPTable(5);
      qTable.setWidthPercentage(100);
      qTable.setWidths(new float[]{0.6f, 3.2f, 1.5f, 1.5f, 0.9f});
      addHeaderCell(qTable, "#");
      addHeaderCell(qTable, "Question & Topic");
      addHeaderCell(qTable, "Your Answer");
      addHeaderCell(qTable, "Expected Answer");
      addHeaderCell(qTable, "Marks");

      int idx = 1;
      for (AnswerReviewDto ans : result.answers()) {
        qTable.addCell(makeBodyCell(String.valueOf(idx++), smallFont, Color.WHITE));
        String qText = ans.promptText().length() > 110 ? ans.promptText().substring(0, 107) + "..." : ans.promptText();
        qTable.addCell(makeBodyCell(qText + "\n[" + ans.topicTitle() + "]", smallFont, Color.WHITE));
        qTable.addCell(makeBodyCell(ans.studentAnswer() == null || ans.studentAnswer().isBlank() ? "(Unanswered)" : ans.studentAnswer(), smallFont, Color.WHITE));
        qTable.addCell(makeBodyCell(ans.correctAnswer(), smallFont, Color.WHITE));
        Color markColor = ans.correct() ? new Color(232, 248, 241) : new Color(254, 242, 242);
        qTable.addCell(makeBodyCell(String.format("%.1f / %.1f", ans.marksAwarded(), ans.maxMarks()), smallFont, markColor));
      }
      doc.add(qTable);
      doc.add(Chunk.NEWLINE);

      // Weakness Detection & Recommendations
      Paragraph wHeading = new Paragraph("Weakness Detection & Study Recommendations", sectionTitleFont);
      wHeading.setSpacingAfter(4f);
      doc.add(wHeading);

      if (result.weakTopics() == null || result.weakTopics().isEmpty()) {
        doc.add(new Paragraph("• Strong mastery demonstrated across all assessed topics in this paper.", valueFont));
      } else {
        for (String weak : result.weakTopics()) {
          doc.add(new Paragraph("• Needs Revision: " + weak, valueFont));
        }
      }
      if (result.recommendations() != null) {
        for (String rec : result.recommendations()) {
          doc.add(new Paragraph("  → " + rec, smallFont));
        }
      }

      doc.add(Chunk.NEWLINE);
      Paragraph footer = new Paragraph(
          "Generated by ICSE BANK 2027 Assessment Engine | Syllabus Authority: CISCE Class 10 (2027)",
          smallFont);
      footer.setAlignment(Element.ALIGN_CENTER);
      doc.add(footer);

      doc.close();
      return out.toByteArray();
    } catch (Exception e) {
      throw new IllegalStateException("Failed to generate marksheet PDF", e);
    }
  }

  public byte[] generateChapterNotesPdf(ChapterDetailDto detail) {
    try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
      Document doc = new Document(PageSize.A4, 36, 36, 36, 36);
      PdfWriter.getInstance(doc, out);
      doc.open();

      Font titleFont = pdfFont(16, true, Color.WHITE);
      Font subFont = pdfFont(9.5f, false, new Color(220, 232, 246));
      Font h2Font = pdfFont(12, true, NAVY);
      Font bodyFont = pdfFont(9.8f, false, Color.BLACK);
      Font boldFont = pdfFont(9.8f, true, NAVY);

      PdfPTable banner = new PdfPTable(1);
      banner.setWidthPercentage(100);
      PdfPCell cell = new PdfPCell();
      cell.setBackgroundColor(NAVY);
      cell.setPadding(14);
      cell.setBorderColor(EMERALD);
      cell.setBorderWidthBottom(3f);
      cell.addElement(new Paragraph("ICSE BANK 2027 — " + detail.chapter().subjectName().toUpperCase(), subFont));
      cell.addElement(new Paragraph("Chapter " + detail.chapter().chapterNumber() + ": " + detail.chapter().title(), titleFont));
      cell.addElement(new Paragraph("Reference: " + detail.chapter().textbookChapterRef() + " | Status: " + detail.chapter().syllabusStatus(), subFont));
      banner.addCell(cell);
      doc.add(banner);
      doc.add(Chunk.NEWLINE);

      ChapterNoteDto notes = detail.notes();
      if (notes != null) {
        addSectionHeader(doc, "1. Chapter Overview", h2Font);
        Object intro = notes.overview().getOrDefault("introduction", "");
        doc.add(new Paragraph(String.valueOf(intro), bodyFont));
        doc.add(Chunk.NEWLINE);

        addSectionHeader(doc, "2. Complete Theory Summary", h2Font);
        String plainTheory = notes.theoryHtml()
            .replaceAll("(?i)<h[1-6][^>]*>", "\n")
            .replaceAll("(?i)</h[1-6]>", "\n")
            .replaceAll("(?i)<li[^>]*>", "\n• ")
            .replaceAll("(?i)<br\\s*/?>", "\n")
            .replaceAll("(?i)</p>", "\n")
            .replaceAll("<[^>]+>", "")
            .replaceAll("&nbsp;", " ")
            .replaceAll("&rarr;", "->")
            .replaceAll("&times;", "x")
            .replaceAll("&Delta;", "Delta ")
            .replaceAll("\\n{3,}", "\n\n")
            .trim();
        doc.add(new Paragraph(plainTheory, bodyFont));
        doc.add(Chunk.NEWLINE);

        addSectionHeader(doc, "4. Important Formulae & Facts", h2Font);
        for (Map<String, Object> f : notes.formulae()) {
          doc.add(new Paragraph("• " + f.getOrDefault("name", "") + ": " + f.getOrDefault("formula", "")
              + "  [SI Unit: " + f.getOrDefault("siUnit", "-") + "]", boldFont));
          doc.add(new Paragraph("  Symbols: " + f.getOrDefault("symbols", "") + " | Condition: " + f.getOrDefault("condition", ""), bodyFont));
        }
        doc.add(Chunk.NEWLINE);

        addSectionHeader(doc, "5. Solved Examples", h2Font);
        int exNum = 1;
        for (Map<String, Object> ex : notes.solvedExamples()) {
          doc.add(new Paragraph("Example " + (exNum++) + " (" + ex.getOrDefault("level", "Board Level") + "): " + ex.getOrDefault("problem", ""), boldFont));
          doc.add(new Paragraph("Solution: " + ex.getOrDefault("solution", ""), bodyFont));
          doc.add(Chunk.NEWLINE);
        }

        addSectionHeader(doc, "9. Quick Revision & Formula Sheet", h2Font);
        doc.add(new Paragraph(String.valueOf(notes.revision().getOrDefault("summary", "")), bodyFont));
      }

      doc.close();
      return out.toByteArray();
    } catch (Exception e) {
      throw new IllegalStateException("Failed to generate chapter notes PDF", e);
    }
  }

  private void addSectionHeader(Document doc, String text, Font font) throws DocumentException {
    Paragraph p = new Paragraph(text, font);
    p.setSpacingBefore(6f);
    p.setSpacingAfter(4f);
    doc.add(p);
  }

  private void addInfoCell(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
    PdfPCell cell = new PdfPCell();
    cell.setBackgroundColor(SLATE_BG);
    cell.setBorderColor(BORDER_GRAY);
    cell.setPadding(7);
    cell.addElement(new Paragraph(label, labelFont));
    cell.addElement(new Paragraph(value != null ? value : "-", valueFont));
    table.addCell(cell);
  }

  private void addScoreTile(PdfPTable table, String title, String value, Color accent) {
    PdfPCell cell = new PdfPCell();
    cell.setBackgroundColor(Color.WHITE);
    cell.setBorderColor(accent);
    cell.setBorderWidth(1.5f);
    cell.setPadding(9);
    Paragraph p1 = new Paragraph(title, pdfFont(8.5f, true, accent));
    Paragraph p2 = new Paragraph(value, pdfFont(13f, true, NAVY));
    p1.setAlignment(Element.ALIGN_CENTER);
    p2.setAlignment(Element.ALIGN_CENTER);
    cell.addElement(p1);
    cell.addElement(p2);
    table.addCell(cell);
  }

  private void addHeaderCell(PdfPTable table, String text) {
    PdfPCell cell = new PdfPCell(new Phrase(text, pdfFont(9.5f, true, Color.WHITE)));
    cell.setBackgroundColor(NAVY);
    cell.setPadding(6);
    cell.setBorderColor(BORDER_GRAY);
    table.addCell(cell);
  }

  private PdfPCell makeBodyCell(String text, Font font, Color bg) {
    PdfPCell cell = new PdfPCell(new Phrase(text, font));
    cell.setBackgroundColor(bg);
    cell.setPadding(5);
    cell.setBorderColor(BORDER_GRAY);
    return cell;
  }
}
