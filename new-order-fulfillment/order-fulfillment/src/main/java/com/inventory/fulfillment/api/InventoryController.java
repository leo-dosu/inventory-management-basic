package com.inventory.fulfillment.api;

import com.inventory.fulfillment.domain.InventoryItem;
import com.inventory.fulfillment.service.InvalidStockException;
import com.inventory.fulfillment.service.InventoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** REST access to the Inventory Check module. Reading needs USER or ADMIN, changing stock needs ADMIN. */
@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    public record StockRequest(String productName, Integer quantity) {
    }

    public record StockResponse(Long id, String productName, int quantityInStock) {
        static StockResponse of(InventoryItem item) {
            return new StockResponse(item.getId(), item.getProductName(), item.getQuantityInStock());
        }
    }

    @GetMapping
    public List<StockResponse> list() {
        return service.all().stream().map(StockResponse::of).toList();
    }

    @GetMapping("/{productName}/check")
    public Map<String, Object> check(@PathVariable("productName") String productName,
                                     @RequestParam(name = "quantity", required = false) Integer quantity) {
        String name = InventoryService.cleanName(productName);
        if (quantity == null) {
            throw new InvalidStockException("quantity", "Quantity is required");
        }
        boolean enough = service.checkStock(name, quantity);
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("productName", name);
        body.put("requested", quantity);
        body.put("available", service.getStock(name));
        body.put("enough", enough);
        return body;
    }

    @PutMapping
    public StockResponse save(@RequestBody StockRequest request) {
        String name = InventoryService.cleanName(request.productName());
        if (request.quantity() == null) {
            throw new InvalidStockException("quantity", "Quantity is required");
        }
        return StockResponse.of(service.saveStock(name, request.quantity()));
    }
}
