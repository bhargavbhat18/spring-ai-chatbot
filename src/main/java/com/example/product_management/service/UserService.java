package com.example.product_management.service;

// Only import YOUR User model, nothing from org.apache.catalina
import com.example.product_management.model.User;

import java.util.List;

// Renamed back to UserService to match your implementation class
public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}