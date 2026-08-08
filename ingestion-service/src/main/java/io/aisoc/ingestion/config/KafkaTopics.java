package io.aisoc.ingestion.config;

public final class KafkaTopics {

    private KafkaTopics() {
    }

    public static final String RAW_LOGS = "logs.raw";

    public static final String PROCESSED_LOGS = "logs.processed";

    public static final String AI_ANALYSIS = "ai.analysis.completed";

    public static final String ALERTS = "alerts.created";

}