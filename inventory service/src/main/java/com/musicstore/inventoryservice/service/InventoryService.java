package com.musicstore.inventoryservice.service;

import com.musicstore.inventoryservice.model.Inventory;
import com.musicstore.inventoryservice.model.InventoryMovement;
import com.musicstore.inventoryservice.model.StockAlert;
import com.musicstore.inventoryservice.repository.InventoryMovementRepository;
import com.musicstore.inventoryservice.repository.InventoryRepository;
import com.musicstore.inventoryservice.repository.StockAlertRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    private static final Logger logger = LoggerFactory.getLogger(InventoryService.class);

    private final InventoryRepository         inventoryRepository;
    private final InventoryMovementRepository movementRepository;
    private final StockAlertRepository        alertRepository;

    public InventoryService(InventoryRepository inventoryRepository,
                            InventoryMovementRepository movementRepository,
                            StockAlertRepository alertRepository) {
        this.inventoryRepository = inventoryRepository;
        this.movementRepository  = movementRepository;
        this.alertRepository     = alertRepository;
    }

    public List<Inventory> findAll() {
        logger.info("Buscando todo el inventario");
        return inventoryRepository.findAll();
    }

    public Optional<Inventory> findByProductId(Long productId) {
        logger.info("Buscando inventario del producto id: {}", productId);
        return inventoryRepository.findByProductId(productId);
    }

    public Inventory save(Inventory inventory) {
        if (inventoryRepository.existsByProductId(inventory.getProductId())) {
            throw new RuntimeException("Ya existe inventario para el producto id: "
                    + inventory.getProductId());
        }
        Inventory saved = inventoryRepository.save(inventory);
        movementRepository.save(new InventoryMovement(
                saved, "IN", saved.getQuantity(), "Stock inicial"));
        logger.info("Inventario creado para producto id: {}", saved.getProductId());
        return saved;
    }

    public Inventory addStock(Long productId, Integer cantidad, String motivo) {
        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException(
                        "Inventario no encontrado para producto id: " + productId));
        inventory.setQuantity(inventory.getQuantity() + cantidad);
        inventoryRepository.save(inventory);
        movementRepository.save(new InventoryMovement(
                inventory, "IN", cantidad, motivo));
        logger.info("Stock agregado — producto id: {}, cantidad: {}", productId, cantidad);
        return inventory;
    }

    public Inventory removeStock(Long productId, Integer cantidad, String motivo) {
        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException(
                        "Inventario no encontrado para producto id: " + productId));
        if (inventory.getQuantity() < cantidad) {
            throw new RuntimeException("Stock insuficiente. Disponible: "
                    + inventory.getQuantity());
        }
        inventory.setQuantity(inventory.getQuantity() - cantidad);
        inventoryRepository.save(inventory);
        movementRepository.save(new InventoryMovement(
                inventory, "OUT", cantidad, motivo));
        if (inventory.getQuantity() < inventory.getMinStock()) {
            String msg = "Stock bajo para producto id " + productId
                    + ". Actual: " + inventory.getQuantity();
            alertRepository.save(new StockAlert(inventory, msg));
            logger.warn("ALERTA DE STOCK: {}", msg);
        }
        logger.info("Stock removido — producto id: {}, cantidad: {}", productId, cantidad);
        return inventory;
    }

    public List<InventoryMovement> findMovements(Long productId) {
        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException(
                        "Inventario no encontrado para producto id: " + productId));
        return movementRepository.findByInventoryId(inventory.getId());
    }

    public List<StockAlert> findPendingAlerts() {
        logger.info("Buscando alertas de stock pendientes");
        return alertRepository.findByResolvedFalse();
    }

    public StockAlert resolveAlert(Long alertId) {
        StockAlert alert = alertRepository.findById(alertId)
                .orElseThrow(() -> new RuntimeException(
                        "Alerta no encontrada con id: " + alertId));
        alert.setResolved(true);
        logger.info("Alerta resuelta con id: {}", alertId);
        return alertRepository.save(alert);
    }
}
