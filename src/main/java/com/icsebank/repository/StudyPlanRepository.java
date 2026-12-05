package com.icsebank.repository;

import com.icsebank.entity.StudyPlan;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudyPlanRepository extends JpaRepository<StudyPlan, Long> {
  Optional<StudyPlan> findTopByUserIdOrderByUpdatedAtDesc(Long userId);
}
