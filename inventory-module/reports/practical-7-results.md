# Practical 7 - Filter Test Results

Name: Olawale Williams Ebubechukwu | Reg No: F/ND/25/3210077

| No. | Test                   | Expected          | Actual | Pass/Fail |
| --- | ---------------------- | ----------------- | ------ | --------- |
| 1   | All Status, no date    | 2 records         |        |           |
| 2   | Status = Completed     | 1 record          |        |           |
| 3   | Status = Pending       | No rows, no error |        |           |
| 4   | Date = 2026-11-30      | 2 records         |        |           |
| 5   | Date = 2026-12-01      | No rows, no error |        |           |
| 6   | Completed + 2026-11-30 | 1 record          |        |           |
| 7   | Clear filters          | 2 records         |        |           |
