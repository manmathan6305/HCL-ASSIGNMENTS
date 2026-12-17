package com.hcl.assignment6.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.Map;

/**
 * Standardized error payload returned by @ControllerAdvice exception handlers.
 */
@Schema(description = "Standardized API error response")
public record ApiErrorResponse(
        @Schema(description = "UTC timestamp when the error occurred", example = "2026-12-17T03:45:00Z")
        Instant timestamp,

        @Schema(description = "HTTP status code", example = "400")
        int status,

        @Schema(description = "HTTP reason phrase", example = "Bad Request")
        String error,

        @Schema(description = "Human-readable error summary", example = "Validation failed for one or more fields")
        String message,

        @Schema(description = "Request URI path", example = "/api/v1/students")
        String path,

        @Schema(description = "Field-level validation errors (empty if not applicable)")
        Map<String, String> fieldErrors
) {
}
