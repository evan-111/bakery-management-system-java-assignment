# Bakery Management System

A console-based Java application that simulates a bakery's inventory and ordering system. Users can interact as either an **Admin** or a **Customer**.

## Features

### Admin
- Login with hardcoded credentials (`adminemail` / `adminpassword`)
- Manage the bakery menu: add, edit, and delete items
- View the full menu (with quantities)
- View a daily sales report (total items in stock, total orders today, total sales today)

### Customer
- Register a new account (email + password)
- Log in with existing credentials
- Browse the customer menu (item name and price)
- Place orders (items decrement from inventory)
- Make payments (enter amount, receive change)
- View personal order history

## Class Overview

| Class | Description |
|---|---|
| `Main` | Entry point; prompts the user to choose Admin, Customer, or Exit |
| `User` | Base class with shared user storage and lookup methods |
| `Admin` | Menu management, login, report viewing |
| `Customer` | Registration, login, ordering, payment, order history |
| `BakeryItems` | Item model and inventory container with add/edit/delete operations |
| `Menu` | Renders the menu for admin and customer views |
| `Order` | Handles ordering workflow and contains the `OrderDetail` inner class |
| `OrderHistory` | Tracks item names ordered by a customer |
| `Payment` | Processes payment, calculates change |
| `Report` | Generates a daily sales report (filtered by today's date) |

## How to Run

```bash
javac *.java
java Main
```

## Notes

- All classes are in the default (unnamed) package — no build system is used.
- Admin credentials are hardcoded in `Admin.java`.
- Customer data (email + password) persists only for the duration of the session (in-memory).

