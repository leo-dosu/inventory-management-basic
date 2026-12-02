package com.inventory.fulfillment.service;

import com.inventory.fulfillment.domain.InventoryItem;
import com.inventory.fulfillment.repository.InventoryItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    /** Sets the stock level of an existing product (update operation). */
    @Transactional
    public InventoryItem updateStock(String productName, int newQuantity) {
        if (productName == null || productName.isBlank() || newQuantity < 0) {
            throw new IllegalArgumentException("Provide a product name and a non-negative quantity");
        }
        InventoryItem item = repository.findByProductNameIgnoreCase(productName.trim())
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productName));
        item.setQuantityInStock(newQuantity);
        return repository.save(item);
    }

    /** All stock records, for the inventory screen. */
    public List<InventoryItem> all() {
        return repository.findAll();
    }

    /** Creates the product if it is new, otherwise updates its stock level. */
    @Transactional
    public InventoryItem saveStock(String productName, int quantity) {
        if (productName == null || productName.isBlank() || quantity < 0) {
            throw new IllegalArgumentException("Provide a product name and a non-negative quantity");
        }
        InventoryItem item = repository.findByProductNameIgnoreCase(productName.trim())
                .orElseGet(() -> new InventoryItem(productName.trim(), quantity));
        item.setQuantityInStock(quantity);
        return repository.save(item);
    }
}
