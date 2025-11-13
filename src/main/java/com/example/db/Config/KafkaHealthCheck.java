package com.example.db.config;

import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.ListTopicsResult;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Properties;

@Component
public class KafkaHealthCheck implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        Properties props = new Properties();
        props.put("bootstrap.servers", "localhost:9092");

        try (AdminClient client = AdminClient.create(props)) {
            ListTopicsResult topics = client.listTopics();
            System.out.println("✅ Kafka conectado. Topics existentes: " + topics.names().get());
        } catch (Exception e) {
            System.err.println("❌ No se pudo conectar a Kafka: " + e.getMessage());
        }
    }
}
