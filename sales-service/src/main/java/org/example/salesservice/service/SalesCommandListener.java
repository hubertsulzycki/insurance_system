package org.example.salesservice.service;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.util.LinkedHashMap;

@Component
public class SalesCommandListener {

    private final SalesService salesService;

    public SalesCommandListener(SalesService salesService) {
        this.salesService = salesService;
    }

    @KafkaListener(topics = "sales-create", groupId = "sales-group")
    public void handleCreateOrder(ConsumerRecord<String, Object> record) {

        LinkedHashMap<?, ?> payload = (LinkedHashMap<?, ?>) record.value();

        String customerName = (String) payload.get("customerName");
        String flightNumber = (String) payload.get("flightNumber");

        System.out.println("Got request from Kafka: " + customerName);

        salesService.createPolicy(customerName, flightNumber);
    }
}