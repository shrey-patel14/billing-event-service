package com.shrey.billing_event_service.simulator;

import com.shrey.billing_event_service.domain.Account;
import com.shrey.billing_event_service.domain.AccountStatus;
import com.shrey.billing_event_service.domain.UsageType;
import com.shrey.billing_event_service.messaging.KafkaTopicConfig;
import com.shrey.billing_event_service.messaging.UsageEventMessage;
import com.shrey.billing_event_service.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@Component
@RequiredArgsConstructor
public class UsageSimulator {

    private final AccountRepository accountRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final JsonMapper jsonMapper;

    private List<String> accountNumbers = new ArrayList<>();
    private UsageEventMessage lastSent;

    @Scheduled(fixedRate = 2000)
    public void sendRandomUsage() {
        if (accountNumbers.isEmpty()) {
            accountNumbers = accountRepository.findAll().stream()
                    .map(Account::getAccountNumber)
                    .toList();
            if (accountNumbers.isEmpty()) return;   // seed data not ready yet
        }

        ThreadLocalRandom random = ThreadLocalRandom.current();

        // About 1 in 10 sends repeat the previous event, to test duplicate handling later
        UsageEventMessage message = (lastSent != null && random.nextInt(10) == 0)
                ? lastSent
                : newEvent(random);

        String json = jsonMapper.writeValueAsString(message);
        kafkaTemplate.send(KafkaTopicConfig.USAGE_EVENTS_TOPIC, message.accountNumber(), json);
        log.info("Sent {} {} {} for {}{}", message.eventId(), message.type(), message.quantity(),
                message.accountNumber(), message == lastSent ? " (DUPLICATE)" : "");
        lastSent = message;
    }

    private UsageEventMessage newEvent(ThreadLocalRandom random) {
        String accountNumber = accountNumbers.get(random.nextInt(accountNumbers.size()));
        UsageType type = UsageType.values()[random.nextInt(UsageType.values().length)];
        BigDecimal quantity = switch (type) {
            case CALL -> BigDecimal.valueOf(random.nextDouble(0.5, 30)).setScale(3, RoundingMode.HALF_UP);
            case DATA -> BigDecimal.valueOf(random.nextDouble(1, 500)).setScale(3, RoundingMode.HALF_UP);
            case SMS -> BigDecimal.ONE;
        };
        return new UsageEventMessage(UUID.randomUUID().toString(), accountNumber, type, quantity, Instant.now());
    }
}