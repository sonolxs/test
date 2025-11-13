package com.example.db.service;

import com.example.db.model.ProductEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, ProductEvent> kafkaTemplate;
    private final String topicName;

    public KafkaProducerService(KafkaTemplate<String, ProductEvent> kafkaTemplate,
                                @Value("${app.kafka.topic.product-events}") String topicName) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }

    public void sendProductEvent(ProductEvent event) {
        try {
            kafkaTemplate.send(topicName, event);
            System.out.println("Evento enviado a Kafka: " + event.getType() + " -> " + event.getName());
        } catch (Exception e) {
            System.err.println("⚠Error enviando evento a Kafka: " + e.getMessage());
        }
    }
}
