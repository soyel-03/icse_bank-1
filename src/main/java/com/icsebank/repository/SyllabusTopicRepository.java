package com.icsebank.repository;

import com.icsebank.entity.SyllabusTopic;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SyllabusTopicRepository extends JpaRepository<SyllabusTopic, Long> {
  List<SyllabusTopic> findByChapterIdOrderByDisplayOrderAsc(Long chapterId);
  long countByChapterId(Long chapterId);
}
