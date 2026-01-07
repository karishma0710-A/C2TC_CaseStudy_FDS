package com.fooddelivery.dao;

import com.fooddelivery.model.FoodItem;
import java.util.*;

public class FoodItemDAO {
    private Map<Integer, FoodItem> store = new LinkedHashMap<>();
    public FoodItem save(FoodItem f) { store.put(f.getId(), f); return f; }
    public Optional<FoodItem> findById(int id) { return Optional.ofNullable(store.get(id)); }
    public List<FoodItem> findAll() { return new ArrayList<>(store.values()); }
    public boolean delete(int id) { return store.remove(id)!=null; }
}
