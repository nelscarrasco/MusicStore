package com.musicstore.inventoryservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "stock_alerts")
public class StockAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "inventory_id", nullable = false)
    private Inventory inventory;

    @Column(nullable = false, length = 200)
    private String message;

    @Column(nullable = false)
    private Boolean resolved = false;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public StockAlert() {}

    public StockAlert(Inventory inventory, String message) {
        this.inventory = inventory;
        this.message   = message;
    }

    public Long getId()                 { return id; }
    public Inventory getInventory()     { return inventory; }
    public String getMessage()          { return message; }
    public Boolean getResolved()        { return resolved; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id)                { this.id = id; }
    public void setInventory(Inventory inv)   { this.inventory = inv; }
    public void setMessage(String message)    { this.message = message; }
    public void setResolved(Boolean resolved) { this.resolved = resolved; }
    public void setCreatedAt(LocalDateTime t) { this.createdAt = t; }
}
