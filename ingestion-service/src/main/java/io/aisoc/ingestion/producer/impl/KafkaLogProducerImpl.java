package io.aisoc.ingestion.producer.impl;

import io.aisoc.common.event.RawLogEvent;
import io.aisoc.ingestion.config.KafkaTopics;
import io.aisoc.ingestion.producer.KafkaLogProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaLogProducerImpl implements KafkaLogProducer {

    private final KafkaTemplate<String, RawLogEvent> kafkaTemplate;

    @Override
    public void publish(RawLogEvent event) {

        log.info(
                "Publishing log event. id={}, application={}, level={}",
                event.id(),
                event.application(),
                event.level()
        );

        kafkaTemplate.send(
                KafkaTopics.RAW_LOGS,
                event.id().toString(),
                event
        );

    }
}