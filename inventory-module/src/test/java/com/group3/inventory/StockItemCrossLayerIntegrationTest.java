package com.group3.inventory;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityManager;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class StockItemCrossLayerIntegrationTest {

    @Autowired
    private StockItemService stockItemService;

    @Autowired
    private StockItemRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldCreateRetrieveAndUpdateStockThroughBackendLayers() {

        // CREATE: Simulate a stock item submitted through the UI
        StockItem newStock = new StockItem(
                "#P7-TEST-001",
                "Practical Seven Integration Test",
                "Testing",
                "Web UI",
                "Cross-layer integration test",
                3,
                "Pending"
        );

        StockItem savedStock =
                stockItemService.saveStockItem(newStock);

        assertNotNull(savedStock.getId());

        // READ: Retrieve stock through the backend service
        List<StockItem> stockItems =
                stockItemService.getAllStockItems();

        StockItem foundStock = stockItems.stream()
                .filter(item -> "#P7-TEST-001".equals(item.getOrderId()))
                .findFirst()
                .orElseThrow();

        assertEquals(
                "Practical Seven Integration Test",
                foundStock.getProduct()
        );

        // UPDATE: Change quantity and status
        foundStock.setItems(4);
        foundStock.setStatus("Completed");

        stockItemService.saveStockItem(foundStock);

        // Write changes to the database
        entityManager.flush();

        // Clear cached objects
        entityManager.clear();

        // VERIFY: Retrieve updated record from database
        StockItem verifiedStock = repository
                .findById(savedStock.getId())
                .orElseThrow();

        assertEquals(4, verifiedStock.getItems());
        assertEquals("Completed", verifiedStock.getStatus());
    }
}