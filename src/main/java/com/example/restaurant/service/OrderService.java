package com.example.restaurant.service;

import com.example.restaurant.entity.Order;
import com.example.restaurant.entity.OrderStatus;
import com.example.restaurant.entity.PaymentStatus;
import com.example.restaurant.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // ✅ Get all orders
    public List<Order> getAllOrders() {
        logger.info("Fetching all orders");
        List<Order> orders = orderRepository.findAll();
        logger.debug("Fetched {} orders", orders.size());
        return orders;
    }

    // ✅ Create order
    public Order createOrder(Order order) {
        logger.info("Creating new order for userId={}", 
                order.getUser() != null ? order.getUser().getId() : "N/A");

        Order savedOrder = orderRepository.save(order);

        logger.info("Order created successfully with id={}", savedOrder.getId());
        logger.debug("Saved order details: {}", savedOrder);

        return savedOrder;
    }

    // ✅ Update payment status
    public Order updatePaymentStatus(Long orderId, PaymentStatus status) {
        logger.info("Updating payment status for orderId={} to {}", orderId, status);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> {
                    logger.error("Order not found with id={}", orderId);
                    return new RuntimeException("Order not found with id: " + orderId);
                });

        order.setPaymentStatus(status);
        Order updated = orderRepository.save(order);

        logger.info("Payment status updated successfully for orderId={}", orderId);
        return updated;
    }

    // ✅ Update order lifecycle status
    public Order updateOrderStatus(Long orderId, OrderStatus status) {
        logger.info("Updating order status for orderId={} to {}", orderId, status);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> {
                    logger.error("Order not found with id={}", orderId);
                    return new RuntimeException("Order not found with id: " + orderId);
                });

        order.setOrderStatus(status);
        Order updated = orderRepository.save(order);

        logger.info("Order status updated successfully for orderId={}", orderId);
        return updated;
    }

    // ✅ Delete order
    public void deleteOrder(Long id) {
        logger.warn("Attempting to delete order with id={}", id);

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Order not found with id={}", id);
                    return new RuntimeException("Order not found with id: " + id);
                });

        orderRepository.delete(order);

        logger.info("Order with id={} deleted successfully", id);
    }
}
