package com.fooddelivery.dao;

import com.fooddelivery.model.Restaurant;
import java.util.*;

public class RestaurantDAO {
    private Map<Integer, Restaurant> store = new LinkedHashMap<>();

    public Restaurant save(Restaurant r) { store.put(r.getId(), r); return r; }
    public Optional<Restaurant> findById(int id) { return Optional.ofNullable(store.get(id)); }
    public List<Restaurant> findAll() { return new ArrayList<>(store.values()); }
    public boolean delete(int id) { return store.remove(id) != null; }
}
