package com.inventory.fulfillment.service;

import com.inventory.fulfillment.domain.InventoryItem;
import com.inventory.fulfillment.repository.InventoryItemRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Practical 6: real MySQL save / fetch / update test.
 * Skipped in a normal build. Run it with MySQL running:
 *   RUN_DB_TESTS=true mvn test -Dtest=InventoryDatabaseTest
 * The record is NOT deleted, so it can be seen in the database console.
 */
@SpringBootTest
@EnabledIfEnvironmentVariable(named = "RUN_DB_TESTS", matches = "true")
class InventoryDatabaseTest {

    @Autowired InventoryItemRepository repository;
    @Autowired InventoryService service;

    @Test
    void saveFetchUpdateAndQuery() {
        // SAVE (create the record the first time, reuse it on later runs)
        repository.findByProductNameIgnoreCase("Monitor")
                .orElseGet(() -> repository.save(new InventoryItem("Monitor", 15)));
        service.updateStock("Monitor", 15);

        // FETCH
        int before = repository.findByProductNameIgnoreCase("Monitor").orElseThrow().getQuantityInStock();
        System.out.println(">>> BEFORE update: Monitor quantity_in_stock = " + before);
        assertEquals(15, before);

        // UPDATE
        service.updateStock("Monitor", 12);
        int after = repository.findByProductNameIgnoreCase("Monitor").orElseThrow().getQuantityInStock();
        System.out.println(">>> AFTER update:  Monitor quantity_in_stock = " + after);
        assertEquals(12, after);

        // QUERY through the business method
        assertTrue(service.checkStock("Monitor", 12));
        assertFalse(service.checkStock("Monitor", 13));
        System.out.println(">>> Total rows in inventory_items = " + repository.count());
    }
}
