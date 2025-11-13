package com.example.db.model;

import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Document(collection = "Productos") // name de la colección en MongoDB
public class Product {

    @Id
    private String id; // Mongo genera este campo automáticamente

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;

    @NotBlank(message = "El tamaño no puede estar vacío")
    private String size;

    @NotNull(message = "El precio no puede estar vacío")
    @Positive(message = "El valor debe ser mayor a 0")
    private Double price;

    @NotNull(message = "El stock no puede estar vacío")
    @PositiveOrZero(message = "El stock no puede ser negativo")
    private Integer stock;


    public Product() {}

    public Product(String name, String size, Double price, Integer stock) {
        this.name = name;
        this.size = size;
        this.price = price;
        this.stock= stock;

    }

    
    public String getId() {return id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getSize() {return size;}
    public void setSize(String size) {this.size = size;}

    public Double getPrice() {return price;}
    public void setPrice(Double price) {this.price = price;}

    public Integer getStock() {return stock;}
    public void setStock(Integer stock) {this.stock = stock;}

}
