# Practical 9: Automated Testing, System Verification and Pull Request Release

**Name:** Abayomi Eniola Daniel
**Matric/Reg. No:** F/ND/3210245
**Module:** Group 3 - `inventory-module`
**Git Push Tag/Ref ID:** `g3-3210245-p9`

## 1. Automated tests (JUnit 5 and Mockito)

My individual contribution is the service-layer test suite `StockItemServiceTest`. It mocks `StockItemRepository` with Mockito and tests `StockItemService`:

| Test | What it checks |
|---|---|
| `shouldGetAllStockItems` | `getAllStockItems()` returns the list from the repository |
| `shouldSaveNewStockItem` | `saveStockItem()` passes a new item to `save()` and returns it |
| `shouldUpdateExistingStockItem` | Saving an existing item with changed values (Gaming Laptop, 35, Completed) returns the updated item |
| `shouldDeleteStockItem` | `deleteStockItem()` calls `deleteById()` with the right id |
| `shouldCountStockItems` | `countStockItems()` returns the repository count |

Run with `mvn test`: **Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, BUILD SUCCESS** (`screenshots/p9-mvn-test.png`).

## 2. System verification

I started the main application entry point `InventoryApplication` with `mvn spring-boot:run`. It connected to MySQL, started Tomcat on port 8080 and ran without errors (`screenshots/p9-app-console.png`). In the browser, the login page appeared (`screenshots/p9-login.png`) and, after logging in, the In stock page opened and showed the stored data (`screenshots/p9-app-running.png`).

## 3. Pull Request release

My work from Practicals 4 to 9 is on branch `group3-3210245`. I opened a Pull Request from `group3-3210245` into the group branch `Inventory_Management_Software_Group_3` to submit my contribution. Final tag: `g3-3210245-p9`.

## 4. Observations

- All five tests pass, and the application starts and runs cleanly.
- The tests use a mocked repository, so they check the service logic only. The manual tests in Practicals 6 to 8 covered the database, UI and security.
- The module is a single module in the repository, so I did not need to resolve conflicts with other modules.
- I left the Pull Request open for the group leader or lecturer to review and merge.
