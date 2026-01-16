package org.example.apigateway.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.apigateway.dto.CreatePolicyRequest;
import org.example.apigateway.dto.PolicyDto;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/sales")
@Tag(name = "Sales Gateway", description = "Endpoints for initiating policy purchases")
public class GatewayController {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final WebClient.Builder webClientBuilder;

    public GatewayController(KafkaTemplate<String, Object> kafkaTemplate, WebClient.Builder webClientBuilder) {
        this.kafkaTemplate = kafkaTemplate;
        this.webClientBuilder = webClientBuilder;
    }

    @PostMapping
    @Operation(
            summary = "Buy a new policy",
            description = "Initiates an asynchronous process to buy an insurance policy. The request is sent to Kafka for processing."
    )
    @ApiResponse(responseCode = "200", description = "Request accepted successfully")
    @ApiResponse(responseCode = "400", description = "Invalid input data")
    public Mono<String> createPolicy(@RequestBody CreatePolicyRequest request) {
        kafkaTemplate.send("sales-create", request.customerName(), request);
        return Mono.just("Request accepted successfully. Processing is in progress...");
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get policy details",
            description = "Retrieves the current status and details of a specific policy by ID."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Policy details found",
            content = @Content(schema = @Schema(implementation = PolicyDto.class))
    )
    @ApiResponse(responseCode = "404", description = "Policy not found")
    public Mono<PolicyDto> getPolicy(
            @Parameter(description = "ID of the policy", example = "1")
            @PathVariable Long id) {

        return webClientBuilder.build()
                .get()
                .uri("http://sales-service:8083/api/sales/" + id)
                .retrieve()
                .bodyToMono(PolicyDto.class);
    }
}