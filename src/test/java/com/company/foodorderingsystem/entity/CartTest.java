package com.company.foodorderingsystem.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CartTest {

    private Cart cart;
    private FoodItem foodItem;
    private User customer;

    @BeforeEach
    void setUp() {
        cart = new Cart();
        foodItem = new FoodItem();
        customer = new User();
    }

    @Test
    void testSetAndGetId() {
        UUID id = UUID.randomUUID();
        cart.setId(id);
        assertEquals(id, cart.getId());
    }

    @Test
    void testSetAndGetFoodItem() {
        cart.setFoodItem(foodItem);
        assertEquals(foodItem, cart.getFoodItem());
    }

    @Test
    void testSetAndGetQuantity() {
        cart.setQuantity(5);
        assertEquals(5, cart.getQuantity());
    }

    @Test
    void testSetAndGetCustomer() {
        cart.setCustomer(customer);
        assertEquals(customer, cart.getCustomer());
    }

    @Test
    void testCartEntityIntegrity() {
        UUID id = UUID.randomUUID();
        cart.setId(id);
        cart.setFoodItem(foodItem);
        cart.setCustomer(customer);
        cart.setQuantity(2);

        assertAll(
                () -> assertEquals(id, cart.getId()),
                () -> assertEquals(foodItem, cart.getFoodItem()),
                () -> assertEquals(customer, cart.getCustomer()),
                () -> assertEquals(2, cart.getQuantity())
        );
    }
}
