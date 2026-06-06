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
@Table(name = "inventory_movements")
public class InventoryMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "inventory_id", nullable = false)
    private Inventory inventory;

    @Column(nullable = false, length = 3)
    private String type; // IN o OUT

    @Column(nullable = false)
    private Integer quantity;

    @Column(length = 120)
    private String reason;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public InventoryMovement() {}

    public InventoryMovement(Inventory inventory, String type,
                             Integer quantity, String reason) {
        this.inventory = inventory;
        this.type      = type;
        this.quantity  = quantity;
        this.reason    = reason;
    }

    public Long getId()                 { return id; }
    public Inventory getInventory()     { return inventory; }
    public String getType()             { return type; }
    public Integer getQuantity()        { return quantity; }
    public String getReason()           { return reason; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id)                   { this.id = id; }
    public void setInventory(Inventory inventory){ this.inventory = inventory; }
    public void setType(String type)             { this.type = type; }
    public void setQuantity(Integer quantity)    { this.quantity = quantity; }
    public void setReason(String reason)         { this.reason = reason; }
    public void setCreatedAt(LocalDateTime t)    { this.createdAt = t; }
}
