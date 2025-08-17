package com.example.restaurant.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.restaurant.entity.MenuItem;
import com.example.restaurant.repository.MenuItemRepository;

class MenuItemServiceTest {

    @Mock
    private MenuItemRepository menuRepository;

    @InjectMocks
    private MenuItemService menuService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllMenuItems() {
        MenuItem item1 = new MenuItem();
        item1.setId(1L);
        item1.setName("Pizza");
        item1.setPrice(250.0);

        MenuItem item2 = new MenuItem();
        item2.setId(2L);
        item2.setName("Burger");
        item2.setPrice(150.0);

        when(menuRepository.findAll()).thenReturn(Arrays.asList(item1, item2));

        List<MenuItem> menuList = menuService.getAllMenuItems();

        assertEquals(2, menuList.size());
        assertEquals("Pizza", menuList.get(0).getName());
        verify(menuRepository, times(1)).findAll();
    }
}
