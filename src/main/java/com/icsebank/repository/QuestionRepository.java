package com.icsebank.repository;

import com.icsebank.entity.Difficulty;
import com.icsebank.entity.Question;
import com.icsebank.entity.QuestionType;
import com.icsebank.entity.UsageMode;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface QuestionRepository extends JpaRepository<Question, Long> {
  @Query("SELECT q FROM Question q JOIN FETCH q.chapter c JOIN FETCH c.subject s LEFT JOIN FETCH q.topic WHERE c.id = :chapterId")
  List<Question> findByChapterIdWithContext(Long chapterId);

  @Query("SELECT q FROM Question q JOIN FETCH q.chapter c JOIN FETCH c.subject s LEFT JOIN FETCH q.topic WHERE LOWER(s.slug) = LOWER(:subjectSlug)")
  List<Question> findBySubjectSlugWithContext(String subjectSlug);

  @Query("SELECT q FROM Question q JOIN FETCH q.chapter c JOIN FETCH c.subject s LEFT JOIN FETCH q.topic " +
         "WHERE (:chapterId IS NULL OR c.id = :chapterId) " +
         "AND (:subjectSlug IS NULL OR LOWER(s.slug) = LOWER(:subjectSlug)) " +
         "AND (:questionType IS NULL OR q.questionType = :questionType) " +
         "AND (:difficulty IS NULL OR q.difficulty = :difficulty) " +
         "AND (:usageMode IS NULL OR q.usageMode = :usageMode OR q.usageMode = com.icsebank.entity.UsageMode.BOTH)")
  List<Question> searchQuestions(Long chapterId, String subjectSlug, QuestionType questionType, Difficulty difficulty, UsageMode usageMode);

  long countByChapterId(Long chapterId);
}
