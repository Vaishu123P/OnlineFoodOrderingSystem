package com.company.foodorderingsystem.service;

import com.company.foodorderingsystem.dao.OrderDao;
import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import io.jmix.core.DataManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for OrderService class.
 * Uses Mockito to mock dependencies (OrderDao, CartService, DataManager).
 * Verifies business logic for placing orders, fetching customer orders,
 * retrieving all orders, and updating order status.
 */
class OrderServiceTest {

    @Mock
    private OrderDao orderDao;  // Mocked DAO for database operations

    @Mock
    private CartService cartService;  // Mocked service for cart operations

    @Mock
    private DataManager dataManager;  // Mocked JMix DataManager for creating entities

    @InjectMocks
    private OrderService orderService;  // Service under test

    private User user;
    private FoodItem foodItem;
    private Cart cart;
    private Order order;

    /**
     * Sets up test data and mocks before each test.
     */
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Initialize sample user
        user = new User();
        user.setUsername("vaishnavi");

        // Initialize sample food item
        foodItem = new FoodItem();
        foodItem.setName("Pizza");

        // Initialize sample cart
        cart = new Cart();
        cart.setCustomer(user);
        cart.setFoodItem(foodItem);
        cart.setQuantity(2);

        // Initialize sample order
        order = new Order();
        order.setCustomer(user);
        order.setFoodItem(foodItem);
        order.setQuantity(2);
        order.setStatus("NEW");
        order.setCreatedDate(LocalDateTime.now());
    }

    /**
     * Tests placing an order.
     * Verifies that:
     * - A new order is created from the cart
     * - Order is saved using OrderDao
     * - Cart item is removed after placing the order
     */
    @Test
    void testPlaceOrder() {
        when(dataManager.create(Order.class)).thenReturn(order);
        when(orderDao.save(any(Order.class))).thenReturn(order);
        doNothing().when(cartService).removeFromCart(cart);

        Order result = orderService.placeOrder(user, cart);

        // Assertions
        assertNotNull(result);
        assertEquals(user, result.getCustomer());
        assertEquals(foodItem, result.getFoodItem());
        assertEquals(cart.getQuantity(), result.getQuantity());
        assertEquals("NEW", result.getStatus());

        // Verify interactions with mocks
        verify(dataManager, times(1)).create(Order.class);
        verify(orderDao, times(1)).save(order);
        verify(cartService, times(1)).removeFromCart(cart);
    }

    /**
     * Tests retrieving orders for a specific customer.
     * Verifies that the service correctly calls OrderDao
     * and returns the expected list of orders.
     */
    @Test
    void testGetCustomerOrders() {
        when(orderDao.findByCustomer(user)).thenReturn(List.of(order));

        List<Order> orders = orderService.getCustomerOrders(user);

        assertEquals(1, orders.size());
        assertEquals(order, orders.get(0));
        verify(orderDao, times(1)).findByCustomer(user);
    }

    /**
     * Tests retrieving all orders in the system.
     * Verifies that the service calls OrderDao and
     * returns the expected list of orders.
     */
    @Test
    void testGetAllOrders() {
        when(orderDao.findAll()).thenReturn(List.of(order));

        List<Order> orders = orderService.getAllOrders();

        assertEquals(1, orders.size());
        assertEquals(order, orders.get(0));
        verify(orderDao, times(1)).findAll();
    }

    /**
     * Tests updating the status of an order.
     * Verifies that:
     * - The order's status is updated
     * - OrderDao.save() is called to persist changes
     */
    @Test
    void testUpdateOrderStatus() {
        when(orderDao.save(order)).thenReturn(order);

        orderService.updateOrderStatus(order, "COMPLETED");

        assertEquals("COMPLETED", order.getStatus());
        verify(orderDao, times(1)).save(order);
    }
}
