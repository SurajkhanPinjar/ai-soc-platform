package io.aisoc.ingestion.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic rawLogsTopic() {

        return new NewTopic(
                KafkaTopics.RAW_LOGS,
                3,
                (short) 1
        );

    }

    @Bean
    public NewTopic processedLogsTopic() {

        return new NewTopic(
                KafkaTopics.PROCESSED_LOGS,
                3,
                (short) 1
        );

    }

    @Bean
    public NewTopic aiAnalysisTopic() {

        return new NewTopic(
                KafkaTopics.AI_ANALYSIS,
                3,
                (short) 1
        );

    }

    @Bean
    public NewTopic alertsTopic() {

        return new NewTopic(
                KafkaTopics.ALERTS,
                3,
                (short) 1
        );

    }

}