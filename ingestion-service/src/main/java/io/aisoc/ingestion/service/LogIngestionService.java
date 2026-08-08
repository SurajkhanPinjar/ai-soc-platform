package io.aisoc.ingestion.service;

import io.aisoc.ingestion.dto.LogRequest;

public interface LogIngestionService {

    void ingest(LogRequest request);

}