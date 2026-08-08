package io.aisoc.ingestion.service.impl;

import io.aisoc.common.event.RawLogEvent;
import io.aisoc.ingestion.dto.LogRequest;
import io.aisoc.ingestion.mapper.LogEventMapper;
import io.aisoc.ingestion.producer.KafkaLogProducer;
import io.aisoc.ingestion.service.LogIngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogIngestionServiceImpl implements LogIngestionService {

    private final LogEventMapper mapper;

    private final KafkaLogProducer producer;

    @Override
    public void ingest(LogRequest request) {

        RawLogEvent event = mapper.toRawLogEvent(request);

        producer.publish(event);

    }

}