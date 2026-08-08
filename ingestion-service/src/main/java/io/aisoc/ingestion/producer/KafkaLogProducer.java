package io.aisoc.ingestion.producer;

import io.aisoc.common.event.RawLogEvent;

public interface KafkaLogProducer {

    void publish(RawLogEvent event);

}