# Practical 8: Exception Handling, Validation and Access Security

**Name:** Abayomi Eniola Daniel
**Matric/Reg. No:** F/ND/3210245
**Module:** Group 3 - `inventory-module`
**Git Push Tag/Ref ID:** `g3-3210245-p8`

## 1. What the module already provides

| Area | Where | Behaviour |
|---|---|---|
| Input validation | `InStockView` (Add and Edit dialogs) | Empty Order ID or Product shows "Please enter Order ID and Product". A missing or negative quantity shows "Please enter a valid quantity". The item is not saved. |
| Exception handling | `InStockView` (save and delete) | Database operations are wrapped in `try-catch`. A failure shows an error notification (for example "Unable to save stock. Please try again.") instead of crashing the app. |
| Access control | `SecurityConfig`, `@PermitAll` on `InStockView`, `@AnonymousAllowed` on `LoginView` | Spring Security (Vaadin configurer) sends unauthenticated users to `/login`. Only a logged-in user can open the stock page. |

No code was changed. I tested the existing behaviour.

## 2. Tests

| # | Test | Expected | Result | Evidence |
|---|---|---|---|---|
| 1 | Save with empty Order ID and Product | Rejected with a message | "Please enter Order ID and Product" was shown | `screenshots/p8-validation-empty.png` |
| 2 | Save with Order ID #6666, Product engine, Items -1 | Rejected with a message | "Please enter a valid quantity" was shown, Items field highlighted red | `screenshots/p8-validation-negative.png` |
| 3 | Check the database after tests 1 and 2 | No new row | `SELECT * FROM stock_items;` shows only #1001 | `screenshots/p8-db-unchanged.png` |
| 4 | Open the app as an unauthenticated user | Login page | Login form was shown | `screenshots/p8-login-page.png` |
| 5 | Log in with a wrong username and password | Access denied | Stayed on `/login?error`, no access to the stock page | `screenshots/p8-login-error.png` |
| 6 | Log in with the correct credentials | Access granted | The In stock page opened at `/?continue` | `screenshots/p8-login-success.png` |

## 3. Observations

- Invalid input was stopped in the UI before reaching the service layer, and the database stayed unchanged.
- The `/?continue` URL after login shows that the first request was intercepted by Spring Security and resumed after authentication.
- The wrong-password attempt kept the user on the login page (`/login?error`) and did not open the module.
- The app uses Spring Boot's generated default user, so the password changes every run. I set `SPRING_SECURITY_USER_PASSWORD` to get a fixed password for testing. A real system should use stored users with roles.
- The sidebar and the user name "Ann Lee" are placeholders. They are not tied to the logged-in user.
- I did not test the database-failure error notification, because that would mean stopping MySQL.
