# FlowerHouse – Android Flower Shop Application

## Overview
FlowerHouse is an Android application developed using **Java and XML** in **Android Studio**.  
The application simulates a flower shop where users can browse bouquets, manage a shopping cart, and place orders. It also includes basic user authentication features.

This project demonstrates Android fundamentals such as activity navigation, UI design, adapters, and user interaction handling.

---

## Features
- User Login
- User Registration (Sign Up)
- Forgot Password functionality
- Reset Password screen
- Home/Main screen
- Bouquet listing and detail view
- Add to Cart functionality
- Shopping Cart management
- Checkout process
- Order confirmation screen
- Orders history
- RecyclerView-based lists
- Intent-based navigation between activities

---

## Technologies Used
- **Programming Language:** Java
- **UI Design:** XML
- **IDE:** Android Studio
- **Minimum SDK:** 21
- **Version Control:** Git & GitHub

---

## Project Structure
```
app/
 ├── java/com/example/flowerhouse/
 │   ├── LoginActivity.java
 │   ├── SignUpActivity.java
 │   ├── ForgotPasswordActivity.java
 │   ├── ResetPasswordActivity.java
 │   ├── MainActivity.java
 │   ├── BouquetDetailActivity.java
 │   ├── CartActivity.java
 │   ├── CheckoutActivity.java
 │   ├── OrderConfirmationActivity.java
 │   ├── OrdersActivity.java
 │   ├── CartAdapter.java
 │   ├── OrdersAdapter.java
 │   ├── CartItem.java
 │   ├── Order.java
 │   └── CartManager.java
 │
 ├── res/layout/
 │   ├── activity_login.xml
 │   ├── activity_sign_up.xml
 │   ├── activity_forgot_password.xml
 │   ├── activity_reset_password.xml
 │   ├── activity_main.xml
 │   ├── activity_bouquet_detail.xml
 │   ├── activity_cart.xml
 │   ├── activity_checkout.xml
 │   ├── activity_order_confirmation.xml
 │   ├── activity_orders.xml
 │   └── cart_item.xml
 │
 └── AndroidManifest.xml
```

---

## Application Flow
1. App launches with Login screen
2. User can log in, register, or recover password
3. After login, user reaches the main screen
4. User browses bouquets and adds items to cart
5. Cart allows checkout and order placement
6. Orders can be viewed in order history

---

## How to Run the Project
1. Clone the repository
2. Open the project in Android Studio
3. Let Gradle sync complete
4. Run the app on an emulator or physical device

---

## Future Improvements
- Persistent storage using SQLite or Room
- API-based product fetching
- User authentication with backend
- Dark/Light theme support
- Offline mode support
- Improved UI using Material Design

---

## Author
Safa Faisal

---

## License
This project is created for educational purposes.
