package io.aisoc.processor.messaging.kafka.impl;

import io.aisoc.common.event.RawLogEvent;
import io.aisoc.common.messaging.KafkaTopics;
import io.aisoc.processor.messaging.kafka.KafkaLogConsumer;
import io.aisoc.processor.service.LogProcessingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaLogConsumerImpl implements KafkaLogConsumer {

    private final LogProcessingService logProcessingService;

    @Override
    @KafkaListener(
            topics = KafkaTopics.RAW_LOGS,
            groupId = "processor-service",
            containerFactory = "kafkaListenerContainerFactory")
    public void consume(RawLogEvent event) {

        log.info(
                "Received log event id={}, application={}",
                event.id(),
                event.application());

        logProcessingService.process(event);
    }
}