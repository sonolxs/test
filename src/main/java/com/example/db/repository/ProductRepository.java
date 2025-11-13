package com.example.db.repository;

import com.example.db.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    Optional<Product> findByNameAndSize(String name, String size);
    Optional<List<Product>> findByName(String name);
    int deleteByNameAndSize(String name, String size);
}