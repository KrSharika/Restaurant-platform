package com.example.restaurant.service;

import com.example.restaurant.entity.CartItem;
import com.example.restaurant.repository.CartItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartItemService {

    private static final Logger logger = LoggerFactory.getLogger(CartItemService.class);

    @Autowired
    private CartItemRepository cartItemRepository;

    // Get all cart items
    public List<CartItem> getAllCartItems() {
        logger.info("Fetching all cart items");
        List<CartItem> items = cartItemRepository.findAll();
        logger.debug("Found {} cart items", items.size());
        return items;
    }

    // Get cart item by ID
    public CartItem getCartItemById(Long id) {
        logger.info("Fetching cart item with id {}", id);
        return cartItemRepository.findById(id).orElse(null);
    }

    // Save or update a cart item
    public CartItem saveCartItem(CartItem cartItem) {
        if (cartItem.getId() == null) {
            logger.info("Creating new cart item for menuItemId {} with quantity {}",
                    cartItem.getMenuItem() != null ? cartItem.getMenuItem().getId() : null,
                    cartItem.getQuantity());
        } else {
            logger.info("Updating cart item with id {}", cartItem.getId());
        }
        return cartItemRepository.save(cartItem);
    }

    // Delete a cart item
    public void deleteCartItem(Long id) {
        logger.warn("Deleting cart item with id {}", id);
        cartItemRepository.deleteById(id);
    }

    // Optional: Get all cart items for a menu item
    public List<CartItem> getCartItemsByMenuItemId(Long menuItemId) {
        logger.info("Fetching cart items for menuItemId {}", menuItemId);
        return cartItemRepository.findByMenuItemId(menuItemId);
    }
}
