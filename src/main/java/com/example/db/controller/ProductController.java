package com.example.db.controller;


import com.example.db.model.Product;
import com.example.db.model.ProductEvent;
import com.example.db.repository.ProductEventRepository;
import com.example.db.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService productoService;
    @Autowired
    private ProductEventRepository eventRepository;
    /// ////////////////////////////////Post
    @PostMapping
    public Product guardarProducto(@Valid @RequestBody Product product) {
        return productoService.guardarProducto(product);
    }

    /// //////////////////////////////Get
    @GetMapping
    public List<Product> obtenerTodos() {
        return productoService.getAll();
    }

//    @GetMapping("/init")
//    public ResponseEntity<?> iniciar() {
//
//
//        return ResponseEntity.status(404).body(Map.of(
//                "Message", "BD inicializada"));
//    }

    /// //////////////////////////////////Delete
    @PutMapping
    public ResponseEntity<?> decreaseStock(
            @RequestParam String name,
            @RequestParam String size) {
        try {
            Product updated = productoService.decreaseStockByNameAndSize(name, size);
            if (updated != null) {
                return ResponseEntity.ok(Map.of(
                        "status", "updated",
                        "name", updated.getName(),
                        "size", updated.getSize(),
                        "stock", updated.getStock()
                ));
            } else {
                return ResponseEntity.ok(Map.of(
                        "status", "deleted",
                        "name", name,
                        "size", size,
                        "stock", "0"
                ));
            }

        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(Map.of(
                    "error", e.getMessage()
            ));
        }

    }
@DeleteMapping
public ResponseEntity<?> eliminarProducto(@Valid @RequestBody Product product) {
  long deleted=  productoService.deleteByNameAndSize(product.getName(), product.getSize());

    if (deleted > 1) {
        return ResponseEntity.status(204).body(Map.of(
                "Message", "Producto "+ product.getName()+" eliminado"));
    }
    return ResponseEntity.status(204).body(Map.of(
            "Message", "Producto no encontrado"));
}

    @GetMapping("/events")
    public ResponseEntity<?> getAllEvents(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String name
    ) {
        List<ProductEvent> events;

        if (type != null && name != null) {
            events = eventRepository.findByTypeAndName(type.toUpperCase(), name);
        } else if (type != null) {
            events = eventRepository.findByType(type.toUpperCase());
        } else if (name != null) {
            events = eventRepository.findByName(name);
        } else {
            events = eventRepository.findAll();
        }

        return ResponseEntity.ok(events);
    }
}