package io.aisoc.common.event;

import io.aisoc.common.model.IncidentSeverity;

import java.time.Instant;
import java.util.UUID;

/**
 * Event published when an incident
 * requires notification.
 */
public record AlertNotificationEvent(

        UUID incidentId,

        IncidentSeverity severity,

        String title,

        String message,

        Instant createdAt

) {
}