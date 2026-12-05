package com.icsebank.repository;

import com.icsebank.entity.AttemptStatus;
import com.icsebank.entity.ExamAttempt;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ExamAttemptRepository extends JpaRepository<ExamAttempt, Long> {
  @Query("SELECT a FROM ExamAttempt a LEFT JOIN FETCH a.subject LEFT JOIN FETCH a.chapter JOIN FETCH a.user WHERE a.id = :id")
  Optional<ExamAttempt> findByIdWithDetails(Long id);

  @Query("SELECT a FROM ExamAttempt a LEFT JOIN FETCH a.subject LEFT JOIN FETCH a.chapter WHERE a.user.id = :userId ORDER BY a.startedAt DESC")
  List<ExamAttempt> findByUserIdOrderByStartedAtDesc(Long userId);

  List<ExamAttempt> findByStatusOrderByPercentageDesc(AttemptStatus status);

  @Query("SELECT a FROM ExamAttempt a JOIN FETCH a.user u LEFT JOIN FETCH a.subject s WHERE a.status = com.icsebank.entity.AttemptStatus.EVALUATED ORDER BY a.submittedAt DESC")
  List<ExamAttempt> findAllEvaluatedWithUserAndSubject();
}
