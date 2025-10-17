package com.company.foodorderingsystem.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import java.util.UUID;

/**
 * Represents an item in a customer's shopping cart.
 * Links a customer (User) to a specific FoodItem with a quantity.
 */
@JmixEntity
@Table(name = "CART")
@Entity
public class Cart {

    /** Unique identifier for the cart item */
    @JmixGeneratedValue
    @Id
    @Column(name = "ID", nullable = false)
    private UUID id;

    /** Food item in the cart (Many-to-One) */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "FOOD_ITEM_ID")
    private FoodItem foodItem;

    /** Quantity of the food item */
    @Column(name = "QUANTITY")
    private Integer quantity;

    /** Customer who owns this cart item (Many-to-One) */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CUSTOMER_ID")
    private User customer;

    // --- Getters & Setters ---
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public FoodItem getFoodItem() { return foodItem; }
    public void setFoodItem(FoodItem foodItem) { this.foodItem = foodItem; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }
}
