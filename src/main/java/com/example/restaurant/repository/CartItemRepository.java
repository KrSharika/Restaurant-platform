package com.example.restaurant.repository;

import com.example.restaurant.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByMenuItemId(Long menuItemId); // optional helper method
}
