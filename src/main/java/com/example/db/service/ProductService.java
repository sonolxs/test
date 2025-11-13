package com.example.db.service;

import com.example.db.model.Product;
import com.example.db.model.ProductEvent;
import com.example.db.model.EventType;
import com.example.db.repository.ProductEventRepository;
import com.example.db.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductEventRepository eventRepository;
    @Autowired
    private KafkaProducerService kafkaProducerService;


    // 🔹 Crear o actualizar producto
    public Product guardarProducto(Product product) {
        Optional<Product> existente = productRepository.findByNameAndSize(product.getName(), product.getSize());

        Product saved;
        EventType eventType;
        Map<String, Object> payload;

        if (existente.isPresent()) {
            Product p = existente.get();
            int previousStock = p.getStock();

            p.setStock(p.getStock() + product.getStock());
            p.setPrice(product.getPrice());
            saved = productRepository.save(p);

            eventType = EventType.UPDATED;
            payload = Map.of(
                    "previousStock", previousStock,
                    "addedStock", product.getStock(),
                    "newStock", saved.getStock(),
                    "newPrice", saved.getPrice()
            );
        } else {
            saved = productRepository.save(product);
            eventType = EventType.CREATED;
            payload = Map.of(
                    "stock", saved.getStock(),
                    "price", saved.getPrice()
            );
        }

        // 🧠 Guardar evento del producto en Mongo
        try {
            ProductEvent ev = new ProductEvent(
                    eventType,
                    saved.getId(),
                    saved.getName(),
                    saved.getSize(),
                    payload
            );
            eventRepository.save(ev);
            kafkaProducerService.sendProductEvent(ev);

        } catch (Exception e) {
            System.err.println("⚠️ Error al guardar evento del producto: " + e.getMessage());
        }

        return saved;
    }

    // 🔹 Obtener todos los productos
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    // 🔹 Buscar por ID
    public Optional<Product> findById(String id) {
        return productRepository.findById(id);
    }

    // 🔹 Disminuir stock en 1 usando name y size
    public Product decreaseStockByNameAndSize(String name, String size) {
        Optional<Product> existing = productRepository.findByNameAndSize(name, size);

        if (existing.isPresent()) {
            Product p = existing.get();
            int previousStock = p.getStock();
            int newStock = p.getStock() - 1;

            if (newStock > 0) {
                p.setStock(newStock);
                Product updated = productRepository.save(p);

                // Evento de actualización
                try {
                    ProductEvent ev = new ProductEvent(
                            EventType.UPDATED,
                            updated.getId(),
                            updated.getName(),
                            updated.getSize(),
                            Map.of("previousStock", previousStock, "newStock", newStock)
                    );
                    eventRepository.save(ev);
                    kafkaProducerService.sendProductEvent(ev);

                } catch (Exception e) {
                    System.err.println("⚠️ Error al guardar evento UPDATED: " + e.getMessage());
                }

                return updated;

            } else {
                productRepository.delete(p);

                // Evento de eliminación
                try {
                    ProductEvent ev = new ProductEvent(
                            EventType.DELETED,
                            p.getId(),
                            p.getName(),
                            p.getSize(),
                            Map.of("previousStock", previousStock)
                    );
                    eventRepository.save(ev);
                    kafkaProducerService.sendProductEvent(ev);

                } catch (Exception e) {
                    System.err.println("⚠️ Error al guardar evento DELETED: " + e.getMessage());
                }

                return null;
            }

        } else {
            throw new RuntimeException("Product not found: " + name + " (" + size + ")");
        }
    }

    // 🔹 Eliminar directamente (si lo necesitas)
    public int deleteByNameAndSize(String name, String size) {
        int deletedCount = productRepository.deleteByNameAndSize(name, size);

        if (deletedCount > 0) {
            try {
                ProductEvent ev = new ProductEvent(
                        EventType.DELETED,
                        null,
                        name,
                        size,
                        Map.of("deleted", true)
                );
                eventRepository.save(ev);
                kafkaProducerService.sendProductEvent(ev);

            } catch (Exception e) {
                System.err.println("⚠️ Error al guardar evento DELETED directo: " + e.getMessage());
            }
        }

        return deletedCount;
    }
}
