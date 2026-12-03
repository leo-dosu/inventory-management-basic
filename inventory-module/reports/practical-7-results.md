# Practical 7 - Filter Test Results

Name: Olawale Williams Ebubechukwu | Reg No: F/ND/25/3210077

| No. | Test                   | Expected          | Actual                    | Pass/Fail |
| --- | ---------------------- | ----------------- | ------------------------- | --------- |
| 1   | All Status, no date    | 2 records         | 2 records shown           | Pass      |
| 2   | Status = Completed     | 1 record          | 1 record shown (ORD-9101) | Pass      |
| 3   | Status = Pending       | No rows, no error | No rows, no error         | Pass      |
| 4   | Date = 2026-11-30      | 2 records         |                           |           |
| 5   | Date = 2026-12-01      | No rows, no error | No rows, no error         | Pass      |
| 6   | Completed + 2026-11-30 | 1 record          |                           |           |
| 7   | Clear filters          | 2 records         |                           |           |
