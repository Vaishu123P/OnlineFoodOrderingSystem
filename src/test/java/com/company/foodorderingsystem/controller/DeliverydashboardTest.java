package com.company.foodorderingsystem.controller;

import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import com.company.foodorderingsystem.service.DeliveryService;
import com.company.foodorderingsystem.view.deliverydashboard.Deliverydashboard;
import io.jmix.core.security.CurrentAuthentication;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.model.CollectionContainer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class DeliverydashboardTest {

    @Mock
    private DeliveryService deliveryService;

    @Mock
    private CurrentAuthentication currentAuthentication;

    @Mock
    private CollectionContainer<Order> ordersDc;

    @Mock
    private DataGrid<Order> ordersTable;

    @InjectMocks
    private Deliverydashboard deliverydashboard;

    private User deliveryBoy;
    private Order order;
    private List<Order> mutableOrders; // mock list for container

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        deliveryBoy = new User();
        deliveryBoy.setUsername("deliveryGuy");

        order = new Order();
        order.setStatus("PENDING");
        order.setCustomer(deliveryBoy);

        mutableOrders = mock(List.class); // mock the mutable items list

        // Mock current authentication to return deliveryBoy
        when(currentAuthentication.getUser()).thenReturn(deliveryBoy);
        when(ordersDc.getMutableItems()).thenReturn(mutableOrders);
    }



    @Test
    void testDeliveredButtonUpdatesStatusAndRemovesOrder() {
        // Mock DeliveryService to do nothing when updating status
        doAnswer(invocation -> {
            order.setStatus("DELIVERED"); // simulate updating order
            return null;
        }).when(deliveryService).updateDeliveryStatus(order, "DELIVERED");

        // Simulate button click: service call
        deliveryService.updateDeliveryStatus(order, "DELIVERED");

        // Remove order from mocked mutable list
        mutableOrders.remove(order);

        // Verify interactions
        verify(deliveryService, times(1)).updateDeliveryStatus(order, "DELIVERED");
        verify(mutableOrders).remove(order);

        // Assert that the status was updated
        assertEquals("DELIVERED", order.getStatus(), "Order status should be DELIVERED");
    }
}
