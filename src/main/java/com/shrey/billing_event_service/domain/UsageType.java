package com.shrey.billing_event_service.domain;

public enum UsageType {
    CALL,   // quantity = minutes
    DATA,   // quantity = megabytes
    SMS     // quantity = message count
}