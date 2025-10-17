package com.company.foodorderingsystem.dao;

import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import io.jmix.core.DataManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderDaoTest {

    @Mock
    private DataManager dataManager;

    @InjectMocks
    private OrderDao orderDao;

    private User user;
    private Order order;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setUsername("vaishnavi");

        order = new Order();
    }




    @Test
    void testSaveOrder() {
        when(dataManager.save(order)).thenReturn(order);

        Order saved = orderDao.save(order);

        assertEquals(order, saved);
        verify(dataManager, times(1)).save(order);
    }

    @Test
    void testDeleteOrder() {
        doNothing().when(dataManager).remove(order);

        orderDao.delete(order);

        verify(dataManager, times(1)).remove(order);
    }
}
