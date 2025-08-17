package com.example.restaurant.service;

import com.example.restaurant.entity.Order;
import com.example.restaurant.entity.User;
import com.example.restaurant.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void testGetAllOrders() {
        // Create Users
        User user1 = new User();
        user1.setId(101L);

        User user2 = new User();
        user2.setId(102L);

        // Create Orders
        Order order1 = new Order();
        order1.setId(1L);
        order1.setUser(user1);

        Order order2 = new Order();
        order2.setId(2L);
        order2.setUser(user2);

        // Mock repository
        when(orderRepository.findAll()).thenReturn(Arrays.asList(order1, order2));

        // Call service
        List<Order> orders = orderService.getAllOrders();

        // Assertions
        assertEquals(2, orders.size());
        assertEquals(101L, orders.get(0).getUser().getId());
        assertEquals(102L, orders.get(1).getUser().getId());

        // Verify interaction
        verify(orderRepository, times(1)).findAll();
    }
}
