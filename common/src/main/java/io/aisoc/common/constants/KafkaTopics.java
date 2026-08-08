package io.aisoc.common.constants;

/**
 * Centralized Kafka topic names used across the platform.
 */
public final class KafkaTopics {

    private KafkaTopics() {
    }

    public static final String RAW_LOGS = "logs.raw";

    public static final String ENRICHED_LOGS = "logs.enriched";

    public static final String INCIDENT_ANALYSIS = "incident.analysis";

    public static final String ALERT_NOTIFICATION = "alerts.notification";

}