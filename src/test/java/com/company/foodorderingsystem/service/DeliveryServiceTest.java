package com.company.foodorderingsystem.service;

import com.company.foodorderingsystem.dao.DeliveryDao;
import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeliveryServiceTest {

    @Mock
    private DeliveryDao deliveryDao;

    @InjectMocks
    private DeliveryService deliveryService;

    private User deliveryUser;
    private Order order1;
    private Order order2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        deliveryUser = new User();
        deliveryUser.setUsername("delivery_boy");

        order1 = new Order();
        order1.setId(java.util.UUID.randomUUID());
        order1.setDeliveryBoy(deliveryUser);
        order1.setStatus("Asigned");

        order2 = new Order();
        order2.setId(java.util.UUID.randomUUID());
        order2.setDeliveryBoy(deliveryUser);
        order2.setStatus("Asigned");
    }

    @Test
    void testGetAssignedOrders() {
        when(deliveryDao.findAssignedOrders(deliveryUser))
                .thenReturn(Arrays.asList(order1, order2));

        List<Order> orders = deliveryService.getAssignedOrders(deliveryUser);

        assertNotNull(orders);
        assertEquals(2, orders.size());
        verify(deliveryDao, times(1)).findAssignedOrders(deliveryUser);
    }

    @Test
    void testUpdateDeliveryStatus_NotDelivered() {
        // Order is not delivered yet
        deliveryService.updateDeliveryStatus(order1, "DELIVERED");

        assertEquals("DELIVERED", order1.getStatus());
        verify(deliveryDao, times(1)).save(order1);
    }

    @Test
    void testUpdateDeliveryStatus_AlreadyDelivered() {
        order1.setStatus("DELIVERED");

        deliveryService.updateDeliveryStatus(order1, "DELIVERED");

        // Status should remain DELIVERED and save() should NOT be called
        assertEquals("DELIVERED", order1.getStatus());
        verify(deliveryDao, never()).save(order1);
    }
}
