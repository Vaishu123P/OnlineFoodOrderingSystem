package com.company.foodorderingsystem.view.customerdashboard;

import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import com.company.foodorderingsystem.service.CartService;
import com.company.foodorderingsystem.service.OrderService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.Route;
import io.jmix.core.security.CurrentAuthentication;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.sys.LogoutSupport;
import io.jmix.flowui.view.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.format.DateTimeFormatter;
import java.util.List;
/**
 * CustomerDashboard view for the Food Ordering System.
 *
 * Provides a dashboard for logged-in customers to:
 *  - Browse available food items.
 *  - Add items to their cart.
 *  - View and manage cart items (adjust quantity, remove, place orders).
 *  - View past orders.
 *  - Logout from the application.
 *
 * Sections:
 *  - FoodItems: displays all available food items with "Add to Cart" actions.
 *  - Cart: displays the customer's current cart with quantity controls, remove and place order options.
 *  - Orders: displays all orders placed by the customer with status and creation date.
 *
 * Dependencies:
 *  - CartService: manages cart operations.
 *  - OrderService: manages order operations.
 *  - CurrentAuthentication: provides access to logged-in user.
 *  - LogoutSupport: handles logout functionality.
 */

@Route("customer-dashboard")
@ViewController("customer-dashboard")
@ViewDescriptor("customerdashboard.xml")
public class CustomerDashboard extends StandardView {

    private static final Logger log = LoggerFactory.getLogger(CustomerDashboard.class);

    @Autowired
    private CartService cartService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private CurrentAuthentication currentAuthentication;
    @Autowired
    private LogoutSupport logoutSupport;

    @ViewComponent
    private DataGrid<FoodItem> foodItemsTable;
    @ViewComponent
    private DataGrid<Cart> cartTable;
    @ViewComponent
    private DataGrid<Order> ordersTable;

    @ViewComponent
    private CollectionLoader<FoodItem> foodItemsDl;
    @ViewComponent
    private CollectionLoader<Cart> cartDl;
    @ViewComponent
    private CollectionLoader<Order> ordersDl;

    @ViewComponent
    private CollectionContainer<FoodItem> foodItemsDc;
    @ViewComponent
    private CollectionContainer<Cart> cartDc;
    @ViewComponent
    private CollectionContainer<Order> ordersDc;

    @ViewComponent
    private Button foodItemsBtn;
    @ViewComponent
    private Button cartBtn;
    @ViewComponent
    private Button ordersBtn;
    @ViewComponent
    private Button logoutBtn;

    @Subscribe
    public void onInit(InitEvent event) {
        log.info("Initializing Customer Dashboard view...");

        loadAllData();
        setupFoodItemsTable();
        setupCartTable();
        setupOrdersTable();

        showSection("food");

        foodItemsBtn.addClickListener(e -> showSection("food"));
        cartBtn.addClickListener(e -> showSection("cart"));
        ordersBtn.addClickListener(e -> showSection("orders"));

        logoutBtn.addClickListener(e -> {
            log.info("User {} clicked logout", currentAuthentication.getUser().getUsername());
            logoutSupport.logout();
        });
    }

    private void loadAllData() {
        log.info("Loading food items, cart, and orders for customer {}", currentAuthentication.getUser().getUsername());
        foodItemsDl.load();
        cartDl.setParameter("customer", currentAuthentication.getUser());
        cartDl.load();
        loadCustomerOrders();
    }

    private void showSection(String section) {
        log.info("Switching dashboard section to '{}'", section);
        foodItemsTable.setVisible("food".equals(section));
        cartTable.setVisible("cart".equals(section));
        ordersTable.setVisible("orders".equals(section));

        foodItemsBtn.getElement().getThemeList().remove("primary");
        cartBtn.getElement().getThemeList().remove("primary");
        ordersBtn.getElement().getThemeList().remove("primary");

        switch (section) {
            case "food" -> foodItemsBtn.getElement().getThemeList().add("primary");
            case "cart" -> cartBtn.getElement().getThemeList().add("primary");
            case "orders" -> ordersBtn.getElement().getThemeList().add("primary");
        }
    }

    private void setupFoodItemsTable() {
        foodItemsTable.addColumn(new ComponentRenderer<>(foodItem -> {
            Button addBtn = new Button("Add to Cart");
            addBtn.addClickListener(e -> addToCart(foodItem));
            return addBtn;
        })).setHeader("Action");
    }

    private void setupCartTable() {
        cartTable.removeAllColumns();

        cartTable.addColumn(cart -> cart.getFoodItem() != null ? cart.getFoodItem().getName() : "-")
                .setHeader("Food Item").setAutoWidth(true);
        cartTable.addColumn(cart -> cart.getFoodItem() != null ? cart.getFoodItem().getPrice() : 0)
                .setHeader("Price").setAutoWidth(true);

        cartTable.addColumn(new ComponentRenderer<>(cart -> {
            HorizontalLayout layout = new HorizontalLayout();
            Button minus = new Button("-");
            Span qtyLabel = new Span(String.valueOf(cart.getQuantity() != null ? cart.getQuantity() : 0));
            Button plus = new Button("+");
            Button remove = new Button("Remove");
            Button placeOrder = new Button("Place Order");

            minus.addClickListener(e -> {
                if (cart.getQuantity() > 1) {
                    cartService.updateQuantity(cart, -1);
                    cartDl.load();
                    log.info("Reduced quantity for CartItem {} to {}", cart.getId(), cart.getQuantity() - 1);
                } else {
                    log.warn("Cannot reduce quantity below 1 for CartItem {}", cart.getId());
                    Notification.show("Cannot reduce below 1. Use Remove to delete item.", 2500, Notification.Position.MIDDLE)
                            .addThemeVariants(NotificationVariant.LUMO_CONTRAST);
                }
            });

            plus.addClickListener(e -> {
                cartService.updateQuantity(cart, 1);
                cartDl.load();
                log.info("Increased quantity for CartItem {} to {}", cart.getId(), cart.getQuantity() + 1);
            });

            remove.addClickListener(e -> {
                cartService.removeFromCart(cart);
                cartDl.load();
                log.info("Removed CartItem {} from cart", cart.getId());
                Notification.show("Item removed from Cart!", 2000, Notification.Position.BOTTOM_START)
                        .addThemeVariants(NotificationVariant.LUMO_ERROR);
            });

            placeOrder.addClickListener(e -> placeOrderForCartItem(cart));

            layout.add(minus, qtyLabel, plus, remove, placeOrder);
            return layout;
        })).setHeader("Quantity / Actions").setAutoWidth(true);
    }

    private void setupOrdersTable() {
        ordersTable.removeAllColumns();

        ordersTable.addColumn(order -> order.getId() != null ? order.getId().toString().substring(0, 8) : "-")
                .setHeader("Order ID").setAutoWidth(true);
        ordersTable.addColumn(order -> order.getFoodItem() != null ? order.getFoodItem().getName() : "-")
                .setHeader("Food Item").setAutoWidth(true);
        ordersTable.addColumn(Order::getQuantity)
                .setHeader("Quantity").setAutoWidth(true);
        ordersTable.addColumn(Order::getStatus)
                .setHeader("Status").setAutoWidth(true);
        ordersTable.addColumn(order -> order.getCreatedDate() != null
                        ? order.getCreatedDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                        : "-")
                .setHeader("Created Date").setAutoWidth(true);
    }

       public void addToCart(FoodItem foodItem) {
        User user = (User) currentAuthentication.getUser();
        cartService.addToCart(user, foodItem);
        cartDl.setParameter("customer", user);
        cartDl.load();

        log.info("Added FoodItem {} to cart for user {}", foodItem.getName(), user.getUsername());
        Notification.show("Item added to Cart!", 2000, Notification.Position.BOTTOM_START)
                .addThemeVariants(NotificationVariant.LUMO_SUCCESS);
    }

    public void placeOrderForCartItem(Cart cart) {
        User user = (User) currentAuthentication.getUser();
        orderService.placeOrder(user, cart);
        cartDl.load();
        loadCustomerOrders();

        log.info("Placed order {} for user {}", cart.getId(), user.getUsername());
        Notification.show("Order placed successfully!", 3000, Notification.Position.BOTTOM_START)
                .addThemeVariants(NotificationVariant.LUMO_SUCCESS);
    }

     public void loadCustomerOrders() {
        User user = (User) currentAuthentication.getUser();
        List<Order> orders = orderService.getCustomerOrders(user);
        ordersDc.setItems(orders);
        log.info("Loaded {} orders for customer {}", orders.size(), user.getUsername());
    }
}
