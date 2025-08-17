package com.example.restaurant.service;

import com.example.restaurant.entity.MenuItem;
import com.example.restaurant.repository.MenuItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemService {

    private static final Logger logger = LoggerFactory.getLogger(MenuItemService.class);

    @Autowired
    private MenuItemRepository menuItemRepository;

    public List<MenuItem> getAllMenuItems() {
        logger.info("Fetching all menu items");
        return menuItemRepository.findAll();
    }

    public MenuItem getMenuItemById(Long id) {
        logger.info("Fetching menu item with ID: {}", id);
        return menuItemRepository.findById(id).orElse(null);
    }

    public MenuItem saveMenuItem(MenuItem menuItem) {
        logger.info("Saving menu item: {}", menuItem.getName());
        return menuItemRepository.save(menuItem);
    }

    public void deleteMenuItem(Long id) {
        logger.warn("Deleting menu item with ID: {}", id);
        menuItemRepository.deleteById(id);
    }
}
