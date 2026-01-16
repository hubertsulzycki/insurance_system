package org.example.policyservice.service;


import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;

@Service
public class PolicyListener {

    private final PolicyService policyService;

    public PolicyListener(PolicyService policyService) {
        this.policyService = policyService;
    }

    @KafkaListener(topics = "${insurance.kafka.topic.policy-request}", groupId = "policy-group")
    public void handlePolicyRequest(ConsumerRecord<String, Object> record) {
        LinkedHashMap<?, ?> payload = (LinkedHashMap<?, ?>) record.value();

        String flightNumber = (String) payload.get("flightNumber");

        Number idNumber = (Number) payload.get("id");
        Long policyId = idNumber.longValue();

        policyService.processPolicyRequest(policyId, flightNumber);
    }
}