package com.hcl.assignment6.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Request DTO used for creating (POST) or fully replacing (PUT) a student record.
 */
@Schema(description = "Payload to create or fully update a student record")
public record StudentRequest(
        @Schema(description = "Unique student roll code", example = "S110")
        @NotBlank(message = "Roll code is required")
        @Pattern(regexp = "^S\\d{3,6}$", message = "Roll code must start with 'S' followed by 3 to 6 digits (e.g., S110)")
        String rollCode,

        @Schema(description = "Student full name", example = "Priya Kulkarni")
        @NotBlank(message = "Full name is required")
        @Size(min = 2, max = 100, message = "Full name must be between 2 and 100 characters")
        String fullName,

        @Schema(description = "Unique university email address", example = "priya.kulkarni@hcluniv.edu")
        @NotBlank(message = "Email is required")
        @Email(message = "Email must be a valid email address")
        @Size(max = 120, message = "Email must not exceed 120 characters")
        String email,

        @Schema(description = "Academic department", example = "IT")
        @NotBlank(message = "Department is required")
        @Size(min = 2, max = 50, message = "Department must be between 2 and 50 characters")
        String department,

        @Schema(description = "Score between 0 and 100", example = "84")
        @NotNull(message = "Marks are required")
        @Min(value = 0, message = "Marks must be at least 0")
        @Max(value = 100, message = "Marks must not exceed 100")
        Integer marks,

        @Schema(description = "Grade Point Average between 0.00 and 10.00", example = "8.40")
        @NotNull(message = "GPA is required")
        @DecimalMin(value = "0.00", message = "GPA must be at least 0.00")
        @DecimalMax(value = "10.00", message = "GPA must not exceed 10.00")
        BigDecimal gpa
) {
}
