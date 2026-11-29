# Practical 6: Database Connection and Data Operations Testing

**Name:** Abayomi Eniola Daniel
**Matric/Reg. No:** F/ND/3210245
**Module:** Group 3 - `inventory-module`
**Git Push Tag/Ref ID:** `g3-3210245-p6`

## 1. Database connection

The module connects to a local MySQL 8.0 server through Spring Data JPA and Hibernate. The settings are in `src/main/resources/application.properties`:

| Setting | Value |
|---|---|
| `spring.datasource.url` | `jdbc:mysql://localhost:3306/inventory_management` |
| `spring.datasource.username` | `inventory_app` |
| `spring.datasource.password` | `${DB_PASSWORD}` (read from an environment variable, not stored in the repo) |
| `spring.jpa.hibernate.ddl-auto` | `update` |
| `spring.jpa.show-sql` | `true` |

I created the `inventory_management` database and the `inventory_app` user in MySQL, set `DB_PASSWORD` in my terminal, and started the app with `mvn spring-boot:run`. The app connected (HikariCP pool started) and Hibernate created the `stock_items` table automatically from the `StockItem` entity.

## 2. Entity-to-table mapping

`DESCRIBE stock_items;` in MySQL (see `screenshots/db-describe.png`):

| Java field (`StockItem`) | MySQL column | Type | Null | Key |
|---|---|---|---|---|
| `id` | `id` | bigint | NO | PRI, auto_increment |
| `orderId` | `order_id` | varchar(255) | NO | |
| `product` | `product` | varchar(255) | NO | |
| `category` | `category` | varchar(255) | YES | |
| `salesChannel` | `sales_channel` | varchar(255) | YES | |
| `instruction` | `instruction` | varchar(255) | YES | |
| `items` | `items` | int | NO | |
| `status` | `status` | varchar(255) | YES | |
| `dateAdded` | `date_added` | date | YES | |

camelCase Java names map to snake_case column names, and `nullable = false` in the entity became `NOT NULL` in the table.

## 3. Data operations

All operations were done through the app UI, and the stored data was checked directly in MySQL.

| Operation | What I did | Result | Evidence |
|---|---|---|---|
| Create | Added a stock item with the "+ New Stock" form: Order ID #1001, Product Laptop, Category Electronics, Sales Channel Online Store, Instruction New stock, Items 20, Status Pending | The row appeared in the grid and was saved to `stock_items` | `screenshots/db-create.png` (record opened in the Edit dialog, showing the saved values) |
| Read | Ran `SELECT * FROM stock_items;` in MySQL | One row with `id` 1 and `date_added` 2026-11-29, matching the grid | `screenshots/db-read.png` |
| Update | Edited the item: Product changed to Gaming Laptop, Items to 35, Status to Completed, then clicked Save Changes | Same `id` 1, values changed in the table | `screenshots/db-update.png`, `screenshots/db-read.png` |
| Query | Typed `laptop` in the quick search box of the grid | Only #1001 Gaming Laptop, 35, Completed is shown | `screenshots/db-query.png` |

## 4. Observations

- The connection, table creation, create, read, update and query all worked without errors.
- The Read screenshot shows the updated values (Gaming Laptop, 35, Completed), so it proves the update was written to MySQL and not only changed on screen.
- The quick search filters in memory in `refreshGrid()` after the service loads all items, so it is a UI-level query and not a SQL `WHERE` query.
- `ddl-auto=update` is convenient for development, but a production system should use proper migrations.
- Delete was not part of this practical's tasks, so I did not test it here.
