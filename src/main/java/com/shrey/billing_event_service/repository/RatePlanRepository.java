package com.shrey.billing_event_service.repository;

import com.shrey.billing_event_service.domain.RatePlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatePlanRepository extends JpaRepository<RatePlan, Long> {
}