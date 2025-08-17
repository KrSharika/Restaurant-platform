package com.example.restaurant.dto;

import java.util.List;

public class OrderDTO {
    private Long userId;
    private List<Long> itemIds; // IDs of menu items
    private String specialInstructions;

    public OrderDTO() {}

    public OrderDTO(Long userId, List<Long> itemIds, String specialInstructions) {
        this.userId = userId;
        this.itemIds = itemIds;
        this.specialInstructions = specialInstructions;
    }

    // Getters & Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<Long> getItemIds() {
        return itemIds;
    }

    public void setItemIds(List<Long> itemIds) {
        this.itemIds = itemIds;
    }

    public String getSpecialInstructions() {
        return specialInstructions;
    }

    public void setSpecialInstructions(String specialInstructions) {
        this.specialInstructions = specialInstructions;
    }
}
