# Mini Grocery Delivery App

This is a simple Kotlin Android assignment app made with XML layouts.

## Features

- Login screen with mobile number and fake OTP `1234`
- Home screen with search, category filter, product list and add to cart
- RecyclerView used for product list and cart list
- Cart screen with quantity increase, decrease and remove item
- Bill summary with delivery charge
- Checkout screen with delivery address and payment option
- Order success screen with order id, delivery time and order summary

## Tech Stack

- Kotlin
- XML layouts
- RecyclerView
- Simple in-memory cart using `CartStore`

## How To Run

1. Open the `MiniGroceryApp` folder in Android Studio.
2. Let Gradle sync finish.
3. Run the app on an emulator or Android phone.
4. Login using any 10 digit mobile number and OTP `1234`.

## Code Explanation

- `MainActivity` checks mobile number and OTP.
- `HomeActivity` displays products, search and category filter.
- `ProductAdapter` shows each product row and handles Add button click.
- `CartStore` keeps selected cart items while the app is open.
- `CartActivity` shows cart items, quantity buttons and bill.
- `CheckoutActivity` takes address and payment option.
- `SuccessActivity` shows order success details and clears the cart.

This project intentionally avoids advanced architecture so the flow is easy to understand and explain.
