
package com.example.kafka_producer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic criarTopico() {
        return TopicBuilder.name("topico-mensagens")
                .partitions(1)
                .replicas(1)
                .build();
    }
}
