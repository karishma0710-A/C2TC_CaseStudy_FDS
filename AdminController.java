package com.fooddelivery.controller;

import com.fooddelivery.service.AdminService;
import com.fooddelivery.model.*;
import java.util.List;
import java.util.Scanner;

public class AdminController {
    private AdminService adminSvc;
    private Scanner sc = new Scanner(System.in);

    public AdminController(AdminService svc) { this.adminSvc = svc; }

    public void menu() {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Restaurant\n2. Remove Restaurant\n3. Add Food Item\n4. Remove Food Item\n5. View All Restaurants\n6. View All Orders\n7. Update Order Status\n8. Back");
            System.out.print("Choose: ");
            int opt = readInt();
            switch (opt) {
                case 1: addRestaurant(); break;
                case 2: removeRestaurant(); break;
                case 3: addFoodItem(); break;
                case 4: removeFoodItem(); break;
                case 5: viewRestaurants(); break;
                case 6: viewOrders(); break;
                case 7: updateOrderStatus(); break;
                case 8: return;
                default: System.out.println("Invalid");
            }
        }
    }

    private void addRestaurant() {
        System.out.print("Enter restaurant id: "); int id = readInt();
        System.out.print("Enter name: "); String name = sc.nextLine();
        adminSvc.addRestaurant(new Restaurant(id, name));
        System.out.println("Added");
    }

    private void removeRestaurant() {
        System.out.print("Enter restaurant id to remove: "); int id = readInt();
        System.out.println(adminSvc.removeRestaurant(id) ? "Removed" : "Not found");
    }

    private void addFoodItem() {
        System.out.print("Enter food id: "); int id = readInt();
        System.out.print("Enter name: "); String name = sc.nextLine();
        System.out.print("Enter price: "); double p = readDouble();
        adminSvc.addFoodItem(new FoodItem(id, name, p));
        System.out.println("Added food");
    }

    private void removeFoodItem() {
        System.out.print("Enter food id to remove: "); int id = readInt();
        System.out.println(adminSvc.removeFoodItem(id) ? "Removed" : "Not found");
    }

    private void viewRestaurants() {
        System.out.println("Restaurants:");
        for (Restaurant r : adminSvc.listRestaurants()) System.out.println(r);
        System.out.println("Global Foods:"); for (FoodItem f : adminSvc.listAllFood()) System.out.println(f);
    }

    private void viewOrders() {
        System.out.println("Orders:"); for (Order o : adminSvc.listOrders()) System.out.println(o);
    }

    private void updateOrderStatus() {
        System.out.print("Enter order id: "); int id = readInt();
        System.out.print("Enter new status: "); String s = sc.nextLine();
        System.out.println(adminSvc.updateOrderStatus(id, s) ? "Updated" : "Not found");
    }

    private int readInt() { while(true){ try{ String l = sc.nextLine(); return Integer.parseInt(l.trim()); } catch(Exception e){ System.out.print("Enter int: "); } } }
    private double readDouble() { while(true){ try{ String l = sc.nextLine(); return Double.parseDouble(l.trim()); } catch(Exception e){ System.out.print("Enter number: "); } } }
}
