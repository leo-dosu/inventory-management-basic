package com.inventory.fulfillment.config;

import com.inventory.fulfillment.domain.InventoryItem;
import com.inventory.fulfillment.repository.InventoryItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Seeds a few stock records on first start so the stock check can be demonstrated. */
@Configuration
public class InventoryDataLoader {

    @Bean
    CommandLineRunner seedInventory(InventoryItemRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new InventoryItem("Laptop", 10));
                repository.save(new InventoryItem("Phone", 25));
                repository.save(new InventoryItem("Keyboard", 0));
            }
        };
    }
}
