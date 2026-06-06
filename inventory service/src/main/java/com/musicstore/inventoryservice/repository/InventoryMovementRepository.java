package com.musicstore.inventoryservice.repository;

import com.musicstore.inventoryservice.model.InventoryMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InventoryMovementRepository
        extends JpaRepository<InventoryMovement, Long> {
    List<InventoryMovement> findByInventoryId(Long inventoryId);
}
