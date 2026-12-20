package com.shrey.billing_event_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BillingEventServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingEventServiceApplication.class, args);
    }
}