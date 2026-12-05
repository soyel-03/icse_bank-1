package com.icsebank.repository;

import com.icsebank.entity.TimetableSlot;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TimetableSlotRepository extends JpaRepository<TimetableSlot, Long> {
  List<TimetableSlot> findByStudyPlanIdOrderBySlotOrderAsc(Long studyPlanId);
  void deleteByStudyPlanId(Long studyPlanId);
}
