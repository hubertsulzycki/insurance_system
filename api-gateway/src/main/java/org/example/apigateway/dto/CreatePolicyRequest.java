package org.example.apigateway.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request object for creating a new insurance policy")
public record CreatePolicyRequest(
        @Schema(description = "Full name of the customer", example = "John Doe")
        String customerName,

        @Schema(description = "Flight number to insure", example = "FLY123")
        String flightNumber
) {}