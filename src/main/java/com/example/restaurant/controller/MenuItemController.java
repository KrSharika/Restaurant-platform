package com.example.restaurant.controller;

import com.example.restaurant.entity.MenuItem;
import com.example.restaurant.service.MenuItemService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu-items")
public class MenuItemController {

    private static final Logger log = LoggerFactory.getLogger(MenuItemController.class);

    @Autowired
    private MenuItemService menuItemService;

    // Get all menu items
    @GetMapping
    public List<MenuItem> getAllMenuItems() {
        log.info("Fetching all menu items");
        return menuItemService.getAllMenuItems();
    }

    // Get a menu item by ID
    @GetMapping("/{id}")
    public MenuItem getMenuItemById(@PathVariable Long id) {
        log.info("Fetching menu item with ID: {}", id);
        return menuItemService.getMenuItemById(id);
    }

    // Add a new menu item
    @PostMapping
    public MenuItem createMenuItem(@RequestBody MenuItem menuItem) {
        log.info("Creating new menu item: {}", menuItem.getName());
        MenuItem saved = menuItemService.saveMenuItem(menuItem);
        log.info("Menu item created successfully with ID: {}", saved.getId());
        return saved;
    }

    // Update an existing menu item
    @PutMapping("/{id}")
    public MenuItem updateMenuItem(@PathVariable Long id, @RequestBody MenuItem menuItem) {
        log.info("Updating menu item with ID: {}", id);
        MenuItem existingItem = menuItemService.getMenuItemById(id);
        if (existingItem != null) {
            existingItem.setName(menuItem.getName());
            existingItem.setDescription(menuItem.getDescription());
            existingItem.setPrice(menuItem.getPrice());
            MenuItem updated = menuItemService.saveMenuItem(existingItem);
            log.info("Menu item updated successfully with ID: {}", updated.getId());
            return updated;
        }
        log.warn("Menu item with ID: {} not found for update", id);
        return null;
    }

    // Delete a menu item
    @DeleteMapping("/{id}")
    public void deleteMenuItem(@PathVariable Long id) {
        log.info("Deleting menu item with ID: {}", id);
        menuItemService.deleteMenuItem(id);
        log.info("Menu item with ID: {} deleted successfully", id);
    }
}
