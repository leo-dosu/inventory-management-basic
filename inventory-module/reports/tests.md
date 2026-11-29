# StockItemService Test Report

## Test Execution

The test suite was executed using Maven with the command:

```bash
mvn test
```

**Result:** BUILD SUCCESS

- Tests run: 5
- Failures: 0
- Errors: 0
- Skipped: 0

All five tests passed successfully.

## Test Explanations

| Test | What it sets up | What it checks |
|---|---|---|
| `shouldGetAllStockItems` | The mocked repository returns a Laptop and a Mouse. | Checks that the service returns two stock items in the correct order and that `findAll()` is called exactly once. |
| `shouldSaveNewStockItem` | The repository mock returns the stock item when `save()` is called. | Checks that the saved item is not null, its product is Laptop, its quantity is 20, and the repository's `save()` method is called once. |
| `shouldUpdateExistingStockItem` | The stock item is assigned ID 1, its product is changed to Gaming Laptop, its quantity to 35, and its status to Completed. | Checks that the returned item contains the updated ID, product, quantity and status, and that `save()` is called once. |
| `shouldDeleteStockItem` | A stock ID of 1 is supplied to the service. | Checks that the repository's `deleteById()` method is called exactly once with ID 1. |
| `shouldCountStockItems` | The mocked repository is configured to return 5. | Checks that the service returns a total of 5 and that `count()` is called exactly once. |

## Test Setup

All five tests use the `setUp()` method annotated with `@BeforeEach`. This creates a default `StockItem` representing a Laptop with 20 items and a Pending status before each test runs.

The repository is mocked using Mockito's `@Mock` annotation, while `@InjectMocks` injects the mocked repository into `StockItemService`.

This allows the tests to verify the service's behavior without connecting to an actual database.

## Practical 5: Module Component and Business Logic

**Task chunk:** running and documenting the unit tests for `StockItemService`, the service (business logic) layer of the Group 3 `inventory-module`.

**Shared components reused (not duplicated):**
- `StockItemService`, `StockItemRepository` and `StockItem` from the module.
- JUnit 5 and Mockito, which the project's Maven dependencies already provide.

**Module boundaries:** the tests only call the service's public methods. The repository is replaced by a Mockito mock, so the tests do not depend on MySQL, the UI or the security configuration. No source files or dependency versions were changed.

## Conclusion

All five tests passed with zero failures, errors or skipped tests. The tests verify that the stock service retrieves, saves, updates, deletes and counts stock items as expected.