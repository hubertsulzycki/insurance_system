package org.example.salesservice.service;

import org.example.salesservice.model.PolicyRequest;
import org.example.salesservice.model.PolicyStatus;
import org.example.salesservice.repository.PolicyRequestRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Service
public class SalesService {

    private final PolicyRequestRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topicName;
    private final Random random = new Random();

    public SalesService(PolicyRequestRepository repository,
                        KafkaTemplate<String, Object> kafkaTemplate,
                        @Value("${insurance.kafka.topic.policy-request}") String topicName) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }

    @Transactional
    public PolicyRequest createPolicy(String customerName, String flightNumber) {

        PolicyRequest request = new PolicyRequest();
        request.setCustomerName(customerName);
        request.setFlightNumber(flightNumber);
        request.setStatus(PolicyStatus.NEW);
        PolicyRequest savedRequest = repository.save(request);

        System.out.println("Revieved request: " + savedRequest.getId());


        if (shouldFailPayment()) {
            savedRequest.setStatus(PolicyStatus.PAYMENT_FAILED);
            repository.save(savedRequest);
            System.out.println("Payment rejected for request: " + savedRequest.getId());
            return savedRequest;
        }

        savedRequest.setStatus(PolicyStatus.PAID);
        repository.save(savedRequest);

        kafkaTemplate.send(topicName, String.valueOf(savedRequest.getId()), savedRequest);

        System.out.println("Payment completed. Checking flight info for request: " + savedRequest.getId());
        return savedRequest;
    }

    @Transactional
    public void updateStatus(Long policyId, PolicyStatus newStatus) {
        repository.findById(policyId).ifPresent(policy -> {
            policy.setStatus(newStatus);
            repository.save(policy);
            System.out.println("Status update for request: " + policyId + " -> " + newStatus);
        });
    }

    @Transactional
    public void refundPayment(Long policyId) {
        repository.findById(policyId).ifPresent(policy -> {
            if (policy.getStatus() == PolicyStatus.PAID) {
                policy.setStatus(PolicyStatus.REFUNDED);
                repository.save(policy);
                System.out.println("Payment refunded for request: " + policyId);
            }
        });
    }

    private boolean shouldFailPayment() {
        return random.nextInt(100) < 30;
    }

    public PolicyRequest getPolicyDetails(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Can't find request: " + id));
    }
}