package com.musicstore.inventoryservice.controller;

import com.musicstore.inventoryservice.model.Inventory;
import com.musicstore.inventoryservice.model.InventoryMovement;
import com.musicstore.inventoryservice.model.StockAlert;
import com.musicstore.inventoryservice.service.InventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // GET /api/inventory
    @GetMapping
    public ResponseEntity<List<Inventory>> findAll() {
        return ResponseEntity.ok(inventoryService.findAll());
    }

    // GET /api/inventory/product/{productId}
    @GetMapping("/product/{productId}")
    public ResponseEntity<Inventory> findByProduct(
            @PathVariable Long productId) {
        return inventoryService.findByProductId(productId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/inventory
    @PostMapping
    public ResponseEntity<Inventory> save(@RequestBody Inventory inventory) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(inventoryService.save(inventory));
    }

    // PUT /api/inventory/product/{productId}/add
    // Body: { "cantidad": 10, "motivo": "Reposicion" }
    @PutMapping("/product/{productId}/add")
    public ResponseEntity<Inventory> addStock(
            @PathVariable Long productId,
            @RequestBody Map<String, Object> body) {
        Integer cantidad = (Integer) body.get("cantidad");
        String motivo    = (String) body.getOrDefault("motivo", "Ingreso de stock");
        return ResponseEntity.ok(
                inventoryService.addStock(productId, cantidad, motivo));
    }

    // PUT /api/inventory/product/{productId}/remove
    // Body: { "cantidad": 2, "motivo": "Venta" }
    @PutMapping("/product/{productId}/remove")
    public ResponseEntity<Inventory> removeStock(
            @PathVariable Long productId,
            @RequestBody Map<String, Object> body) {
        Integer cantidad = (Integer) body.get("cantidad");
        String motivo    = (String) body.getOrDefault("motivo", "Salida de stock");
        return ResponseEntity.ok(
                inventoryService.removeStock(productId, cantidad, motivo));
    }

    // GET /api/inventory/product/{productId}/movements
    @GetMapping("/product/{productId}/movements")
    public ResponseEntity<List<InventoryMovement>> findMovements(
            @PathVariable Long productId) {
        return ResponseEntity.ok(inventoryService.findMovements(productId));
    }

    // GET /api/inventory/alerts
    @GetMapping("/alerts")
    public ResponseEntity<List<StockAlert>> findAlerts() {
        return ResponseEntity.ok(inventoryService.findPendingAlerts());
    }

    // PUT /api/inventory/alerts/{alertId}/resolve
    @PutMapping("/alerts/{alertId}/resolve")
    public ResponseEntity<StockAlert> resolveAlert(
            @PathVariable Long alertId) {
        return ResponseEntity.ok(inventoryService.resolveAlert(alertId));
    }
}
