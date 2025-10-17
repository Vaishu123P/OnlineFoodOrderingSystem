package com.company.foodorderingsystem.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    private Order order;
    private User customer;
    private User deliveryBoy;
    private FoodItem foodItem;

    @BeforeEach
    void setUp() {
        order = new Order();
        customer = new User();
        deliveryBoy = new User();
        foodItem = new FoodItem();
    }

    @Test
    void testSetAndGetId() {
        UUID id = UUID.randomUUID();
        order.setId(id);
        assertEquals(id, order.getId());
    }

    @Test
    void testSetAndGetCustomer() {
        order.setCustomer(customer);
        assertEquals(customer, order.getCustomer());
    }

    @Test
    void testSetAndGetDeliveryBoy() {
        order.setDeliveryBoy(deliveryBoy);
        assertEquals(deliveryBoy, order.getDeliveryBoy());
    }

    @Test
    void testSetAndGetFoodItem() {
        order.setFoodItem(foodItem);
        assertEquals(foodItem, order.getFoodItem());
    }

    @Test
    void testSetAndGetQuantity() {
        order.setQuantity(3);
        assertEquals(3, order.getQuantity());
    }

    @Test
    void testSetAndGetStatus() {
        order.setStatus("PENDING");
        assertEquals("PENDING", order.getStatus());
    }

    @Test
    void testSetAndGetCreatedDate() {
        LocalDateTime now = LocalDateTime.now();
        order.setCreatedDate(now);
        assertEquals(now, order.getCreatedDate());
    }

    @Test
    void testCompleteEntityIntegrity() {
        UUID id = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();

        order.setId(id);
        order.setCustomer(customer);
        order.setDeliveryBoy(deliveryBoy);
        order.setFoodItem(foodItem);
        order.setQuantity(2);
        order.setStatus("DELIVERED");
        order.setCreatedDate(now);

        assertAll(
                () -> assertEquals(id, order.getId()),
                () -> assertEquals(customer, order.getCustomer()),
                () -> assertEquals(deliveryBoy, order.getDeliveryBoy()),
                () -> assertEquals(foodItem, order.getFoodItem()),
                () -> assertEquals(2, order.getQuantity()),
                () -> assertEquals("DELIVERED", order.getStatus()),
                () -> assertEquals(now, order.getCreatedDate())
        );
    }
}
