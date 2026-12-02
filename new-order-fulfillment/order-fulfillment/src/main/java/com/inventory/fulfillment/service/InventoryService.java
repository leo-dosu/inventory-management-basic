package com.inventory.fulfillment.service;

import com.inventory.fulfillment.domain.InventoryItem;
import com.inventory.fulfillment.repository.InventoryItemRepository;
import org.springframework.stereotype.Service;

/** Inventory Check module: answers "is there enough stock for this order?". */
@Service
public class InventoryService {

    private final InventoryItemRepository repository;

    public InventoryService(InventoryItemRepository repository) {
        this.repository = repository;
    }

    /** Returns true only if the product exists and has at least the requested quantity. */
    public boolean checkStock(String productName, int quantity) {
        if (productName == null || productName.isBlank() || quantity < 1) {
            throw new IllegalArgumentException("Provide a product name and a positive quantity");
        }
        return repository.findByProductNameIgnoreCase(productName.trim())
                .map(item -> item.getQuantityInStock() >= quantity)
                .orElse(false);
    }

    /** Current stock level, or 0 if the product is not stocked. */
    public int getStock(String productName) {
        return repository.findByProductNameIgnoreCase(productName.trim())
                .map(InventoryItem::getQuantityInStock)
                .orElse(0);
    }
}
