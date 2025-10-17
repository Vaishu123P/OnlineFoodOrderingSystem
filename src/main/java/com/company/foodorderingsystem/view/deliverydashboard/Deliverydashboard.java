package com.company.foodorderingsystem.view.deliverydashboard;

import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import com.company.foodorderingsystem.service.DeliveryService;
import com.company.foodorderingsystem.view.main.MainView;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.Route;
import io.jmix.core.security.CurrentAuthentication;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.view.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Deliverydashboard view for the Food Ordering System.
 *
 * Displays all orders assigned to the logged-in delivery boy.
 * Provides the ability to mark orders as delivered.
 *
 * Features:
 *  - Loads assigned orders for the current delivery user.
 *  - Shows orders in a DataGrid with columns:
 *      - Order ID
 *      - Customer username
 *      - Customer address
 *      - Food item
 *      - Quantity
 *      - Status
 *      - Created date
 *      - Action button ("Delivered")
 *  - Allows updating order status to "DELIVERED".
 *  - Automatically removes delivered orders from the grid.
 *
 * Dependencies:
 *  - DeliveryService: for fetching assigned orders and updating status.
 *  - CurrentAuthentication: for retrieving the logged-in delivery user.
 */

@Route(value = "delivery-dashboard", layout = MainView.class)
@ViewController("Deliverydashboard")
@ViewDescriptor("DeliveryDashboard.xml")
public class Deliverydashboard extends StandardView {

    private static final Logger log = LoggerFactory.getLogger(Deliverydashboard.class);

    @Autowired
    public DeliveryService deliveryService;

    @Autowired
    public CurrentAuthentication currentAuthentication;

    @ViewComponent
    public CollectionContainer<Order> ordersDc;

    @ViewComponent
    public DataGrid<Order> ordersTable;

    @Subscribe
    public void onBeforeShow(BeforeShowEvent event) {
        User deliveryBoy = (User) currentAuthentication.getUser();
        List<Order> orders = deliveryService.getAssignedOrders(deliveryBoy);
        ordersDc.setItems(orders);

        setupOrdersTable(deliveryBoy);

        log.info("Loaded {} assigned orders for delivery boy: {}", orders.size(), deliveryBoy.getUsername());
    }

    private void setupOrdersTable(User deliveryBoy) {
        ordersTable.removeAllColumns();

        ordersTable.addColumn(order -> order.getId() != null ? order.getId().toString().substring(0, 8) : "-")
                .setHeader("Order ID").setAutoWidth(true);

        ordersTable.addColumn(order -> order.getCustomer() != null ? order.getCustomer().getUsername() : "-")
                .setHeader("Customer").setAutoWidth(true);

        ordersTable.addColumn(order -> order.getCustomer() != null ? order.getCustomer().getAddress() : "-")
                .setHeader("Address").setAutoWidth(true);

        ordersTable.addColumn(order -> order.getFoodItem() != null ? order.getFoodItem().getName() : "-")
                .setHeader("Food Item").setAutoWidth(true);

        ordersTable.addColumn(Order::getQuantity).setHeader("Quantity").setAutoWidth(true);

        ordersTable.addColumn(Order::getStatus).setHeader("Status").setAutoWidth(true);

        ordersTable.addColumn(order -> order.getCreatedDate() != null
                        ? order.getCreatedDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                        : "-")
                .setHeader("Created Date").setAutoWidth(true);

        // "Mark as Delivered" button
        ordersTable.addColumn(new ComponentRenderer<>(order -> {
            Button deliveredBtn = new Button("Delivered");
            deliveredBtn.setEnabled(!"DELIVERED".equals(order.getStatus()));

            deliveredBtn.addClickListener(e -> {
                deliveryService.updateDeliveryStatus(order, "DELIVERED");
                // Remove delivered order from grid
                ordersDc.getMutableItems().remove(order);
                log.info("Order {} marked as DELIVERED by {}", order.getId(), deliveryBoy.getUsername());
            });

            return deliveredBtn;
        })).setHeader("Action").setAutoWidth(true);
    }
}
