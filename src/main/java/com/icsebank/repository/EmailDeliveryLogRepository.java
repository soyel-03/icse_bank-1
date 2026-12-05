package com.icsebank.repository;

import com.icsebank.entity.EmailDeliveryLog;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailDeliveryLogRepository extends JpaRepository<EmailDeliveryLog, Long> {
  List<EmailDeliveryLog> findTop50ByOrderByCreatedAtDesc();
  List<EmailDeliveryLog> findByUserIdOrderByCreatedAtDesc(Long userId);
}
