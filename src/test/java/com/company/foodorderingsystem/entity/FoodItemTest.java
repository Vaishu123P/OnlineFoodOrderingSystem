package com.company.foodorderingsystem.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class FoodItemTest {

    private FoodItem foodItem;

    @BeforeEach
    void setUp() {
        foodItem = new FoodItem();
    }

    @Test
    void testSetAndGetId() {
        UUID id = UUID.randomUUID();
        foodItem.setId(id);
        assertEquals(id, foodItem.getId());
    }

    @Test
    void testSetAndGetName() {
        foodItem.setName("Margherita Pizza");
        assertEquals("Margherita Pizza", foodItem.getName());
    }

    @Test
    void testSetAndGetDescription() {
        foodItem.setDescription("Classic pizza with mozzarella and basil");
        assertEquals("Classic pizza with mozzarella and basil", foodItem.getDescription());
    }

    @Test
    void testSetAndGetCategory() {
        foodItem.setCategory("Pizza");
        assertEquals("Pizza", foodItem.getCategory());
    }

    @Test
    void testSetAndGetPrice() {
        BigDecimal price = new BigDecimal("299.99");
        foodItem.setPrice(price);
        assertEquals(price, foodItem.getPrice());
    }

    @Test
    void testSetAndGetAvailability() {
        foodItem.setAvailability("AVAILABLE");
        assertEquals("AVAILABLE", foodItem.getAvailability());
    }

    @Test
    void testToString() {
        foodItem.setName("Burger");
        foodItem.setPrice(new BigDecimal("149.50"));
        assertEquals("Burger - ₹149.50", foodItem.toString());
    }

    @Test
    void testCompleteEntityIntegrity() {
        UUID id = UUID.randomUUID();
        BigDecimal price = new BigDecimal("199.00");

        foodItem.setId(id);
        foodItem.setName("Veg Sandwich");
        foodItem.setDescription("Grilled veg sandwich with cheese");
        foodItem.setCategory("Snacks");
        foodItem.setPrice(price);
        foodItem.setAvailability("AVAILABLE");

        assertAll(
                () -> assertEquals(id, foodItem.getId()),
                () -> assertEquals("Veg Sandwich", foodItem.getName()),
                () -> assertEquals("Grilled veg sandwich with cheese", foodItem.getDescription()),
                () -> assertEquals("Snacks", foodItem.getCategory()),
                () -> assertEquals(price, foodItem.getPrice()),
                () -> assertEquals("AVAILABLE", foodItem.getAvailability())
        );
    }
}
