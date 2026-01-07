package com.fooddelivery.model;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private int id;
    private String name;
    private List<FoodItem> menu = new ArrayList<>();

    public Restaurant(int id, String name) { this.id = id; this.name = name; }
    public int getId() { return id; }
    public String getName() { return name; }
    public List<FoodItem> getMenu() { return menu; }
    public void addMenuItem(FoodItem f) { menu.add(f); }
    public boolean removeMenuItemById(int fid) { return menu.removeIf(m -> m.getId()==fid); }
    @Override public String toString() { return id+": "+name+" (menu="+menu.size()+")"; }
}
