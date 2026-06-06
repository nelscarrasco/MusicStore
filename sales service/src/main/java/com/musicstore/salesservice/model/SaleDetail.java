package com.musicstore.salesservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "sale_details")
public class SaleDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sale_id", nullable = false)
    private Sale sale;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    public SaleDetail() {}

    public SaleDetail(Sale sale, Long productId,
                      Integer quantity, BigDecimal unitPrice) {
        this.sale      = sale;
        this.productId = productId;
        this.quantity  = quantity;
        this.unitPrice = unitPrice;
    }

    public Long getId()              { return id; }
    public Sale getSale()            { return sale; }
    public Long getProductId()       { return productId; }
    public Integer getQuantity()     { return quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }

    public void setId(Long id)                  { this.id = id; }
    public void setSale(Sale sale)              { this.sale = sale; }
    public void setProductId(Long productId)    { this.productId = productId; }
    public void setQuantity(Integer quantity)   { this.quantity = quantity; }
    public void setUnitPrice(BigDecimal price)  { this.unitPrice = price; }
}
