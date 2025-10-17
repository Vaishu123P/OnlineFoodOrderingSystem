package com.company.foodorderingsystem.security;

import com.company.foodorderingsystem.view.main.MainView;
import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.security.role.annotation.SpecificPolicy;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import io.jmix.securityflowui.role.annotation.ViewPolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.model.EntityAttributePolicyAction;
import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.entity.FoodItem;
@ResourceRole(name = "Customer Role", code = "customer-role", scope = "UI")
public interface CustomerRole {

    @SpecificPolicy(resources = "ui.loginToUi")
    void loginToUi();

    /**
     * Grants access to the customer dashboard view and menu.
     */
    @ViewPolicy(viewIds = {"customer-dashboard"})
    @MenuPolicy(menuIds = {"customer-dashboard"})
    void customerDashboard();

    /**
     * Read-only access to all FoodItem entities and their attributes.
     */
    @EntityPolicy(entityClass = FoodItem.class, actions = EntityPolicyAction.READ)
    @EntityAttributePolicy(entityClass = FoodItem.class, attributes = "*", action = EntityAttributePolicyAction.VIEW)
    void foodPolicies();

    /**
     * Full access (create, read, update, delete) to all Cart entities and attributes.
     */
    @EntityPolicy(entityClass = Cart.class, actions = EntityPolicyAction.ALL)
    @EntityAttributePolicy(entityClass = Cart.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    void cartPolicies();

    /**
     * Create and read access to all Order entities; all attributes modifiable.
     */
    @EntityPolicy(entityClass = Order.class, actions = {EntityPolicyAction.READ, EntityPolicyAction.CREATE})
    @EntityAttributePolicy(entityClass = Order.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    void orderPolicies();
}
