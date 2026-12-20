package com.shrey.billing_event_service.repository;

import com.shrey.billing_event_service.domain.UsageEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsageEventRepository extends JpaRepository<UsageEvent, Long> {

    boolean existsByEventId(String eventId);
}