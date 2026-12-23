package org.example.etablissementservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.example.etablissementservice.events.ImportedElevesPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicsConfig {
    @Bean
    NewTopic importedElevesTopics() {
        return TopicBuilder.name(ImportedElevesPublisher.TOPIC)
                .partitions(1)
                .replicas(1)
                .build();
    }
}
