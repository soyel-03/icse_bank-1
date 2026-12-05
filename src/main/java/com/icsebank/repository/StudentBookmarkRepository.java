package com.icsebank.repository;

import com.icsebank.entity.StudentBookmark;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface StudentBookmarkRepository extends JpaRepository<StudentBookmark, Long> {
  @Query("SELECT b FROM StudentBookmark b JOIN FETCH b.chapter c JOIN FETCH c.subject WHERE b.user.id = :userId ORDER BY b.createdAt DESC")
  List<StudentBookmark> findByUserIdWithChapter(Long userId);

  List<StudentBookmark> findByUserIdAndChapterIdOrderByCreatedAtDesc(Long userId, Long chapterId);
}
