package com.company.foodorderingsystem.security;

import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.security.role.annotation.SpecificPolicy;
import io.jmix.securityflowui.role.annotation.ViewPolicy;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.model.EntityAttributePolicyAction;
import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;

@ResourceRole(name = "Admin Role", code = "admin-role", scope = "UI")
public interface AdminRole {

    @SpecificPolicy(resources = "ui.loginToUi")
    void loginToUi();

    /** Grants access to the root redirect view. */
    @ViewPolicy(viewIds = {"RootRedirectView"})
    void rootRedirect();

    /** Full access to FoodItem entities, all attributes modifiable. */
    @EntityPolicy(entityClass = FoodItem.class, actions = EntityPolicyAction.ALL)
    @EntityAttributePolicy(entityClass = FoodItem.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    void foodPolicies();

    /** Full access to Order entities, all attributes modifiable. */
    @EntityPolicy(entityClass = Order.class, actions = EntityPolicyAction.ALL)
    @EntityAttributePolicy(entityClass = Order.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    void orderPolicies();

    /** Read-only access to User entities, all attributes viewable. */
    @EntityPolicy(entityClass = User.class, actions = EntityPolicyAction.READ)
    @EntityAttributePolicy(entityClass = User.class, attributes = "*", action = EntityAttributePolicyAction.VIEW)
    void userPolicies();

    /** Grants access to specified views and menus for admin. */
    @ViewPolicy(viewIds = {
            "FoodItem.browse", "FoodItem.edit",
            "Order.browse", "Order.edit",
            "OrderDetail.browse", "OrderDetail.edit",
            "User.browse"
    })
    @MenuPolicy(menuIds = {
            "FoodItem.browse", "Order.browse", "OrderDetail.browse", "User.browse"
    })
    void adminAccess();
}