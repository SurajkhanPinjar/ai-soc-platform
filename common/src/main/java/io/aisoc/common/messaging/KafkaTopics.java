package io.aisoc.common.messaging;

public final class KafkaTopics {

    private KafkaTopics() {
    }

    public static final String RAW_LOGS = "logs.raw";

    public static final String PROCESSED_LOGS = "logs.processed";

    public static final String AI_ANALYSIS_REQUEST = "ai.analysis.request";

    public static final String AI_ANALYSIS_COMPLETED = "ai.analysis.completed";

    public static final String ALERTS_CREATED = "alerts.created";

}