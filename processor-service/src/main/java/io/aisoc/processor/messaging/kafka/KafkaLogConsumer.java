package io.aisoc.processor.messaging.kafka;

import io.aisoc.common.event.RawLogEvent;

public interface KafkaLogConsumer {

    void consume(RawLogEvent event);

}
