package com.fooddelivery.controller;

import com.fooddelivery.service.AuthService;
import com.fooddelivery.service.UserService;
import com.fooddelivery.dao.UserDAO;
import com.fooddelivery.model.*;
import java.util.Optional;
import java.util.Scanner;

public class AuthController {
    private AuthService authSvc;
    private UserService userSvc;
    private UserDAO userDao;
    private Scanner sc = new Scanner(System.in);

    public AuthController(AuthService a, UserService u, UserDAO ud) { this.authSvc=a; this.userSvc=u; this.userDao=ud; }

    public User loginMenu() {
        while (true) {
            System.out.println("\n--- WELCOME TO ByteBite Restaurant ---"); 
            System.out.println("1. Login\n2. Register (Customer)\n3. Exit"); System.out.print("Choose: ");
            int opt = readInt();
            switch(opt) {
                case 1: return login();
                case 2: register();
                case 3: return null;
                default: System.out.println("Invalid");
            }
        }
    }

    private User login() {
        System.out.print("Username: "); String u = sc.nextLine();
        System.out.print("Password: "); String p = sc.nextLine();
        Optional<User> ou = authSvc.login(u,p);
        if (!ou.isPresent()) { System.out.println("Invalid credentials"); return null; }
        return ou.get();
    }

    private void register() {
        System.out.print("Enter username: "); String uname = sc.nextLine();
        System.out.print("Enter password: "); String pwd = sc.nextLine();
        int id = userDao.nextId();
        Customer c = userSvc.registerCustomer(id, uname, pwd);
        System.out.println("Registered user id="+c.getUsername());
    }

    private int readInt() { while(true){ try{ String l = sc.nextLine(); return Integer.parseInt(l.trim()); } catch(Exception e){ System.out.print("Enter int: "); } } }
}
