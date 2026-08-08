package io.aisoc.common.dto;

import java.time.Instant;

/**
 * Standard API response wrapper used across all services.
 *
 * @param <T> Response payload type
 */
public record ApiResponse<T>(

        boolean success,

        String message,

        T data,

        Instant timestamp

) {

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data, Instant.now());
    }

    public static <T> ApiResponse<T> failure(String message) {
        return new ApiResponse<>(false, message, null, Instant.now());
    }

}