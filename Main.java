package com.fooddelivery;

import com.fooddelivery.dao.*;
import com.fooddelivery.model.*;
import com.fooddelivery.service.*;
import com.fooddelivery.controller.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // DAOs
        UserDAO userDao = new UserDAO();
        RestaurantDAO restDao = new RestaurantDAO();
        FoodItemDAO foodDao = new FoodItemDAO();
        OrderDAO orderDao = new OrderDAO();

        // seed admin and sample data
        Admin admin = new Admin(1, "admin", "admin123");
        userDao.seed(admin);

        Restaurant r1 = new Restaurant(1, "ByteBite");
        r1.addMenuItem(new FoodItem(2, "Pav Bhaji", 140.0));
        r1.addMenuItem(new FoodItem(3, "Paneer Butter Masala", 220.0));
        restDao.save(r1);

        // Services
        AuthService authSvc = new AuthService(userDao);
        AdminService adminSvc = new AdminService(restDao, foodDao, orderDao);
        UserService userSvc = new UserService(userDao, restDao, orderDao, foodDao);

        // Controllers
        AuthController authCtrl = new AuthController(authSvc, userSvc, userDao);
        AdminController adminCtrl = new AdminController(adminSvc);

        Scanner sc = new Scanner(System.in);
        while (true) {
            User user = authCtrl.loginMenu();
            if (user == null) { System.out.println("Goodbye"); break; }
            if (user.getRole() == User.Role.ADMIN) {
                adminCtrl.menu();
            } else if (user.getRole() == User.Role.CUSTOMER) {
                UserController uc = new UserController(userSvc, new Customer(user.getId(), user.getUsername(), user.getPassword()));
                uc.menu();
            }
        }
        sc.close();
    }
}
