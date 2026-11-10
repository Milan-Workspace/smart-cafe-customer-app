# Smart Café — Customer Mobile Ordering Application

## PRD v1

**Project:** Smart Café – Mobile Ordering and Management Application  
**Student:** Milan Paudel  
**Development option:** Individual  
**Selected role:** Customer Application  
**Date:** 5 November 2026  
**Version:** v1

## 1. Problem and value

Customers at a café may not know what products are available, may have to wait to ask staff about prices or availability, and may find it difficult to keep track of an order once it has been placed.

This app will let a customer browse the café menu, check product details, build an order, place it, and track its status from their Android device.

The value is a simpler and more convenient ordering experience: the customer can see the menu, choose items, submit an order, and receive updates without needing to ask staff for every detail.

## 2. Objectives

- Provide a simple mobile ordering experience for café customers.
- Allow customers to create an account and sign in securely.
- Let customers browse, search, and filter café products.
- Let customers add, update, and remove products from a shopping cart.
- Let customers place an order and receive confirmation.
- Let customers view previous orders and track current order status.
- Let customers leave feedback and ratings.
- Notify customers when their order status changes.

## 3. User roles

| Role                                 | Description                                                    | Main permissions                                                                                                                 |
|--------------------------------------|----------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------|
| Customer                             | A registered app user who wants to order from the café         | Register, log in, browse menu, manage cart, place orders, view order history, submit feedback, receive notifications             |
| Simulated café staff / Admin process | A simulated process used only to demonstrate order progression | Automatically or manually update an order status so the customer can see Pending, Preparing, Ready for Collection, and Collected |

As this is an individual Customer Application, the Admin role will be simulated where needed. The Customer Application remains the main product being developed.

## 4. Scope

### In scope

- Customer registration using email and password.
- Secure customer login and logout.
- Protected customer dashboard/menu area.
- Browse café menu items, including drinks, cakes, and other products.
- View product information: name, description, price, and availability.
- Search for menu items by name.
- Filter menu items, for example by availability or product type.
- Add available products to a shopping cart.
- View, update, and remove items in the cart.
- Place an order and receive an order confirmation.
- View previous orders.
- Track the status of the current order.
- Submit feedback and product/service ratings.
- Receive notifications when an order status changes.
- Simulated order-status updates to demonstrate the complete customer workflow.

### Out of scope

- A complete separate Admin Application.
- Real payment processing.
- Delivery or courier tracking.
- Refunds and cancellations beyond basic order-status demonstration.
- Loyalty points or promotional campaigns.
- Multiple café locations.

## 5. Functional requirements

| ID    | Requirement                                                                        | Priority |
|-------|------------------------------------------------------------------------------------|----------|
| FR-01 | The app must allow a customer to register using an email address and password.     | Must     |
| FR-02 | The app must allow a customer to log in and log out securely.                      | Must     |
| FR-03 | The app must prevent unauthenticated users from accessing the customer dashboard.  | Must     |
| FR-04 | The app must display café menu items, including drinks, cakes, and other products. | Must     |
| FR-05 | The app must show each product’s name, description, price, and availability.       | Must     |
| FR-06 | The app must allow customers to search menu items by name.                         | Must     |
| FR-07 | The app must allow customers to filter menu items.                                 | Must     |
| FR-08 | The app must allow customers to add available products to a shopping cart.         | Must     |
| FR-09 | The app must allow customers to view, update, and remove cart items.               | Must     |
| FR-10 | The app must allow customers to place an order and receive confirmation.           | Must     |
| FR-11 | The app must allow customers to view previous orders.                              | Must     |
| FR-12 | The app must allow customers to track the status of a current order.               | Must     |
| FR-13 | The app must allow customers to submit feedback and product/service ratings.       | Must     |
| FR-14 | The app must notify customers when an order status changes.                        | Must     |
| FR-15 | The app must include at least one meaningful advanced technical integration.       | Must     |

## 6. Non-functional requirements

| ID     | Requirement                                                                                                         |
|--------|---------------------------------------------------------------------------------------------------------------------|
| NFR-01 | The app must be developed in Kotlin using Android Studio.                                                           |
| NFR-02 | The user interface must be clear, simple, and suitable for mobile use.                                              |
| NFR-03 | User input must be validated, with understandable error messages.                                                   |
| NFR-04 | Authentication credentials must be handled securely and must not be stored as plaintext.                            |
| NFR-05 | The app must handle common errors, such as invalid login details, unavailable products, and failed data operations. |
| NFR-06 | The app must use an appropriate database to store menu, cart, order, feedback, and user-related data.               |
| NFR-07 | The app must be tested across successful and failure paths.                                                         |
| NFR-08 | The app must not expose private API keys, passwords, or other sensitive information in GitHub.                      |

## 7. User journeys

### Registration and login

```text
Welcome / Login
   ├── Register
   │     └── Successful registration → Login or Dashboard
   └── Successful login → Customer Dashboard
Customer Dashboard
   └── Log out → Login
```

### Ordering journey

```text
Login → Menu
Menu → Product details → Add to cart
Cart → Update/remove items → Place order
Order confirmation → Order history / Order tracking
Order status changes → Notification
```

## 8. Data requirements

| Data entity | Key fields                                                              | Purpose                                         |
|-------------|-------------------------------------------------------------------------|-------------------------------------------------|
| User        | User ID, email, display name, authentication ID                         | Identifies the logged-in customer               |
| MenuItem    | Item ID, name, description, price, category, availability               | Represents a drink, cake, or other café product |
| CartItem    | Cart item ID, user ID, menu item ID, quantity                           | Represents an item selected before ordering     |
| Order       | Order ID, user ID, order date, status, total price                      | Represents a submitted customer order           |
| OrderItem   | Order item ID, order ID, menu item ID, quantity, price at time of order | Records the products included in an order       |
| Feedback    | Feedback ID, user ID, menu item or order ID, rating, comment, date      | Stores customer ratings and comments            |

## 9. Technical decisions

| Decision                | Chosen approach                                    | Reason                                                                                                                                                                                   |
|-------------------------|----------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Programming language    | Kotlin                                             | Mandatory for this coursework                                                                                                                                                            |
| Development environment | Android Studio                                     | Required for Android development                                                                                                                                                         |
| User interface          | XML                                                | Know how to use it more than Jetpack Compose                                                                                                                                             |
| Authentication          | Firebase Authentication with email and password    | Firebase creates the account, signs the customer in, and keeps the session. The password is never written to SQLite.                                                                     |
| Database                | One SQLite database on the device                  | This is the only store for menu items, cart lines, orders, order lines, and feedback.                                                                                                    |
| Order status            | A local simulator writes each new status to SQLite | A timer or a labelled test action updates the same order row. Reopening the order shows the saved status.                                                                                |
| Notifications           | A local notification after that SQLite update      | The message is sent only after the new status is saved. No Firestore copy is used.                                                                                                       |
| Advanced integration    | Open-Meteo weather API                             | After the menu loads, the app reads the current temperature and suggests hot or cold drinks. The result is not stored as a second menu. If the call fails, SQLite menu data still shows. |


| Store                   | What it owns                                                                                   | What it must not own                       |
|-------------------------|------------------------------------------------------------------------------------------------|--------------------------------------------|
| Firebase Authentication | Email, password, user id, session                                                              | Menu, cart, orders, prices, feedback       |
| SQLite                  | Menu items, cart, orders, order lines, feedback, and the Firebase user id on each customer row | Passwords, API keys, a second order status |

| Risk / constraint                                      | Impact                                                 | Planned response                                                                                                         |
|--------------------------------------------------------|--------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------|
| Cloud notification setup is unnecessary for one device | A second order store could get out of step with SQLite | Keep status and notifications on the device. Use Open-Meteo for the advanced integration, and test the failed-call path. |

- Admin actions are simulated on this device. The simulator changes the status field in SQLite. It does not call Firestore or a cloud function.
- Product availability is a field in the SQLite menu table. The demo changes it through seed data or a labelled test control, not through an admin app.

## 10. Acceptance criteria

| ID    | Acceptance criterion                                                                                                                        |
|-------|---------------------------------------------------------------------------------------------------------------------------------------------|
| AC-01 | Given valid registration details, when the customer submits the form, then an account is created.                                           |
| AC-02 | Given an already registered email, when the customer tries to register, then a duplicate-email error is shown.                              |
| AC-03 | Given valid login details, when the customer logs in, then the customer dashboard is displayed.                                             |
| AC-04 | Given invalid login details, when the customer logs in, then an error is shown and the dashboard is not displayed.                          |
| AC-05 | Given a logged-in customer, when they log out, then protected screens are no longer accessible.                                             |
| AC-06 | Given available menu items, when the customer opens the menu, then product names, prices, descriptions, and availability are visible.       |
| AC-07 | Given a search term, when the customer searches the menu, then matching products are displayed.                                             |
| AC-08 | Given an available product, when the customer adds it to the cart, then the cart updates.                                                   |
| AC-09 | Given items in the cart, when the customer places an order, then an order confirmation is shown and the order is saved.                     |
| AC-10 | Given a saved order, when the simulator changes its status, then SQLite holds the new status and the order screen shows it after reopening. |
| AC-11 | Given a successful status save, when notification permission is allowed, then the customer receives a local notification for that order.    |
| AC-12 | Given no network, when the menu opens, then SQLite products still appear and the weather suggestion shows a failure message.                |

## 11. Assumptions

- The café has a limited menu that can be represented in the app database.
- Product availability can change.
- Order statuses will follow: Pending, Preparing, Ready for Collection, and Collected.
- For an individual submission, Admin actions may be simulated using a timer, background process, or test administration interface.
- Payment is not part of this version of the application.

## 12. Risks and constraints

| Risk / constraint                               | Impact                                   | Planned response                                                                              |
|-------------------------------------------------|------------------------------------------|-----------------------------------------------------------------------------------------------|
| Limited time due to catching up on labs         | Features may need careful prioritisation | Build authentication and menu browsing first, then cart and orders                            |
| Firebase setup may take time                    | Development could be delayed             | Start with UI and validation, then integrate authentication                                   |
| Notification integration may be complex         | Could affect the final deadline          | Keep a simpler fallback, such as in-app status updates, while developing the full integration |
| Database design may change after tutor feedback | Rework may be needed                     | Treat this as PRD v1 and update it after each client meeting                                  |

## 13. Success measures

- A customer can register, log in, and log out successfully.
- A customer can find a product, add it to the cart, and place an order.
- A customer can view order history and see a status change.
- A customer can submit feedback or a rating.
- The app handles invalid input and failed actions without crashing.
- The advanced integration has a clear purpose and demonstrated benefit.