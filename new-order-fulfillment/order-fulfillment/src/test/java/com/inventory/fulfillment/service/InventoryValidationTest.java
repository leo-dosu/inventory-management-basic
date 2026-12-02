package com.inventory.fulfillment.service;

import com.inventory.fulfillment.repository.InventoryItemRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class InventoryValidationTest {

    private final InventoryService service = new InventoryService(mock(InventoryItemRepository.class));

    @Test void blankNameIsRejectedWithFieldName() {
        InvalidStockException ex = assertThrows(InvalidStockException.class, () -> service.saveStock("   ", 5));
        assertEquals("productName", ex.getField());
        assertEquals("Product name is required", ex.getMessage());
    }

    @Test void tooLongNameIsRejected() {
        String longName = "x".repeat(InventoryService.MAX_NAME_LENGTH + 1);
        assertThrows(InvalidStockException.class, () -> service.saveStock(longName, 5));
    }

    @Test void negativeQuantityIsRejectedWithFieldName() {
        InvalidStockException ex = assertThrows(InvalidStockException.class, () -> service.saveStock("Printer", -3));
        assertEquals("quantity", ex.getField());
        assertEquals("Quantity cannot be negative", ex.getMessage());
    }

    @Test void tooLargeQuantityIsRejected() {
        assertThrows(InvalidStockException.class,
                () -> service.saveStock("Printer", InventoryService.MAX_QUANTITY + 1));
    }

    @Test void checkStockNeedsAtLeastOneUnit() {
        InvalidStockException ex = assertThrows(InvalidStockException.class, () -> service.checkStock("Laptop", 0));
        assertEquals("Quantity must be at least 1", ex.getMessage());
    }

    @Test void getStockRejectsNullName() {
        assertThrows(InvalidStockException.class, () -> service.getStock(null));
    }

    @Test void updateStockOfUnknownProductIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateStock("Ghost", 4));
    }
}
