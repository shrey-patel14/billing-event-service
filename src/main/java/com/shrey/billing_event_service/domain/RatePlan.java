package com.shrey.billing_event_service.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "rate_plans")
@Getter
@Setter
@NoArgsConstructor
public class RatePlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monthlyFee;

    @Column(nullable = false, precision = 10, scale = 4)
    private BigDecimal dataRatePerMb;

    @Column(nullable = false, precision = 10, scale = 4)
    private BigDecimal callRatePerMinute;

    @Column(nullable = false, precision = 10, scale = 4)
    private BigDecimal smsRate;
}