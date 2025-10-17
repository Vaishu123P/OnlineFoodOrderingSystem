package com.company.foodorderingsystem.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@JmixEntity
@Entity(name = "FsoOrder")
@Table(name = "ORDERS")
public class Order {

    /** Unique identifier for the order */
    @JmixGeneratedValue
    @Id
    @Column(name = "ID", nullable = false)
    private UUID id;

    /** Customer who placed the order */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID")
    private User customer;

    /** Food item ordered */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "FOOD_ITEM_ID")
    private FoodItem foodItem;

    /** Delivery boy assigned to the order */
    @ManyToOne
    @JoinColumn(name = "DELIVERY_BOY_ID")
    private User deliveryBoy;

    /** Quantity of the food item ordered */
    @Column(name = "QUANTITY")
    private Integer quantity;

    /** Current status of the order (e.g., PENDING, DELIVERED) */
    @Column(name = "STATUS")
    private String status;

    /** Timestamp when the order was created */
    @Column(name = "CREATED_DATE")
    private LocalDateTime createdDate;

    // --- Getters & Setters ---
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }

    public FoodItem getFoodItem() { return foodItem; }
    public void setFoodItem(FoodItem foodItem) { this.foodItem = foodItem; }

    public User getDeliveryBoy() { return deliveryBoy; }
    public void setDeliveryBoy(User deliveryBoy) { this.deliveryBoy = deliveryBoy; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}
