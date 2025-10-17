package com.company.foodorderingsystem.service;

import com.company.foodorderingsystem.dao.CartDao;
import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.entity.User;
import com.company.foodorderingsystem.exception.CartOperationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for CartService using Mockito to mock CartDao.
 * Tests adding, updating, removing, and retrieving cart items for a customer.
 */
class CartServiceTest {

    @Mock
    private CartDao cartDao; // Mocked DAO for database operations

    @InjectMocks
    private CartService cartService; // Service under test

    private User customer;
    private FoodItem foodItem;
    private Cart cart;

    /**
     * Initializes mocks and sample test data before each test.
     */
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        customer = new User();
        customer.setUsername("vaishnavi");

        foodItem = new FoodItem();
        foodItem.setName("Pizza");

        cart = new Cart();
        cart.setId(UUID.randomUUID());
        cart.setCustomer(customer);
        cart.setFoodItem(foodItem);
        cart.setQuantity(1);
    }

    // ---------------- addToCart tests ----------------

    /** Tests adding a new item to the cart. */
    @Test
    void testAddToCart_NewItem() {
        when(cartDao.findCartItem(customer, foodItem)).thenReturn(Optional.empty());
        when(cartDao.save(any(Cart.class))).thenReturn(cart);

        Cart result = cartService.addToCart(customer, foodItem);

        assertNotNull(result);
        assertEquals(1, result.getQuantity());
        verify(cartDao, times(1)).save(any(Cart.class));
    }

    /** Tests adding an existing item to the cart increments quantity. */
    @Test
    void testAddToCart_ExistingItem() {
        when(cartDao.findCartItem(customer, foodItem)).thenReturn(Optional.of(cart));
        when(cartDao.save(cart)).thenReturn(cart);

        Cart result = cartService.addToCart(customer, foodItem);

        assertNotNull(result);
        assertEquals(2, result.getQuantity()); // quantity incremented
        verify(cartDao, times(1)).save(cart);
    }

    // ---------------- updateQuantity tests ----------------

    /** Tests increasing quantity of an existing cart item. */
    @Test
    void testUpdateQuantity_Increase() {
        when(cartDao.save(cart)).thenReturn(cart);

        Cart result = cartService.updateQuantity(cart, 2);

        assertEquals(3, result.getQuantity());
        verify(cartDao, times(1)).save(cart);
    }

    /** Tests that decreasing quantity below 1 throws an exception. */
    @Test
    void testUpdateQuantity_DecreaseBelowOne() {
        CartOperationException exception = assertThrows(CartOperationException.class, () -> {
            cartService.updateQuantity(cart, -2);
        });

        assertTrue(exception.getMessage().contains("Food item quantity cannot be less than 1"));
        verify(cartDao, never()).save(cart);
    }

    // ---------------- removeFromCart tests ----------------

    /** Tests removing an item from the cart. */
    @Test
    void testRemoveFromCart() {
        doNothing().when(cartDao).delete(cart);

        cartService.removeFromCart(cart);

        verify(cartDao, times(1)).delete(cart);
    }


}
