package com.example.restaurant;

import com.example.restaurant.entity.MenuItem;
import com.example.restaurant.entity.User;
import com.example.restaurant.repository.MenuItemRepository;
import com.example.restaurant.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(MenuItemRepository menuRepo,
                                      UserRepository userRepo,
                                      PasswordEncoder passwordEncoder) {
        return args -> {

            // Insert menu items
            if (menuRepo.count() == 0) {
                menuRepo.save(new MenuItem(null, "Pizza", "Cheese Burst Pizza", 250.0, true, "Main Course", null));
                menuRepo.save(new MenuItem(null, "Burger", "Crispy Veg Patty", 120.0, true, "Snacks", null));
                menuRepo.save(new MenuItem(null, "Pasta", "White Sauce Pasta", 180.0, true, "Main Course", null));
                log.info("✅ Sample menu items inserted successfully!");
            } else {
                log.info("ℹ️ Menu already contains data. Skipping sample insert.");
            }

            // Insert users with ENCODED passwords
            if (userRepo.count() == 0) {
                userRepo.save(new User(null, "sharika", "Sharika R", passwordEncoder.encode("password123"), "sharika@example.com"));
                userRepo.save(new User(null, "bhoomika", "Bhoomika S", passwordEncoder.encode("pass456"), "bhoomika@example.com"));
                userRepo.save(new User(null, "shobha", "Shobha K", passwordEncoder.encode("pass789"), "shobha@example.com"));
                log.info("✅ Sample users inserted successfully (encoded passwords)!");
            } else {
                log.info("ℹ️ Users already exist. Skipping sample insert.");
            }
        };
    }
}
