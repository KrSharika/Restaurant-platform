package com.example.restaurant.service;

import com.example.restaurant.entity.User;
import com.example.restaurant.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    // ✅ Get all users
    public List<User> getAllUsers() {
        logger.info("Fetching all users");
        List<User> users = userRepo.findAll();
        logger.debug("Fetched {} users", users.size());
        return users;
    }

    // ✅ Get user by ID
    public User getUserById(Long id) {
        logger.info("Fetching user with id={}", id);
        return userRepo.findById(id).orElseGet(() -> {
            logger.warn("User not found with id={}", id);
            return null;
        });
    }

    // ✅ Create user
    public User createUser(User user) {
        logger.info("Creating new user with username={} and email={}", user.getUsername(), user.getEmail());
        User savedUser = userRepo.save(user);
        logger.info("User created successfully with id={}", savedUser.getId());
        logger.debug("Created user details: {}", savedUser);
        return savedUser;
    }

    // ✅ Update user
    public User updateUser(Long id, User updatedUser) {
        logger.info("Updating user with id={}", id);
        return userRepo.findById(id).map(user -> {
            user.setUsername(updatedUser.getUsername());
            user.setFullName(updatedUser.getFullName());
            user.setPassword(updatedUser.getPassword());
            user.setEmail(updatedUser.getEmail());
            User saved = userRepo.save(user);
            logger.info("User updated successfully with id={}", id);
            logger.debug("Updated user details: {}", saved);
            return saved;
        }).orElseGet(() -> {
            logger.warn("User not found with id={}, update failed", id);
            return null;
        });
    }

    // ✅ Delete user
    public void deleteUser(Long id) {
        logger.warn("Attempting to delete user with id={}", id);
        if (!userRepo.existsById(id)) {
            logger.error("User not found with id={}, delete failed", id);
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepo.deleteById(id);
        logger.info("User deleted successfully with id={}", id);
    }
}
