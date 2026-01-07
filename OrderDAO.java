package com.fooddelivery.dao;

import com.fooddelivery.model.Order;
import java.util.*;

public class OrderDAO {
    private Map<Integer, Order> store = new LinkedHashMap<>();
    private int nextId = 1;
    public Order save(Order o) {
        if (o.getOrderId() == 0) {
            try {
                java.lang.reflect.Field f = Order.class.getDeclaredField("orderId");
                f.setAccessible(true);
                f.setInt(o, nextId++);
            } catch (Exception e) { /* ignore */ }
        }
        store.put(o.getOrderId(), o);
        return o;
    }
    public Optional<Order> findById(int id) { return Optional.ofNullable(store.get(id)); }
    public List<Order> findAll() { return new ArrayList<>(store.values()); }
    public boolean update(Order o) { if (!store.containsKey(o.getOrderId())) return false; store.put(o.getOrderId(), o); return true; }
}
