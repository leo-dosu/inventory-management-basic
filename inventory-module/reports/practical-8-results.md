# Practical 8 - Validation and Security Tests

Name: Olawale Williams Ebubechukwu | Reg No: F/ND/25/3210077

| No. | Test                             | Expected                | Actual | Pass/Fail |
| --- | -------------------------------- | ----------------------- | ------ | --------- |
| 1   | Open app while logged out        | Login page              |        |           |
| 2   | Wrong password                   | Login refused           |        |           |
| 3   | Invalid date "abc"               | Rejected, no crash      |        |           |
| 4   | Normal view after login          | 2 records               |        |           |
| 5   | Date with no records, then clear | No rows, then 2 records |        |           |
