# NU Ordering System Cont 2

**Topic:** Intents and Passing Data — from login to ordering
**Stack:** Java, XML, Android (minSdk 24)

## Goal

Continue the NU Ordering System so that the Login button validates credentials, opens a new
Activity only on success, passes data between Activities, and shares an order with another app.

## Learning outcomes covered

| # | Outcome | Where |
|---|---------|-------|
| 1 | Explain what an Intent is | A messaging object that requests an action from an Android component (see below) |
| 2 | Explicit vs. Implicit Intent | `MainActivity` -> `DashboardActivity` (explicit); `OrderSharer` (implicit) |
| 3 | Login validation + navigation | `MainActivity`, `LoginValidator` |
| 4 | `putExtra()` / `getStringExtra()` | `MainActivity`, `DashboardActivity`, `OrderSummaryActivity` |
| 5 | Share an order via an external app | `OrderSharer` (`ACTION_SEND` + chooser) |

## Application flow

```
Login (MainActivity)
   | valid credentials -> Explicit Intent + extra "username"
   v
Dashboard (DashboardActivity)  "Welcome, student!" + choose Burger / Fries / Iced Tea
   |-- View Order -> Explicit Intent + extras "username", "food", "price"
   |        v
   |   Order Summary (OrderSummaryActivity) -> Share Order
   |
   '-- Share Order -> Implicit Intent (ACTION_SEND) -> Android chooser
```

## Implementation summary

| File | Responsibility |
|------|----------------|
| `MainActivity.java` | Reads `edtUsername` / `edtPassword`, validates on `btnLogin` click, shows a Toast, and on success starts `DashboardActivity` with the username (never the password). |
| `LoginValidator.java` | Pure-Java credential check (`student` / `12345`, classroom demo only). Null and empty values are rejected. Extracted so it can be unit tested. |
| `DashboardActivity.java` | Receives the username with `getStringExtra("username")` (falls back to `Guest`), shows the food choices, opens the summary, and shares the *selected* food. |
| `OrderSummaryActivity.java` | Displays food, price and customer received through extras, with fallbacks for missing data. |
| `OrderSharer.java` | Implicit Intent: `ACTION_SEND`, `text/plain`, `EXTRA_TEXT`, wrapped in `Intent.createChooser()`. |
| `activity_main.xml`, `activity_dashboard.xml`, `activity_order_summary.xml` | Layouts in the NU theme (IDs: `edtUsername`, `edtPassword`, `btnLogin`, `txtWelcome`, `rgFood`, `btnViewOrder`, `btnShare`). |
| `AndroidManifest.xml` | `MainActivity` stays the launcher; `DashboardActivity` and `OrderSummaryActivity` are `exported="false"`. |

### Explicit vs. Implicit Intent

- **Explicit** — names the destination: `new Intent(MainActivity.this, DashboardActivity.class)`.
- **Implicit** — names an action and lets Android resolve it: `new Intent(Intent.ACTION_SEND)`.
- Both launch with `startActivity()` and can carry extras. Sender and receiver must use the same
  key (constants in `DashboardActivity`: `EXTRA_USERNAME`, `EXTRA_FOOD`, `EXTRA_PRICE`).

## Test record

### Automated (JVM unit tests, `LoginValidatorTest`) — run and passing

| Case | Input | Expected | Actual |
|------|-------|----------|--------|
| Valid login | student / 12345 | accepted | Pass |
| Wrong password | student / wrong | rejected | Pass |
| Wrong username | teacher / 12345 | rejected | Pass |
| Empty username or password | "" / 12345, student / "" | rejected | Pass |
| Null values | null / 12345, student / null | rejected | Pass |
| Case sensitivity | Student / 12345 | rejected | Pass |

Run with `./gradlew test`. The six tests above were also compiled and run with plain JUnit 4.13.2:
`OK (6 tests)`.

### On-device (to be completed on an emulator or phone)

These need the Android SDK, which was not available where this work was done, so the Actual
column is left blank rather than guessed.

| Case | Steps | Expected | Actual |
|------|-------|----------|--------|
| Valid login | student / 12345 -> Login | "Login Successful!" toast, dashboard opens | |
| Invalid login | student / wrong -> Login | "Invalid username or password!" toast, stays on login | |
| Empty fields | Leave blank -> Login | Same invalid toast, stays on login | |
| Username shown | Log in as student | Dashboard shows "Welcome, student!" | |
| Missing extra | Launch `DashboardActivity` without an extra | Shows "Welcome, Guest!" | |
| View order | Pick Fries -> View Order | Summary: Fries, Price: ₱45.00, Customer: student | |
| Share (dashboard) | Pick Iced Tea -> Share Order | Chooser opens with "My order: Iced Tea (₱35.00) - Customer: student" | |
| Share (summary) | Summary -> Share Order | Chooser opens with the same order text | |

## Screenshots to attach

The lesson asks for screenshots of the login screen, the dashboard with the username, and the
share chooser. `screenshots/final_output.png` already shows the login screen; capture the other
two from the running app.

## Notes

- Hardcoded credentials are for classroom demonstration only.
- Only the username is passed between Activities, never the password.
- The lesson asks for everything compiled into one PDF; export this document together with the
  source files, screenshots and the completed test table.
