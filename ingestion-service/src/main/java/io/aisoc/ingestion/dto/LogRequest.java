package io.aisoc.ingestion.dto;

import io.aisoc.common.model.LogLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LogRequest(

        @NotBlank
        String application,

        @NotBlank
        String service,

        @NotBlank
        String host,

        @NotNull
        LogLevel level,

        @NotBlank
        String message

) {
}