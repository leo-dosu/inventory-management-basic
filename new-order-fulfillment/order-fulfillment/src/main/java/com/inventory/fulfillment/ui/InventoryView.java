package com.inventory.fulfillment.ui;

import com.inventory.fulfillment.domain.InventoryItem;
import com.inventory.fulfillment.service.InvalidStockException;
import com.inventory.fulfillment.service.InventoryService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

/** Inventory Check screen: lists stock, saves/updates stock and checks availability. */
@Route("inventory")
public class InventoryView extends VerticalLayout {

    private final InventoryService service;
    private final Grid<InventoryItem> grid = new Grid<>(InventoryItem.class, false);
    private final TextField product = new TextField("Product");
    private final IntegerField quantity = new IntegerField("Quantity");

    public InventoryView(InventoryService service) {
        this.service = service;
        setPadding(true);
        setSpacing(true);

        H2 heading = new H2("Inventory Check");
        heading.getStyle().set("color", "#6825b5");

        quantity.setMin(0);
        quantity.setValue(1);

        Button save = new Button("Save stock", e -> saveStock());
        save.getStyle().set("background", "#7025c2").set("color", "white");
        Button check = new Button("Check availability", e -> checkAvailability());

        HorizontalLayout form = new HorizontalLayout(product, quantity, save, check);
        form.setAlignItems(Alignment.END);

        grid.addColumn(InventoryItem::getId).setHeader("ID").setAutoWidth(true);
        grid.addColumn(InventoryItem::getProductName).setHeader("Product");
        grid.addColumn(InventoryItem::getQuantityInStock).setHeader("Quantity in stock");
        grid.setWidthFull();

        add(heading, new Anchor("/", "Back to Orders"), form, grid);
        refresh();
    }

    private void saveStock() {
        clearErrors();
        try {
            InventoryItem item = service.saveStock(product.getValue(), requiredQuantity());
            Notification.show("Saved: " + item.getProductName() + " = " + item.getQuantityInStock());
            refresh();
        } catch (InvalidStockException ex) {
            showFieldError(ex);
        } catch (Exception ex) {
            Notification.show(ex.getMessage());
        }
    }

    private void checkAvailability() {
        clearErrors();
        try {
            boolean ok = service.checkStock(product.getValue(), requiredQuantity());
            Notification.show(ok ? "In stock: enough units available"
                    : "Not enough stock (available: " + service.getStock(product.getValue()) + ")");
        } catch (InvalidStockException ex) {
            showFieldError(ex);
        } catch (Exception ex) {
            Notification.show(ex.getMessage());
        }
    }

    /** Quantity typed by the user; an empty field is an error, not 0. */
    private int requiredQuantity() {
        if (quantity.getValue() == null) {
            throw new InvalidStockException("quantity", "Quantity is required");
        }
        return quantity.getValue();
    }

    private void showFieldError(InvalidStockException ex) {
        if ("productName".equals(ex.getField())) {
            product.setErrorMessage(ex.getMessage());
            product.setInvalid(true);
        } else {
            quantity.setErrorMessage(ex.getMessage());
            quantity.setInvalid(true);
        }
        Notification.show(ex.getMessage());
    }

    private void clearErrors() {
        product.setInvalid(false);
        quantity.setInvalid(false);
    }

    private void refresh() {
        grid.setItems(service.all());
    }
}
