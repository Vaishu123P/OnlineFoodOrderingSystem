package com.company.foodorderingsystem.dao;

import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import io.jmix.core.DataManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DeliveryDao {

    @Autowired
    private DataManager dataManager;

    /**
     * Get all orders assigned to a delivery staff (only orders not yet delivered)
     */
    public List<Order> findAssignedOrders(User deliveryUser) {
        return dataManager.load(Order.class)
                .query("select o from FsoOrder o " +
                        "where o.deliveryBoy = :user " +
                        "order by o.createdDate desc")
                .parameter("user", deliveryUser)
                .list();
    }

    /**
     * Save or update order
     */
    public Order save(Order order) {
        return dataManager.save(order);
    }
}
