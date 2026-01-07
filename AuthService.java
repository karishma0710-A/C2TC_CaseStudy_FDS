package com.fooddelivery.service;

import com.fooddelivery.dao.UserDAO;
import com.fooddelivery.model.User;
import java.util.Optional;

public class AuthService {
    private UserDAO userDao;
    public AuthService(UserDAO userDao) { this.userDao = userDao; }

    public Optional<User> login(String username, String password) {
        Optional<User> ou = userDao.findByUsername(username);
        if (!ou.isPresent()) return Optional.empty();
        User u = ou.get();
        if (u.getPassword().equals(password)) return Optional.of(u);
        return Optional.empty();
    }
}
