package com.shrey.billing_event_service.messaging;

import com.shrey.billing_event_service.domain.UsageType;

import java.math.BigDecimal;
import java.time.Instant;

public record UsageEventMessage(
        String eventId,
        String accountNumber,
        UsageType type,
        BigDecimal quantity,
        Instant occurredAt
) {
}