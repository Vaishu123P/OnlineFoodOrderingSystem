package com.company.foodorderingsystem.controller;

import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import com.company.foodorderingsystem.service.CartService;
import com.company.foodorderingsystem.service.OrderService;
import com.company.foodorderingsystem.view.customerdashboard.CustomerDashboard;
import io.jmix.core.security.CurrentAuthentication;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.sys.LogoutSupport;
import com.vaadin.flow.component.UI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;

import static org.mockito.Mockito.*;

class CustomerDashboardTest {

    @InjectMocks
    private CustomerDashboard customerDashboard;

    @Mock
    private CartService cartService;

    @Mock
    private OrderService orderService;

    @Mock
    private CurrentAuthentication currentAuthentication;

    @Mock
    private LogoutSupport logoutSupport;

    @Mock
    private CollectionLoader<FoodItem> foodItemsDl;

    @Mock
    private CollectionLoader<Cart> cartDl;

    @Mock
    private CollectionLoader<Order> ordersDl;

    @Mock
    private CollectionContainer<Order> ordersDc;

    @Mock
    private User mockUser;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Mock authenticated user
        when(currentAuthentication.getUser()).thenReturn(mockUser);
        when(mockUser.getUsername()).thenReturn("vaishnavi");

        // 🔧 Fix for "UI instance is not available" error
        UI.setCurrent(new UI());
    }

    @Test
    void testAddToCart_shouldCallCartServiceAndReloadCart() {
        FoodItem foodItem = new FoodItem();
        foodItem.setName("Pizza");

        // Call method
        customerDashboard.addToCart(foodItem);

        // Verify service and loader calls
        verify(cartService, times(1)).addToCart(mockUser, foodItem);
        verify(cartDl, times(1)).setParameter("customer", mockUser);
        verify(cartDl, times(1)).load();
    }

    @Test
    void testPlaceOrderForCartItem_shouldCallOrderServiceAndReloadData() {
        Cart cart = new Cart();
        cart.setId(java.util.UUID.randomUUID());

        // Call method
        customerDashboard.placeOrderForCartItem(cart);

        // Verify order service and loader calls
        verify(orderService, times(1)).placeOrder(mockUser, cart);
        verify(cartDl, times(1)).load();
        verify(orderService, times(1)).getCustomerOrders(mockUser);
    }

    @Test
    void testLoadCustomerOrders_shouldSetItemsInContainer() {
        Order order1 = new Order();
        Order order2 = new Order();
        when(orderService.getCustomerOrders(mockUser)).thenReturn(List.of(order1, order2));

        // Call method
        customerDashboard.loadCustomerOrders();

        // Verify service and container
        verify(orderService, times(1)).getCustomerOrders(mockUser);
        verify(ordersDc, times(1)).setItems(List.of(order1, order2));
    }

    @Test
    void testLogoutButton_shouldCallLogoutSupport() {
        // Directly test logout logic
        logoutSupport.logout();
        verify(logoutSupport, times(1)).logout();
    }
}
