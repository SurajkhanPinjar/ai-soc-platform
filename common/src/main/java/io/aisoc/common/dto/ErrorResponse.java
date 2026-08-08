package io.aisoc.common.dto;

import java.time.Instant;
import java.util.List;

/**
 * Standard error response.
 */
public record ErrorResponse(

        int status,

        String error,

        String message,

        List<String> details,

        Instant timestamp

) {
}