package com.example.restaurant.controller;

import com.example.restaurant.entity.User;
import com.example.restaurant.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ✅ Get all users
    @GetMapping
    public List<User> getAllUsers() {
        log.info("Fetching all users");
        List<User> users = userService.getAllUsers();
        log.info("Fetched {} users", users.size());
        return users;
    }

    // ✅ Get user by ID
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        log.info("Fetching user with ID: {}", id);
        User user = userService.getUserById(id);
        log.info("Fetched user: {} (username: {})", user.getId(), user.getUsername());
        return user;
    }

    // ✅ Create new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        log.info("Creating new user with username: {}", user.getUsername());
        User created = userService.createUser(user);
        log.info("User created successfully with ID: {}", created.getId());
        return created;
    }

    // ✅ Update user
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        log.info("Updating user with ID: {}", id);
        User updated = userService.updateUser(id, user);
        log.info("User with ID: {} updated successfully", updated.getId());
        return updated;
    }

    // ✅ Delete user
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        log.info("Deleting user with ID: {}", id);
        userService.deleteUser(id);
        log.info("User with ID: {} deleted successfully", id);
        return "User deleted successfully!";
    }
}
