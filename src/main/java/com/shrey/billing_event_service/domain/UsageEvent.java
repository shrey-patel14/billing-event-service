package com.shrey.billing_event_service.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(
    name = "usage_events",
    indexes = @Index(name = "idx_usage_account_time", columnList = "account_id, occurred_at")
)
@Getter
@Setter
@NoArgsConstructor
public class UsageEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 64)
    private String eventId;               // from the producer; unique = duplicate guard

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private UsageType type;

    @Column(nullable = false, precision = 12, scale = 3)
    private BigDecimal quantity;

    @Column(nullable = false)
    private Instant occurredAt;           // when the usage happened

    @Column(precision = 12, scale = 4)
    private BigDecimal charge;            // null until the event is rated

    @Column(nullable = false, updatable = false)
    private Instant receivedAt;           // when our system got it

    @PrePersist
    void onCreate() {
        this.receivedAt = Instant.now();
    }
}