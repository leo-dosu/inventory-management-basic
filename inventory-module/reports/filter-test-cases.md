# Practical 5 - Filter Test Plan
Name: Olawale Williams Ebubechukwu | Reg No: F/ND/25/3210077
Module: Group 3 - Inventory Management | Role: Testing Status and Date Filters (Member 20)

Expected results were written before running the tests. They are based on the
real records in the stock_items table (2 records: 1 Completed, 1 DISPATCHED,
both with date_added 2026-11-30).

| No. | Test (filter used) | Expected result |
| --- | --- | --- |
| 1 | All Status, no date | All 2 records are shown |
| 2 | Status = Completed | Only Completed records are shown (1) |
| 3 | Status = Pending | Only Pending records are shown (0), no rows and no error |
| 4 | Date = 2026-11-30 (a date that has records) | Only records with that date are shown (2) |
| 5 | Date = 2026-12-01 (a date with no records) | No rows shown and no error |
| 6 | Status = Completed + Date = 2026-11-30 | Only records matching both are shown (1) |
| 7 | Clear the filters (All Status, empty date) | All 2 records are shown again |
