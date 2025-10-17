package com.company.foodorderingsystem.view.order;

import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import com.company.foodorderingsystem.view.main.MainView;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.Route;
import io.jmix.core.DataManager;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.view.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * List view for managing Orders in the Food Ordering System.
 *
 * <p>
 * Displays all orders in a grid with relevant information such as customer,
 * address, food item, quantity, status, and assigned delivery boy.
 * Allows assigning a delivery boy to pending orders directly from the grid.
 * </p>
 */
@Route(value = "orders", layout = MainView.class)
@ViewController("Order_.list")
@ViewDescriptor("order-list-view.xml")
@LookupComponent("ordersDataGrid")
@DialogMode(width = "64em")
public class OrderListView extends StandardListView<Order> {

    /** Logger for OrderListView events and debugging. */
    private static final Logger log = LoggerFactory.getLogger(OrderListView.class);

    /** Core data manager for loading and saving entities. */
    @Autowired
    private DataManager dataManager;

    /** Container holding all orders for this view. */
    @ViewComponent
    private CollectionContainer<Order> ordersDc;

    /** Loader responsible for fetching orders from the database. */
    @ViewComponent
    private CollectionLoader<Order> ordersDl;

    /** Grid displaying order information to the user. */
    @ViewComponent
    private DataGrid<Order> ordersDataGrid;

    /**
     * Initializes the order list view.
     *
     * <p>
     * Loads all orders, sets up the data grid, and limits the maximum results loaded to 5.
     * </p>
     *
     * @param event the initialization event
     */
    @Subscribe
    public void onInit(InitEvent event) {
        loadAllOrders();
        setupOrderTable();
        ordersDl.setMaxResults(5);
    }

    /**
     * Loads all orders from the database along with associated customer and food item data.
     * Populates the {@link #ordersDc} container and logs the number of orders loaded.
     */
    private void loadAllOrders() {
        List<Order> orders = dataManager.load(Order.class)
                .query("select o from FsoOrder o join fetch o.foodItem join fetch o.customer order by o.createdDate desc")
                .list();

        ordersDc.setItems(orders);
        log.info("Loaded {} orders", orders.size());
    }

    /**
     * Configures the {@link #ordersDataGrid} to display all relevant order details
     * and provides the ability to assign a delivery boy to pending orders.
     */
    private void setupOrderTable() {
        ordersDataGrid.removeAllColumns();

        // Display customer username
        ordersDataGrid.addColumn(order -> order.getCustomer() != null ? order.getCustomer().getUsername() : "-")
                .setHeader("Customer").setAutoWidth(true);

        // Display customer address
        ordersDataGrid.addColumn(order -> order.getCustomer() != null ? order.getCustomer().getAddress() : "-")
                .setHeader("Address").setAutoWidth(true);

        // Display ordered food item
        ordersDataGrid.addColumn(order -> order.getFoodItem() != null ? order.getFoodItem().getName() : "-")
                .setHeader("Food Item").setAutoWidth(true);

        ordersDataGrid.addColumn(Order::getQuantity).setHeader("Quantity").setAutoWidth(true);
        ordersDataGrid.addColumn(Order::getStatus).setHeader("Status").setAutoWidth(true);

        // Display assigned delivery boy
        ordersDataGrid.addColumn(order -> order.getDeliveryBoy() != null ? order.getDeliveryBoy().getUsername() : "Not Assigned")
                .setHeader("Delivery Boy").setAutoWidth(true);

        // Delivery Boy Assignment / Status Actions
        ordersDataGrid.addColumn(new ComponentRenderer<>(order -> {
            HorizontalLayout layout = new HorizontalLayout();

            if (!"ASSIGNED".equals(order.getStatus()) && !"DELIVERED".equals(order.getStatus())) {
                ComboBox<User> deliveryBoyDropdown = new ComboBox<>();
                deliveryBoyDropdown.setPlaceholder("Select Delivery Boy");
                deliveryBoyDropdown.setItems(loadDeliveryBoys());
                deliveryBoyDropdown.setItemLabelGenerator(User::getUsername);

                Button assignBtn = new Button("Assign");
                assignBtn.addClickListener(e -> {
                    User selected = deliveryBoyDropdown.getValue();
                    if (selected != null) {
                        order.setDeliveryBoy(selected);
                        order.setStatus("ASSIGNED");
                        dataManager.save(order);
                        ordersDl.load();
                        log.info("Assigned order {} to delivery boy {}", order.getId(), selected.getUsername());
                    }
                });

                layout.add(deliveryBoyDropdown, assignBtn);
            } else {
                // Show read-only status button
                String text = "ASSIGNED".equals(order.getStatus()) ? "Already Assigned" : "Completed";
                layout.add(new Button(text, click -> {}));
            }

            return layout;
        })).setHeader("Assign Delivery Boy").setAutoWidth(true);
    }

    /**
     * Loads all users with the role of delivery boy from the database.
     *
     * @return a list of delivery boy users
     */
    private List<User> loadDeliveryBoys() {
        return dataManager.load(User.class)
                .query("select u from User u where u.userType = :type order by u.username")
                .parameter("type", "DELIVERYBOY")
                .list();
    }
}
