package com.group3.inventory;

import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.select.Select;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

// Tests the Status and Date filters of the In stock page.
// The service is mocked, so the real database is not changed.
class InStockViewFilterTest {

    private static final LocalDate RECORD_DATE = LocalDate.of(2026, 11, 30);

    private Select<String> statusFilter;
    private DatePicker dateFilter;
    private Grid<StockItem> grid;

    @BeforeEach
    @SuppressWarnings("unchecked")
    void setUp() throws Exception {
        StockItemService service = mock(StockItemService.class);
        List<StockItem> records = List.of(
                item("ORD-001", "DISPATCHED"),
                item("ORD-9101", "Completed"));
        when(service.getAllStockItems()).thenReturn(records);

        InStockView view = new InStockView(service);

        statusFilter = (Select<String>) field(view, "statusFilter");
        dateFilter = (DatePicker) field(view, "dateFilter");
        grid = (Grid<StockItem>) field(view, "grid");
    }

    @Test
    void allStatusAndNoDateShowsAllRecords() {
        assertEquals(List.of("ORD-001", "ORD-9101"), shownOrders());
    }

    @Test
    void completedStatusShowsOnlyCompletedRecords() {
        statusFilter.setValue("Completed");
        assertEquals(List.of("ORD-9101"), shownOrders());
    }

    @Test
    void pendingStatusShowsNoRecords() {
        statusFilter.setValue("Pending");
        assertEquals(List.of(), shownOrders());
    }

    @Test
    void dateWithRecordsShowsThoseRecords() {
        dateFilter.setValue(RECORD_DATE);
        assertEquals(List.of("ORD-001", "ORD-9101"), shownOrders());
    }

    @Test
    void dateWithoutRecordsShowsNoRecords() {
        dateFilter.setValue(RECORD_DATE.plusDays(1));
        assertEquals(List.of(), shownOrders());
    }

    @Test
    void statusAndDateWorkTogether() {
        statusFilter.setValue("Completed");
        dateFilter.setValue(RECORD_DATE);
        assertEquals(List.of("ORD-9101"), shownOrders());
    }

    @Test
    void clearingFiltersShowsAllRecordsAgain() {
        statusFilter.setValue("Completed");
        dateFilter.setValue(RECORD_DATE.plusDays(1));

        statusFilter.setValue("All Status");
        dateFilter.clear();

        assertEquals(List.of("ORD-001", "ORD-9101"), shownOrders());
    }

    private List<String> shownOrders() {
        return grid.getListDataView().getItems()
                .map(StockItem::getOrderId)
                .toList();
    }

    private static StockItem item(String orderId, String status) {
        StockItem item = new StockItem(
                orderId, "Product", "Electronics", "Online",
                "Handle with care", 1, status);
        item.setDateAdded(RECORD_DATE);
        return item;
    }

    private static Object field(Object target, String name) throws Exception {
        Field field = InStockView.class.getDeclaredField(name);
        field.setAccessible(true);
        return field.get(target);
    }
}
