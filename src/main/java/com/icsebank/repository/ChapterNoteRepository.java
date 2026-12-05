package com.icsebank.repository;

import com.icsebank.entity.ChapterNote;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChapterNoteRepository extends JpaRepository<ChapterNote, Long> {
  Optional<ChapterNote> findByChapterId(Long chapterId);
  boolean existsByChapterId(Long chapterId);
}
