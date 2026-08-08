package io.aisoc.ingestion.mapper;

import io.aisoc.common.event.RawLogEvent;
import io.aisoc.ingestion.dto.LogRequest;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class LogEventMapper {

    public RawLogEvent toRawLogEvent(LogRequest request) {

        return new RawLogEvent(

                UUID.randomUUID(),

                request.application(),

                request.service(),

                request.host(),

                request.level(),

                request.message(),

                Instant.now()

        );

    }

}