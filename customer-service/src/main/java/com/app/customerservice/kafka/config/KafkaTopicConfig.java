package com.app.customerservice.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.TopicBuilder;

public class KafkaTopicConfig {

    @Bean
    public NewTopic bookingRequestedTopic() {
        return TopicBuilder
                .name("booking-requested-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic bookingResultTopic() {
        return TopicBuilder
                .name("booking-result-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
