package com.fooddelivery.service;

import com.fooddelivery.dao.*;
import com.fooddelivery.model.*;
import java.util.*;

public class AdminService {
    private RestaurantDAO restDao;
    private FoodItemDAO foodDao;
    private OrderDAO orderDao;

    public AdminService(RestaurantDAO r, FoodItemDAO f, OrderDAO o) { this.restDao=r; this.foodDao=f; this.orderDao=o; }

    // restaurants
    public Restaurant addRestaurant(Restaurant r) { return restDao.save(r); }
    public boolean removeRestaurant(int id) { return restDao.delete(id); }
    public List<Restaurant> listRestaurants() { return restDao.findAll(); }

    // food items (global)
    public FoodItem addFoodItem(FoodItem f) { return foodDao.save(f); }
    public boolean removeFoodItem(int id) { return foodDao.delete(id); }
    public List<FoodItem> listAllFood() { return foodDao.findAll(); }

    // orders
    public List<Order> listOrders() { return orderDao.findAll(); }
    public boolean updateOrderStatus(int orderId, String status) {
        Optional<Order> o = orderDao.findById(orderId);
        if (!o.isPresent()) return false;
        o.get().setStatus(status);
        return orderDao.update(o.get());
    }
}
