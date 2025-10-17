package com.company.foodorderingsystem.security;

import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.security.role.annotation.SpecificPolicy;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import io.jmix.securityflowui.role.annotation.ViewPolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.model.EntityAttributePolicyAction;
import com.company.foodorderingsystem.entity.Order;

@ResourceRole(name = "Delivery Role", code = "delivery-role", scope = "UI")
public interface DeliveryRole {

    @SpecificPolicy(resources = "ui.loginToUi")
    void loginToUi();

    /**
     * Grants access to delivery dashboard views and menu.
     */
    @ViewPolicy(viewIds = {"RootRedirectView", "Deliverydashboard"})
    @MenuPolicy(menuIds = {"delivery-dashboard"})
    void deliveryDashboard();

    /**
     * Read and update access to all Order entities; all attributes modifiable.
     */
    @EntityPolicy(entityClass = Order.class, actions = {EntityPolicyAction.READ, EntityPolicyAction.UPDATE})
    @EntityAttributePolicy(entityClass = Order.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    void orderPolicies();
}
