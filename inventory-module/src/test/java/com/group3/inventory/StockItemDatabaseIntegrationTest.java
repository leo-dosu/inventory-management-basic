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
class StockItemDatabaseIntegrationTest {

    @Autowired
    private StockItemService stockItemService;

    @Autowired
    private StockItemRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldCreateReadAndUpdateStockItemInDatabase() {

        // CREATE: Save a new stock item
        StockItem newStock = new StockItem(
                "#P6-TEST-001",
                "Integration Test Laptop",
                "Electronics",
                "Online Store",
                "Practical Six database test",
                10,
                "Pending"
        );

        StockItem savedStock =
                stockItemService.saveStockItem(newStock);

        assertNotNull(savedStock.getId());

        // READ: Retrieve the saved stock item
        StockItem foundStock = repository
                .findById(savedStock.getId())
                .orElseThrow();

        assertEquals(
                "Integration Test Laptop",
                foundStock.getProduct()
        );

        // UPDATE: Change its quantity and status
        foundStock.setItems(25);
        foundStock.setStatus("Completed");

        StockItem updatedStock =
                stockItemService.saveStockItem(foundStock);

        assertEquals(25, updatedStock.getItems());
        assertEquals("Completed", updatedStock.getStatus());

        //Force changes to be written in database
        entityManager.flush();

        //Clear cached objects so the next read comes from database
        entityManager.clear();

        // VERIFY: Retrieve the updated record
        StockItem verifiedStock = repository
                .findById(savedStock.getId())
                .orElseThrow();

        assertEquals(25, verifiedStock.getItems());
        assertEquals("Completed", verifiedStock.getStatus());
    }
}