package com.fooddelivery.service;

import com.fooddelivery.dao.*;
import com.fooddelivery.model.*;
import java.util.*;

public class UserService {
    private UserDAO userDao;
    private RestaurantDAO restDao;
    private OrderDAO orderDao;
    private FoodItemDAO foodDao;

    public UserService(UserDAO u, RestaurantDAO r, OrderDAO o, FoodItemDAO f) {
        this.userDao=u; this.restDao=r; this.orderDao=o; this.foodDao=f;
    }

    public Customer registerCustomer(int id, String username, String password) {
        Customer c = new Customer(id, username, password);
        userDao.create(c);
        return c;
    }

    public List<Restaurant> browseRestaurants() { return restDao.findAll(); }

    public Optional<Restaurant> getRestaurant(int id) { return restDao.findById(id); }

    public Order placeOrder(Order o) { return orderDao.save(o); }

    public List<Order> myOrders(Customer c) {
        List<Order> res = new ArrayList<>();
        for (Order o : orderDao.findAll()) if (o.getCustomer().getUsername() == c.getUsername()) res.add(o);
        return res;
    }
}
