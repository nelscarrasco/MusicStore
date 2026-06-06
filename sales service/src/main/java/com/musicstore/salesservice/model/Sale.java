package com.musicstore.salesservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "sales")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false)
    private Long employeeId;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @Column(nullable = false, length = 20)
    private String status = "PENDING"; // PENDING, COMPLETED, CANCELLED

    @Column(nullable = false, length = 40)
    private String paymentMethod;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Sale() {}

    public Sale(Long customerId, Long employeeId, String paymentMethod) {
        this.customerId    = customerId;
        this.employeeId    = employeeId;
        this.paymentMethod = paymentMethod;
    }

    public Long getId()                 { return id; }
    public Long getCustomerId()         { return customerId; }
    public Long getEmployeeId()         { return employeeId; }
    public BigDecimal getTotal()        { return total; }
    public String getStatus()           { return status; }
    public String getPaymentMethod()    { return paymentMethod; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id)                        { this.id = id; }
    public void setCustomerId(Long customerId)        { this.customerId = customerId; }
    public void setEmployeeId(Long employeeId)        { this.employeeId = employeeId; }
    public void setTotal(BigDecimal total)            { this.total = total; }
    public void setStatus(String status)              { this.status = status; }
    public void setPaymentMethod(String paymentMethod){ this.paymentMethod = paymentMethod; }
    public void setCreatedAt(LocalDateTime t)         { this.createdAt = t; }
}
