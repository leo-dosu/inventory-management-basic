package com.inventory.fulfillment.repository;

import com.inventory.fulfillment.domain.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {
    Optional<InventoryItem> findByProductNameIgnoreCase(String productName);
}
