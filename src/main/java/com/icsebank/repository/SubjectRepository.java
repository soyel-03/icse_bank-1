package com.icsebank.repository;

import com.icsebank.entity.Subject;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
  List<Subject> findAllByOrderByDisplayOrderAsc();
  Optional<Subject> findBySlugIgnoreCase(String slug);
  Optional<Subject> findByCodeIgnoreCase(String code);
}
