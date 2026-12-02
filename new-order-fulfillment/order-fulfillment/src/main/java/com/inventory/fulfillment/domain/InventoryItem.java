package com.inventory.fulfillment.domain;

import jakarta.persistence.*;

/** Stock record for one product. Used by the Inventory Check module. */
@Entity
@Table(name = "inventory_items")
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String productName;

    @Column(nullable = false)
    private int quantityInStock;

    protected InventoryItem() {
    }

    public InventoryItem(String productName, int quantityInStock) {
        this.productName = productName;
        this.quantityInStock = quantityInStock;
    }

    public Long getId() { return id; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public int getQuantityInStock() { return quantityInStock; }
    public void setQuantityInStock(int quantityInStock) { this.quantityInStock = quantityInStock; }
}
