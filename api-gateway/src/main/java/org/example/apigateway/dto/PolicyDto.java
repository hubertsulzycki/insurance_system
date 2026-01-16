package org.example.apigateway.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Details of the insurance policy")
public record PolicyDto(
        @Schema(description = "Unique policy identifier", example = "10")
        Long id,

        @Schema(description = "Name of the insured customer", example = "John Doe")
        String customerName,

        @Schema(description = "Insured flight number", example = "FLY123")
        String flightNumber,

        @Schema(description = "Current processing status", example = "COMPLETED")
        String status
) {}