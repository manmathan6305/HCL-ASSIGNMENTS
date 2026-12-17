package com.hcl.assignment6.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Response DTO returned by Student REST endpoints.
 */
@Schema(description = "Student record representation returned by the API")
public record StudentResponse(
        @Schema(description = "Database primary key", example = "1")
        Long id,

        @Schema(description = "Unique student roll code", example = "S101")
        String rollCode,

        @Schema(description = "Student full name", example = "Aarav Sharma")
        String fullName,

        @Schema(description = "University email address", example = "aarav.sharma@hcluniv.edu")
        String email,

        @Schema(description = "Academic department", example = "CSE")
        String department,

        @Schema(description = "Marks scored (0-100)", example = "88")
        Integer marks,

        @Schema(description = "Grade Point Average (0.00-10.00)", example = "8.80")
        BigDecimal gpa,

        @Schema(description = "Derived letter grade", example = "A")
        String grade
) {
}
