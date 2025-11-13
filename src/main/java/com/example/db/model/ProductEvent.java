package com.example.db.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Map;

@Document(collection = "product_events")
public class ProductEvent {

    @Id
    private String id;

    private EventType type;
    private Instant timestamp;
    private String productId;      // id del producto afectado (puede ser null si nuevo)
    private String name;
    private String size;
    private Map<String, Object> payload; // datos libres (ej: price, stock, previousStock...)

    public ProductEvent() {}

    public ProductEvent(EventType type, String productId, String name, String size, Map<String, Object> payload) {
        this.type = type;
        this.timestamp = Instant.now();
        this.productId = productId;
        this.name = name;
        this.size = size;
        this.payload = payload;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public void setPayload(Map<String, Object> payload) {
        this.payload = payload;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public EventType getType() {
        return type;
    }

    public void setType(EventType type) {
        this.type = type;
    }
}