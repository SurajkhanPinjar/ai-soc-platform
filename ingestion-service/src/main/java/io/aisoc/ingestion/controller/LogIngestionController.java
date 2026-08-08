package io.aisoc.ingestion.controller;

import io.aisoc.ingestion.dto.LogRequest;
import io.aisoc.ingestion.service.LogIngestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/logs")
@RequiredArgsConstructor
public class LogIngestionController {

    private final LogIngestionService logIngestionService;

    @PostMapping
    public ResponseEntity<Void> ingest(
            @Valid @RequestBody LogRequest request) {

        logIngestionService.ingest(request);

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .build();
    }

}