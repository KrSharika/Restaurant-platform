package com.example.restaurant.controller;

import com.example.restaurant.entity.Order;
import com.example.restaurant.entity.OrderStatus;
import com.example.restaurant.entity.PaymentStatus;
import com.example.restaurant.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // ✅ Get all orders
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        log.info("Fetching all orders");
        List<Order> orders = orderService.getAllOrders();
        log.info("Fetched {} orders", orders.size());
        return ResponseEntity.ok(orders);
    }

    // ✅ Create order
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        log.info("Creating new order for user: {}", 
                 order.getUser() != null ? order.getUser().getUsername() : "unknown");
        Order createdOrder = orderService.createOrder(order);
        log.info("Order created successfully with ID: {}", createdOrder.getId());
        return ResponseEntity.ok(createdOrder);
    }

    // ✅ Update payment status
    @PutMapping("/{id}/payment-status")
    public ResponseEntity<Order> updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam("status") PaymentStatus status) {
        log.info("Updating payment status for order ID: {} to {}", id, status);
        Order updatedOrder = orderService.updatePaymentStatus(id, status);
        log.info("Payment status updated successfully for order ID: {}", updatedOrder.getId());
        return ResponseEntity.ok(updatedOrder);
    }

    // ✅ Update order lifecycle status
    @PutMapping("/{id}/order-status")
    public ResponseEntity<Order> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam("status") OrderStatus status) {
        log.info("Updating order status for order ID: {} to {}", id, status);
        Order updatedOrder = orderService.updateOrderStatus(id, status);
        log.info("Order status updated successfully for order ID: {}", updatedOrder.getId());
        return ResponseEntity.ok(updatedOrder);
    }

    // ✅ Delete order
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        log.info("Deleting order with ID: {}", id);
        orderService.deleteOrder(id);
        log.info("Order with ID: {} deleted successfully", id);
        return ResponseEntity.noContent().build();
    }
}
