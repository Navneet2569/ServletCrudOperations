package com.example.ServletCrudOperations.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.ServletCrudOperations.model.User;

public class UserService {

    private Map<Integer, User> userDB;

    public UserService() {
        userDB = new HashMap<>();
    }

    public User createUser(User userReq) {
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }

    public User getUserById(Integer id) {
        return userDB.getOrDefault(id, null);
    }

    public List<User> getAllUsers() {
        return (List<User>) userDB.values();
    }

    public User updateUser(User user) {
        userDB.put(user.getId(), user);
        return user;
    }

    public void deleteUser(Integer id) {
        userDB.remove(id);
    }
}
