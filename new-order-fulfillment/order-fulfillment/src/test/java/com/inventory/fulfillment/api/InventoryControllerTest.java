package com.inventory.fulfillment.api;

import com.inventory.fulfillment.domain.InventoryItem;
import com.inventory.fulfillment.repository.InventoryItemRepository;
import com.inventory.fulfillment.service.InvalidStockException;
import com.inventory.fulfillment.service.InventoryService;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class InventoryControllerTest {

    private final InventoryItemRepository repo = mock(InventoryItemRepository.class);
    private final InventoryController controller = new InventoryController(new InventoryService(repo));

    @Test void listReturnsStockRecords() {
        when(repo.findAll()).thenReturn(List.of(new InventoryItem("Laptop", 10)));
        List<InventoryController.StockResponse> result = controller.list();
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).productName());
    }

    @Test void saveValidRequestReturnsSavedRecord() {
        when(repo.findByProductNameIgnoreCase("Printer")).thenReturn(Optional.empty());
        when(repo.save(any(InventoryItem.class))).thenAnswer(i -> i.getArgument(0));
        InventoryController.StockResponse r = controller.save(new InventoryController.StockRequest("Printer", 8));
        assertEquals("Printer", r.productName());
        assertEquals(8, r.quantityInStock());
    }

    @Test void saveBlankNameIsRejected() {
        InvalidStockException ex = assertThrows(InvalidStockException.class,
                () -> controller.save(new InventoryController.StockRequest("", 5)));
        assertEquals("productName", ex.getField());
    }

    @Test void saveMissingQuantityIsRejected() {
        InvalidStockException ex = assertThrows(InvalidStockException.class,
                () -> controller.save(new InventoryController.StockRequest("Printer", null)));
        assertEquals("quantity", ex.getField());
    }

    @Test void checkMissingQuantityIsRejected() {
        assertThrows(InvalidStockException.class, () -> controller.check("Laptop", null));
    }

    @Test void checkReportsAvailability() {
        when(repo.findByProductNameIgnoreCase("Laptop")).thenReturn(Optional.of(new InventoryItem("Laptop", 10)));
        Map<String, Object> body = controller.check("Laptop", 4);
        assertEquals(true, body.get("enough"));
        assertEquals(10, body.get("available"));
    }

    @Test void handlerReturns400WithFieldAndMessage() {
        ResponseEntity<Map<String, Object>> response = new InventoryExceptionHandler()
                .invalidStock(new InvalidStockException("quantity", "Quantity cannot be negative"));
        assertEquals(400, response.getStatusCode().value());
        assertEquals("quantity", response.getBody().get("field"));
        assertEquals("Quantity cannot be negative", response.getBody().get("message"));
    }
}
