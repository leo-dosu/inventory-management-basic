package com.group3.inventory;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StockItemService {

    private final StockItemRepository repository;

    public StockItemService(StockItemRepository repository) {
        this.repository = repository;
    }

    // Retrieve all inventory records
    public List<StockItem> getAllStockItems() {
        return repository.findAll();
    }

    // Validate and save a stock record
    public StockItem saveStockItem(StockItem stockItem) {

        if (stockItem == null) {
            throw new IllegalArgumentException("Stock item cannot be null.");
        }

        if (stockItem.getOrderId() == null ||
                stockItem.getOrderId().isBlank()) {
            throw new IllegalArgumentException("Order ID is required.");
        }

        if (stockItem.getProduct() == null ||
                stockItem.getProduct().isBlank()) {
            throw new IllegalArgumentException("Product name is required.");
        }

        if (stockItem.getItems() < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        if (stockItem.getStatus() == null ||
                stockItem.getStatus().isBlank()) {
            throw new IllegalArgumentException("Stock status is required.");
        }

        try {
            return repository.save(stockItem);
        } catch (Exception e) {
            throw new RuntimeException("Unable to save stock item.", e);
        }
    }

    // Delete an inventory record
    public void deleteStockItem(Long id) {

        if (id == null || !repository.existsById(id)) {
            throw new IllegalArgumentException("Stock item not found.");
        }

        try {
            repository.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Unable to delete stock item.", e);
        }
    }

    // Count all inventory records
    public long countStockItems() {
        return repository.count();
    }
}