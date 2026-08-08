package io.aisoc.common.event;

import io.aisoc.common.model.LogLevel;

import java.time.Instant;
import java.util.UUID;

/**
 * Represents the raw log received from an application
 * before any enrichment or processing.
 */
public record RawLogEvent(

        UUID id,

        String application,

        String service,

        String host,

        LogLevel level,

        String message,

        Instant timestamp

) {
}