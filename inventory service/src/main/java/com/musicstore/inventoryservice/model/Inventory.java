package com.musicstore.inventoryservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long productId;

    @Column(nullable = false)
    private Integer quantity = 0;

    @Column(nullable = false)
    private Integer minStock = 5;

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    public Inventory() {}

    public Inventory(Long productId, Integer quantity, Integer minStock) {
        this.productId = productId;
        this.quantity  = quantity;
        this.minStock  = minStock;
    }

    public Long getId()                { return id; }
    public Long getProductId()         { return productId; }
    public Integer getQuantity()       { return quantity; }
    public Integer getMinStock()       { return minStock; }
    public LocalDateTime getUpdatedAt(){ return updatedAt; }

    public void setId(Long id)                  { this.id = id; }
    public void setProductId(Long productId)    { this.productId = productId; }
    public void setQuantity(Integer quantity)   { this.quantity = quantity; this.updatedAt = LocalDateTime.now(); }
    public void setMinStock(Integer minStock)   { this.minStock = minStock; }
    public void setUpdatedAt(LocalDateTime t)   { this.updatedAt = t; }
}
