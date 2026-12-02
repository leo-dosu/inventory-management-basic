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

    @Test void updateStockChangesQuantity() {
        InventoryItemRepository repo = mock(InventoryItemRepository.class);
        InventoryItem item = new InventoryItem("Laptop", 10);
        when(repo.findByProductNameIgnoreCase("Laptop")).thenReturn(Optional.of(item));
        when(repo.save(item)).thenReturn(item);
        assertEquals(7, new InventoryService(repo).updateStock("Laptop", 7).getQuantityInStock());
    }

    @Test void saveStockCreatesNewProduct() {
        InventoryItemRepository repo = mock(InventoryItemRepository.class);
        when(repo.findByProductNameIgnoreCase("Printer")).thenReturn(Optional.empty());
        when(repo.save(any(InventoryItem.class))).thenAnswer(i -> i.getArgument(0));
        InventoryItem saved = new InventoryService(repo).saveStock("  Printer ", 8);
        assertEquals("Printer", saved.getProductName());
        assertEquals(8, saved.getQuantityInStock());
    }

    @Test void saveStockRejectsNegativeQuantity() {
        InventoryService s = new InventoryService(mock(InventoryItemRepository.class));
        assertThrows(IllegalArgumentException.class, () -> s.saveStock("Printer", -1));
    }
}
