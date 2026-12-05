package com.icsebank.repository;

import com.icsebank.entity.User;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByEmailIgnoreCase(String email);
  boolean existsByEmailIgnoreCase(String email);
  Optional<User> findByVerificationToken(String token);
  List<User> findByLeaderboardOptInTrue();
  List<User> findByEmailVerifiedFalseAndVerificationExpiresAtBefore(LocalDateTime time);
}
