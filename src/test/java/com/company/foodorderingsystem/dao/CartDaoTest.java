package com.company.foodorderingsystem.dao;

import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.entity.User;
import io.jmix.core.DataManager;
import io.jmix.core.FluentLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CartDaoTest {

    @Mock
    private DataManager dataManager;

    @InjectMocks
    private CartDao cartDao;

    private User user;
    private FoodItem foodItem;
    private Cart cart;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setUsername("vaishnavi");

        foodItem = new FoodItem();
        foodItem.setName("Pizza");

        cart = new Cart();
        cart.setId(UUID.randomUUID());
        cart.setCustomer(user);
        cart.setFoodItem(foodItem);
        cart.setQuantity(1);
    }

    @Test
    void testSaveCart() {
        when(dataManager.save(cart)).thenReturn(cart);

        Cart saved = cartDao.save(cart);

        assertEquals(cart, saved);
        verify(dataManager, times(1)).save(cart);
    }

    @Test
    void testDeleteCart() {
        doNothing().when(dataManager).remove(cart);

        cartDao.delete(cart);

        verify(dataManager, times(1)).remove(cart);
    }
}
