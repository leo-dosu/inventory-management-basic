package com.inventory.fulfillment.ui;

import com.inventory.fulfillment.domain.InventoryItem;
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
        try {
            InventoryItem item = service.saveStock(product.getValue(), valueOrZero());
            Notification.show("Saved: " + item.getProductName() + " = " + item.getQuantityInStock());
            refresh();
        } catch (Exception ex) {
            Notification.show(ex.getMessage());
        }
    }

    private void checkAvailability() {
        try {
            boolean ok = service.checkStock(product.getValue(), valueOrZero());
            Notification.show(ok ? "In stock: enough units available"
                    : "Not enough stock (available: " + service.getStock(product.getValue()) + ")");
        } catch (Exception ex) {
            Notification.show(ex.getMessage());
        }
    }

    private int valueOrZero() {
        return quantity.getValue() == null ? 0 : quantity.getValue();
    }

    private void refresh() {
        grid.setItems(service.all());
    }
}
