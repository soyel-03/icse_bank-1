package com.icsebank.repository;

import com.icsebank.entity.StudentTopicProgress;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentTopicProgressRepository extends JpaRepository<StudentTopicProgress, Long> {
  List<StudentTopicProgress> findByUserId(Long userId);
  List<StudentTopicProgress> findByUserIdAndChapterId(Long userId, Long chapterId);
  Optional<StudentTopicProgress> findByUserIdAndTopicId(Long userId, Long topicId);
  long countByUserIdAndCompletedTrue(Long userId);
}
