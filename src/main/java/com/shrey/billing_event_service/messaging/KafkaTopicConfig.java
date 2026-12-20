package com.shrey.billing_event_service.messaging;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    public static final String USAGE_EVENTS_TOPIC = "usage-events";

    @Bean
    public NewTopic usageEventsTopic() {
        return TopicBuilder.name(USAGE_EVENTS_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }
}