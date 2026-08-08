package io.aisoc.common.event;

import io.aisoc.common.model.IncidentSeverity;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * AI generated incident analysis.
 */
public record IncidentAnalysisEvent(

        UUID incidentId,

        IncidentSeverity severity,

        String summary,

        String rootCause,

        List<String> recommendations,

        Instant generatedAt

) {
}