# smart-cafe-customer-app

Individual customer app for the CTEC3703 Smart Café coursework.

This repository contains the Customer role only. Café staff actions are simulated on the device so an order can move through Pending, Preparing, Ready for Collection, and Collected. There is no separate Admin app.

## Scope

- Register, sign in, and sign out
- Browse, search, and filter the menu
- View the name, description, price, and availability
- Add, update, and remove cart items
- Place an order and show confirmation
- View order history and saved status
- Receive a local notification after a status change
- Submit a rating and comment for an order
- Show a weather-based drink suggestion from Open-Meteo

## Technical choices

| Area                 | Choice                                               |
|----------------------|------------------------------------------------------|
| Language             | Kotlin                                               |
| Environment          | Android Studio                                       |
| Interface            | XML with View Binding                                |
| Accounts             | Firebase Authentication                              |
| Café data            | One SQLite database on the device                    |
| Order progress       | Local simulator writing to the same SQLite order row |
| Notifications        | Local notification after the status is saved         |
| Advanced integration | Open-Meteo weather API                               |

Firebase Authentication stores the account and session. It does not store the menu, cart, orders, or feedback. Passwords are never written to SQLite or committed to GitHub.

## Documentation

| File                 | Purpose                                               |
|----------------------|-------------------------------------------------------|
| `docs/PRD.md`        | Product requirements for the individual customer role |
| `docs/BACKLOG.md`    | Prioritised customer stories                          |
| `CLIENT_MEETINGS.md` | Real tutor feedback only                              |
| `CHANGELOG.md`       | Requirement changes and related commits               |

## Status

Early individual build. Authentication, menu, cart, and orders are still in progress.