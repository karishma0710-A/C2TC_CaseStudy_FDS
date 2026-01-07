package com.fooddelivery.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class Order {
    private int orderId;
    private Customer customer;
    private Map<FoodItem,Integer> items = new LinkedHashMap<>();
    private String status = "Placed";

    public Order(int orderId, Customer customer) { this.orderId = orderId; this.customer = customer; }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public Map<FoodItem,Integer> getItems() { return items; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void addItem(FoodItem f, int q) {
        if (q<=0) return;
        items.put(f, items.getOrDefault(f,0)+q);
    }

    public double getTotal() {
        double t=0; for (Map.Entry<FoodItem,Integer> e: items.entrySet()) t += e.getKey().getPrice()*e.getValue();
        return t;
    }

    @Override public String toString() {
        return "Order{"+orderId+",cust="+customer.getUsername()+",items="+items.size()+",total=Rs."+getTotal()+",status="+status+"}";
    }
}
