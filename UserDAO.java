package com.fooddelivery.dao;

import com.fooddelivery.model.User;
import java.util.*;

public class UserDAO {
    private Map<String, User> usersByUsername = new LinkedHashMap<>();
    private int nextId = 1;

    public User create(User u) {
        usersByUsername.put(u.getUsername(), u);
        return u;
    }

    public Optional<User> findByUsername(String uname) {
        return Optional.ofNullable(usersByUsername.get(uname));
    }

    public List<User> findAll() { return new ArrayList<>(usersByUsername.values()); }

    public void seed(User u) { usersByUsername.put(u.getUsername(), u); nextId = Math.max(nextId, u.getId()+1); }

    public int nextId() { return nextId++; }
}
