package com.example.restaurant.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.restaurant.entity.CartItem;
import com.example.restaurant.repository.MenuItemRepository;
import com.example.restaurant.service.CartItemService;

@RestController
@RequestMapping("/cart-items")
public class CartItemController {

    private static final Logger log = LoggerFactory.getLogger(CartItemController.class);

    @Autowired
    private CartItemService cartItemService;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @GetMapping
    public List<CartItem> getAllCartItems() {
        log.info("Fetching all cart items");
        return cartItemService.getAllCartItems();
    }

    @GetMapping("/{id}")
    public CartItem getCartItemById(@PathVariable Long id) {
        log.info("Fetching cart item with ID: {}", id);
        return cartItemService.getCartItemById(id);
    }

    @PostMapping
    public CartItem createCartItem(@RequestBody CartItem cartItem) {
        log.info("Creating new cart item for menuItem ID: {}", cartItem.getMenuItem().getId());
        cartItem.setMenuItem(menuItemRepository.findById(cartItem.getMenuItem().getId()).orElse(null));
        CartItem saved = cartItemService.saveCartItem(cartItem);
        log.info("Cart item created successfully with ID: {}", saved.getId());
        return saved;
    }

    @PutMapping("/{id}")
    public CartItem updateCartItem(@PathVariable Long id, @RequestBody CartItem cartItem) {
        log.info("Updating cart item with ID: {}", id);
        CartItem existing = cartItemService.getCartItemById(id);
        if (existing != null) {
            existing.setMenuItem(menuItemRepository.findById(cartItem.getMenuItem().getId()).orElse(null));
            existing.setQuantity(cartItem.getQuantity());
            existing.setPriceAtPurchase(cartItem.getPriceAtPurchase());
            CartItem updated = cartItemService.saveCartItem(existing);
            log.info("Cart item updated successfully with ID: {}", updated.getId());
            return updated;
        }
        log.warn("Cart item with ID: {} not found for update", id);
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteCartItem(@PathVariable Long id) {
        log.info("Deleting cart item with ID: {}", id);
        cartItemService.deleteCartItem(id);
        log.info("Cart item with ID: {} deleted successfully", id);
    }
}
