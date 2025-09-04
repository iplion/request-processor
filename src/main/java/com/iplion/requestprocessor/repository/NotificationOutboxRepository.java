package com.iplion.requestprocessor.repository;

import com.iplion.requestprocessor.model.entity.OutboxMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationOutboxRepository extends JpaRepository<OutboxMessage, UUID> {
    List<OutboxMessage> findAllBySentFalse(org.springframework.data.domain.Pageable pageable);
}
