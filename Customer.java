package com.fooddelivery.model;

public class Customer extends User {
    public Customer(int id, String username, String password) {
        super(id, username, password, Role.CUSTOMER);
    }
}
