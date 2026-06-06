package com.musicstore.productservice.dto;

import java.math.BigDecimal;

public class ProductRequest {

    private String name;
    private String description;
    private BigDecimal price;
    private String sku;
    private Long categoryId;
    private Long brandId;

    public ProductRequest() {}

    public String getName()            { return name; }
    public String getDescription()     { return description; }
    public BigDecimal getPrice()       { return price; }
    public String getSku()             { return sku; }
    public Long getCategoryId()        { return categoryId; }
    public Long getBrandId()           { return brandId; }

    public void setName(String name)               { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(BigDecimal price)         { this.price = price; }
    public void setSku(String sku)                 { this.sku = sku; }
    public void setCategoryId(Long categoryId)     { this.categoryId = categoryId; }
    public void setBrandId(Long brandId)           { this.brandId = brandId; }
}
