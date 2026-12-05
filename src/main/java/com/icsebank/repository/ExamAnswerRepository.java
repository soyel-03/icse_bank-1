package com.icsebank.repository;

import com.icsebank.entity.ExamAnswer;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ExamAnswerRepository extends JpaRepository<ExamAnswer, Long> {
  @Query("SELECT ans FROM ExamAnswer ans JOIN FETCH ans.question q LEFT JOIN FETCH q.topic WHERE ans.attempt.id = :attemptId ORDER BY ans.id ASC")
  List<ExamAnswer> findByAttemptIdWithQuestion(Long attemptId);
}
