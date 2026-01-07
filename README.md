# FoodDeliverySystem_MVC (Java CLI - Admin & User)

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
