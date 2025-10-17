package com.company.foodorderingsystem.service;

import com.company.foodorderingsystem.dao.CartDao;
import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.entity.User;
import com.company.foodorderingsystem.exception.CartOperationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CartService {

    @Autowired
    private CartDao cartDao;

    /**
     * Add a food item to the user's cart.
     * If the item already exists, increase the quantity by 1.
     */
    public Cart addToCart(User user, FoodItem foodItem) {
        Cart existing = cartDao.findCartItem(user, foodItem).orElse(null);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + 1);
            return cartDao.save(existing);
        } else {
            Cart cart = new Cart();
            cart.setId(UUID.randomUUID());
            cart.setCustomer(user);
            cart.setFoodItem(foodItem);
            cart.setQuantity(1);
            return cartDao.save(cart);
        }
    }

    /**
     * Update the quantity of a cart item.
     * Throws exception if new quantity is less than 1.
     */
    public Cart updateQuantity(Cart cart, int delta) {
        int newQuantity = cart.getQuantity() + delta;

        if (newQuantity < 1) {
            throw new CartOperationException(
                    "Food item quantity cannot be less than 1. " +
                            "If you want to remove the item from the cart, use removeFromCart()."
            );
        }

        cart.setQuantity(newQuantity);
        return cartDao.save(cart);
    }

    /**
     * Remove a cart item from the user's cart.
     */
    public void removeFromCart(Cart cart) {
        cartDao.delete(cart);
    }


}
