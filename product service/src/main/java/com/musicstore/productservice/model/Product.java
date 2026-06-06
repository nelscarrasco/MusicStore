package com.musicstore.productservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false, unique = true, length = 40)
    private String sku;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Product() {}

    public Product(String name, String description, BigDecimal price,
                   String sku, Category category, Brand brand) {
        this.name        = name;
        this.description = description;
        this.price       = price;
        this.sku         = sku;
        this.category    = category;
        this.brand       = brand;
    }

    public Long getId()                 { return id; }
    public String getName()             { return name; }
    public String getDescription()      { return description; }
    public BigDecimal getPrice()        { return price; }
    public String getSku()              { return sku; }
    public Category getCategory()       { return category; }
    public Brand getBrand()             { return brand; }
    public Boolean getActive()          { return active; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id)                     { this.id = id; }
    public void setName(String name)               { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(BigDecimal price)         { this.price = price; }
    public void setSku(String sku)                 { this.sku = sku; }
    public void setCategory(Category category)     { this.category = category; }
    public void setBrand(Brand brand)              { this.brand = brand; }
    public void setActive(Boolean active)          { this.active = active; }
    public void setCreatedAt(LocalDateTime t)      { this.createdAt = t; }
}
