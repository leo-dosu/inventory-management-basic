package com.inventory.fulfillment.service;

import com.inventory.fulfillment.domain.InventoryItem;
import com.inventory.fulfillment.repository.InventoryItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Inventory Check module: answers "is there enough stock for this order?". */
@Service
public class InventoryService {

    public static final int MAX_NAME_LENGTH = 100;
    public static final int MAX_QUANTITY = 1_000_000;

    private final InventoryItemRepository repository;

    public InventoryService(InventoryItemRepository repository) {
        this.repository = repository;
    }

    /** Validates a product name and returns it trimmed. */
    public static String cleanName(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new InvalidStockException("productName", "Product name is required");
        }
        String name = productName.trim();
        if (name.length() > MAX_NAME_LENGTH) {
            throw new InvalidStockException("productName",
                    "Product name must be at most " + MAX_NAME_LENGTH + " characters");
        }
        return name;
    }

    /** Validates a quantity against a minimum (1 for checks, 0 for stock levels). */
    public static void checkQuantity(int quantity, int minimum) {
        if (quantity < minimum) {
            throw new InvalidStockException("quantity",
                    minimum >= 1 ? "Quantity must be at least " + minimum : "Quantity cannot be negative");
        }
        if (quantity > MAX_QUANTITY) {
            throw new InvalidStockException("quantity", "Quantity cannot be more than " + MAX_QUANTITY);
        }
    }

    /** Returns true only if the product exists and has at least the requested quantity. */
    public boolean checkStock(String productName, int quantity) {
        String name = cleanName(productName);
        checkQuantity(quantity, 1);
        return repository.findByProductNameIgnoreCase(name)
                .map(item -> item.getQuantityInStock() >= quantity)
                .orElse(false);
    }

    /** Current stock level, or 0 if the product is not stocked. */
    public int getStock(String productName) {
        return repository.findByProductNameIgnoreCase(cleanName(productName))
                .map(InventoryItem::getQuantityInStock)
                .orElse(0);
    }

    /** Sets the stock level of an existing product (update operation). */
    @Transactional
    public InventoryItem updateStock(String productName, int newQuantity) {
        String name = cleanName(productName);
        checkQuantity(newQuantity, 0);
        InventoryItem item = repository.findByProductNameIgnoreCase(name)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + name));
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
        String name = cleanName(productName);
        checkQuantity(quantity, 0);
        InventoryItem item = repository.findByProductNameIgnoreCase(name)
                .orElseGet(() -> new InventoryItem(name, quantity));
        item.setQuantityInStock(quantity);
        return repository.save(item);
    }
}
