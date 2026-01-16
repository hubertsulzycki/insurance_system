package org.example.salesservice.service;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.example.salesservice.model.PolicyStatus;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.util.LinkedHashMap;

@Component
public class SalesResultListener {

    private final SalesService salesService;

    public SalesResultListener(SalesService salesService) {
        this.salesService = salesService;
    }

    @KafkaListener(topics = "${insurance.kafka.topic.policy-result}", groupId = "sales-group")
    public void handleResult(ConsumerRecord<String, Object> record) {
        LinkedHashMap<?, ?> payload = (LinkedHashMap<?, ?>) record.value();

        Integer idInteger = (Integer) payload.get("policyId");
        Long policyId = idInteger.longValue();
        String status = (String) payload.get("status");

        if ("APPROVED".equals(status)) {
            salesService.updateStatus(policyId, PolicyStatus.COMPLETED);
            System.out.println("Police order completed.");
        } else if ("REJECTED".equals(status)) {
            System.out.println("Flight doesn't exist. Refunding payment.");
            salesService.refundPayment(policyId);
        }
    }
}