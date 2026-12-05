package com.icsebank.repository;

import com.icsebank.entity.Chapter;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ChapterRepository extends JpaRepository<Chapter, Long> {
  @Query("SELECT c FROM Chapter c JOIN FETCH c.subject s ORDER BY s.displayOrder ASC, c.chapterNumber ASC")
  List<Chapter> findAllWithSubjectOrdered();

  @Query("SELECT c FROM Chapter c JOIN FETCH c.subject s WHERE LOWER(s.slug) = LOWER(:slug) ORDER BY c.chapterNumber ASC")
  List<Chapter> findBySubjectSlugOrdered(String slug);

  @Query("SELECT c FROM Chapter c JOIN FETCH c.subject WHERE c.slug = :slug")
  Optional<Chapter> findBySlugWithSubject(String slug);

  @Query("SELECT c FROM Chapter c JOIN FETCH c.subject WHERE c.id = :id")
  Optional<Chapter> findByIdWithSubject(Long id);
}
