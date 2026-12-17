package com.hcl.assignment6.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Partial update DTO used by PATCH requests; null fields are left unchanged.
 */
@Schema(description = "Payload for partial student updates (only non-null fields are updated)")
public record StudentPatchRequest(
        @Schema(description = "Updated roll code (optional)", example = "S110")
        @Pattern(regexp = "^S\\d{3,6}$", message = "Roll code must start with 'S' followed by 3 to 6 digits")
        String rollCode,

        @Schema(description = "Updated student name (optional)", example = "Priya K. Deshmukh")
        @Pattern(regexp = ".*\\S.*", message = "Full name must not be blank")
        @Size(min = 2, max = 100, message = "Full name must be between 2 and 100 characters")
        String fullName,

        @Schema(description = "Updated email (optional)", example = "priya.d@hcluniv.edu")
        @Pattern(regexp = ".*\\S.*", message = "Email must not be blank")
        @Email(message = "Email must be a valid email address")
        @Size(max = 120, message = "Email must not exceed 120 characters")
        String email,

        @Schema(description = "Updated department (optional)", example = "CSE")
        @Pattern(regexp = ".*\\S.*", message = "Department must not be blank")
        @Size(min = 2, max = 50, message = "Department must be between 2 and 50 characters")
        String department,

        @Schema(description = "Updated marks between 0 and 100 (optional)", example = "91")
        @Min(value = 0, message = "Marks must be at least 0")
        @Max(value = 100, message = "Marks must not exceed 100")
        Integer marks,

        @Schema(description = "Updated GPA between 0.00 and 10.00 (optional)", example = "9.10")
        @DecimalMin(value = "0.00", message = "GPA must be at least 0.00")
        @DecimalMax(value = "10.00", message = "GPA must not exceed 10.00")
        BigDecimal gpa
) {
}
