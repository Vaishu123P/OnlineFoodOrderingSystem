package com.company.foodorderingsystem.service;

import com.company.foodorderingsystem.dao.OrderDao;
import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import io.jmix.core.DataManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
/**
 * Service class for managing orders in the Food Ordering System.
 * <p>
 * This service provides functionalities to:
 * <ul>
 *     <li>Place a new order for a user based on their cart.</li>
 *     <li>Retrieve orders for a specific customer.</li>
 *     <li>Retrieve all orders.</li>
 *     <li>Update the status of an order.</li>
 * </ul>
 * <p>
 * Dependencies:
 * <ul>
 *
 */
@Service
public class OrderService {

    @Autowired
    private OrderDao orderDao;

    @Autowired
    private CartService cartService;

    @Autowired
    private DataManager dataManager;

    public Order placeOrder(User user, Cart cart) {
        // Use DataManager to create entity with generated ID
        Order order = dataManager.create(Order.class);

        order.setCustomer(user);
        order.setFoodItem(cart.getFoodItem());
        order.setQuantity(cart.getQuantity());
        order.setStatus("NEW");
        order.setCreatedDate(LocalDateTime.now());

        // Save order
        orderDao.save(order);

        // Remove from cart
        cartService.removeFromCart(cart);

        return order;
    }

    public List<Order> getCustomerOrders(User user) {
        return orderDao.findByCustomer(user);
    }

    public List<Order> getAllOrders() {
        return orderDao.findAll();
    }

    public void updateOrderStatus(Order order, String status) {
        order.setStatus(status);
        orderDao.save(order);
    }
}
