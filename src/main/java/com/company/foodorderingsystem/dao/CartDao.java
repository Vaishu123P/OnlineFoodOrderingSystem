package com.company.foodorderingsystem.dao;

import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.entity.User;
import io.jmix.core.DataManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.Optional;
/**
 * CartDao is a Data Access Object (DAO) responsible for performing database operations
 * related to the {@link Cart} entity.
 *
 * <p>It provides methods to:
 * <ul>
 *   <li>Find a cart item for a specific user and food item</li>
 *   <li>Save a new or existing cart item</li>
 *   <li>Delete a cart item</li>
 * </ul>
 */
@Repository
public class CartDao {

    @Autowired
    private DataManager dataManager;

    public Optional<Cart> findCartItem(User user, FoodItem foodItem) {
        return dataManager.load(Cart.class)
                .query("select c from Cart c where c.customer = :user and c.foodItem = :foodItem")
                .parameter("user", user)
                .parameter("foodItem", foodItem)
                .optional();
    }

    public Cart save(Cart cart) {
        return dataManager.save(cart);
    }

    public void delete(Cart cart) {
        dataManager.remove(cart);
    }


}
