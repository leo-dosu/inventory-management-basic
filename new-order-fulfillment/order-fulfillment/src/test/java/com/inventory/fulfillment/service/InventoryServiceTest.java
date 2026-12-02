package com.inventory.fulfillment.service;

import com.inventory.fulfillment.domain.InventoryItem;
import com.inventory.fulfillment.repository.InventoryItemRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InventoryServiceTest {

    private InventoryService serviceWith(String product, int qty) {
        InventoryItemRepository repo = mock(InventoryItemRepository.class);
        when(repo.findByProductNameIgnoreCase(product)).thenReturn(Optional.of(new InventoryItem(product, qty)));
        return new InventoryService(repo);
    }

    @Test void enoughStockReturnsTrue() { assertTrue(serviceWith("Laptop", 10).checkStock("Laptop", 5)); }
    @Test void exactStockReturnsTrue() { assertTrue(serviceWith("Laptop", 10).checkStock("Laptop", 10)); }
    @Test void insufficientStockReturnsFalse() { assertFalse(serviceWith("Laptop", 10).checkStock("Laptop", 20)); }
    @Test void unknownProductReturnsFalse() {
        InventoryItemRepository repo = mock(InventoryItemRepository.class);
        when(repo.findByProductNameIgnoreCase("Ghost")).thenReturn(Optional.empty());
        assertFalse(new InventoryService(repo).checkStock("Ghost", 1));
    }
    @Test void invalidInputIsRejected() {
        InventoryService s = new InventoryService(mock(InventoryItemRepository.class));
        assertThrows(IllegalArgumentException.class, () -> s.checkStock("", 1));
        assertThrows(IllegalArgumentException.class, () -> s.checkStock("Laptop", 0));
    }
}
