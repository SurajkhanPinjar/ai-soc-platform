package io.aisoc.common.event;

import io.aisoc.common.model.LogLevel;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

/**
 * Represents a processed log enriched with
 * operational metadata.
 */
public record EnrichedLogEvent(

        UUID id,

        String application,

        String service,

        String host,

        LogLevel level,

        String message,

        Instant timestamp,

        String environment,

        String traceId,

        String correlationId,

        Map<String, Object> metadata

) {
}