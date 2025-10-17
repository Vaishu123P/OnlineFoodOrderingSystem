package com.company.foodorderingsystem.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

/**
 * Represents a food item available in the system.
 * Stores details like name, description, category, price, and availability.
 */
@JmixEntity
@Table(name = "FOOD_ITEM")
@Entity(name = "FoodItem")
public class FoodItem {

    /** Unique identifier for the food item */
    @JmixGeneratedValue
    @Id
    @Column(name = "ID", nullable = false)
    private UUID id;

    /** Name of the food item */
    @Column(name = "NAME", nullable = false)
    private String name;

    /** Description of the food item */
    @Column(name = "DESCRIPTION")
    private String description;

    /** Category of the food item (e.g., Pizza, Beverage) */
    @Column(name = "CATEGORY")
    private String category;

    /** Price of the food item */
    @Column(name = "PRICE", nullable = false)
    private BigDecimal price;

    /** Availability status (e.g., AVAILABLE, UNAVAILABLE) */
    @Column(name = "AVAILABILITY", nullable = false)
    private String availability;

    // -------- Getters & Setters --------
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }

    @Override
    public String toString() {
        return name + " - ₹" + price;
    }
}
