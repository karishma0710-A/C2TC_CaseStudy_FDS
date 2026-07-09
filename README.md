# FoodDeliverySystem_MVC (Java CLI - Admin & User)
# 🍽️ Food Management System

A Java-based Food Management System developed to demonstrate the implementation of object-oriented programming principles, layered architecture, and CRUD operations for managing users, restaurants, food items, and customer orders.

---

## 📌 Project Overview

The Food Management System provides a simple platform for managing restaurants, food items, customers, and orders. The application follows a layered architecture using Controllers, Services, and DAO classes to maintain clean and organized code.

---

## ✨ Features

- 👤 User Registration & Authentication
- 🔐 Admin Login & Management
- 🍔 Food Item Management
- 🏪 Restaurant Management
- 🛒 Order Processing
- 👥 Customer Management
- 📦 CRUD Operations
- 🏗️ Layered Architecture

---

## 📂 Project Structure

```
Food_Project
│
├── Main.java
│
├── Controller
│   ├── AdminController.java
│   ├── AuthController.java
│   └── UserController.java
│
├── Service
│   ├── AdminService.java
│   ├── AuthService.java
│   └── UserService.java
│
├── DAO
│   ├── FoodItemDAO.java
│   ├── RestaurantDAO.java
│   ├── OrderDAO.java
│   └── UserDAO.java
│
├── Model
│   ├── Admin.java
│   ├── User.java
│   ├── Customer.java
│   ├── Restaurant.java
│   ├── FoodItem.java
│   └── Order.java
│
└── README.md
```

---

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- DAO Design Pattern
- Eclipse IDE

---

## 🏗️ Architecture

```
User
   │
   ▼
Controller
   │
   ▼
Service
   │
   ▼
DAO
   │
   ▼
Database / Storage
```

---

## 🚀 Functional Modules

### 👤 User Module

- User Registration
- User Login
- Profile Management

### 🔐 Admin Module

- Admin Authentication
- User Management
- Food Management

### 🍽️ Restaurant Module

- Add Restaurant
- Update Restaurant
- View Restaurant Details

### 🍔 Food Module

- Add Food Item
- Update Food Item
- Delete Food Item
- View Food Menu

### 🛒 Order Module

- Place Order
- View Orders
- Manage Orders

---

## ▶️ How to Run

1. Clone this repository.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Build the project.
4. Run `Main.java`.
5. Test the application features.

---

## 📚 Learning Outcomes

This project helped in understanding:

- Java OOP Concepts
- MVC / Layered Architecture
- DAO Design Pattern
- CRUD Operations
- Controller-Service-DAO Workflow
- Code Organization

---

## 🚀 Future Enhancements

- MySQL Database Integration
- JDBC Implementation
- Spring Boot Migration
- REST API Development
- JWT Authentication
- Role-Based Access Control
- Online Payment Module
- Food Delivery Tracking

---

## 👩‍💻 Author

**Karishma A**

🎓 B.Tech Information Technology (2026)

💻 Aspiring Java Full Stack Developer

---

This project is a console (CLI) MVC-style Java application with:

- Role-based login (Admin / Customer)
- Admin controller for managing restaurants, food items, and orders
- User controller for browsing restaurants, viewing menu, placing orders
- In-memory DAOs (no DB). Easy to replace with JDBC later.

## Quick start (compile & run)

1. Ensure JDK 17+ installed.
2. From project root:
   ```
   javac -d out src/com/fooddelivery/**/*.java src/com/fooddelivery/*.java
   java -cp out com.fooddelivery.Main
   ```
3. Default admin credentials:
   id:1
   username: admin
   password: admin123

## Notes

- This is educational and intentionally simple.
- You can expand: persistence, tests, GUI or REST API.

## ⭐ Acknowledgement

This project was developed as part of my Java Full Stack learning journey to strengthen backend development and software architecture concepts.

⭐ If you found this repository useful, consider giving it a star!
