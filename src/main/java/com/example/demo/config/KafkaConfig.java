package com.example.demo.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {
    @Value("${app.kafka.topics.user-topic}")
    private String userTopic;

    @Value("${app.kafka.topics.order-topic}")
    private String orderTopic;


    @Value("${app.kafka.topics.notification-topic}")
    private String notificationTopic;

    // 自动创建Topic（如果不存在）
    @Bean
    public NewTopic userTopic() {
        return TopicBuilder.name(userTopic)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic orderTopic() {
        return TopicBuilder.name(orderTopic)
                .partitions(5)
                .replicas(1)
                .build();
    }
    @Bean
    public NewTopic notificationTopic() {
        return TopicBuilder.name(notificationTopic)
                .partitions(1)
                .replicas(1)
                .build();
    }
}
