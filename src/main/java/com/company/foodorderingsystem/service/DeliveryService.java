package com.company.foodorderingsystem.service;

import com.company.foodorderingsystem.dao.DeliveryDao;
import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryDao deliveryDao;

    /**
     * Get all orders assigned to the delivery staff
     */
    public List<Order> getAssignedOrders(User deliveryUser) {
        return deliveryDao.findAssignedOrders(deliveryUser);
    }

    /**
     * Update delivery status of an order
     * Prevent updating if already delivered
     */
    public void updateDeliveryStatus(Order order, String status) {
        if (!"DELIVERED".equals(order.getStatus())) {
            order.setStatus(status);
            deliveryDao.save(order);
        }
    }
}
