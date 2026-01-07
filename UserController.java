package com.fooddelivery.controller;

import com.fooddelivery.service.UserService;
import com.fooddelivery.model.*;
import java.util.Optional;
import java.util.Scanner;

public class UserController {
    private UserService userSvc;
    private Scanner sc = new Scanner(System.in);
    private Customer current;

    public UserController(UserService svc, Customer c) { this.userSvc = svc; this.current = c; }

    public void menu() {
        while (true) {
            System.out.println("\n--- USER MENU ---");
            System.out.println("1. Browse Restaurants\n2. Browse Restaurant Menu\n3. Place Order\n4. My Orders\n5. Logout");
            System.out.print("Choose: ");
            int opt = readInt();
            switch(opt) {
                case 1: listRestaurants(); break;
                case 2: browseMenu(); break;
                case 3: placeOrder(); break;
                case 4: myOrders(); break;
                case 5: return;
                default: System.out.println("Invalid");
            }
        }
    }

    private void listRestaurants() {
        System.out.println("Restaurants:"); for (Restaurant r : userSvc.browseRestaurants()) System.out.println(r);
    }

    private void browseMenu() {
        System.out.print("Enter restaurant id: "); int rid = readInt();
        Optional<Restaurant> or = userSvc.getRestaurant(rid);
        if (!or.isPresent()) { System.out.println("Not found"); return; }
        System.out.println("Menu:"); for (FoodItem f : or.get().getMenu()) System.out.println(f);
    }

    private void placeOrder() {
        System.out.print("Enter restaurant id: "); int rid = readInt();
        Optional<Restaurant> or = userSvc.getRestaurant(rid);
        if (!or.isPresent()) { System.out.println("Restaurant not found"); return; }
        Order o = new Order(0, current);
        while (true) {
            System.out.print("Enter food id to add (0 finish): "); int fid = readInt();
            if (fid==0) break;
            FoodItem found = null;
            for (FoodItem f : or.get().getMenu()) if (f.getId()==fid) found = f;
            if (found==null) { System.out.println("Item not in menu"); continue; }
            System.out.print("Quantity: "); int q = readInt(); o.addItem(found,q);
        }
        Order placed = userSvc.placeOrder(o);
        System.out.println("Placed order id="+placed.getOrderId()+" total=Rs."+placed.getTotal());
    }

    private void myOrders() {
        System.out.println("My Orders:"); for (Order o : userSvc.myOrders(current)) System.out.println(o);
    }

    private int readInt() { while(true){ try{ String l = sc.nextLine(); return Integer.parseInt(l.trim()); } catch(Exception e){ System.out.print("Enter int: "); } } }
}
