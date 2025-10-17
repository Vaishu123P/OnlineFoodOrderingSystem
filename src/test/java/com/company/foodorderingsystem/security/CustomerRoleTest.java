package com.company.foodorderingsystem.security;

import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.entity.Order;
import io.jmix.security.model.EntityAttributePolicyAction;
import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.security.role.annotation.SpecificPolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.EntityAttributePolicy;

import io.jmix.security.model.EntityPolicyAction;
import io.jmix.securityflowui.role.annotation.ViewPolicy;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerRoleTest {

    @Test
    void testResourceRoleAnnotation() {
        ResourceRole roleAnnotation = CustomerRole.class.getAnnotation(ResourceRole.class);
        assertNotNull(roleAnnotation, "CustomerRole should have @ResourceRole annotation");
        assertEquals("Customer Role", roleAnnotation.name());
        assertEquals("customer-role", roleAnnotation.code());
        assertArrayEquals(new String[]{"UI"}, roleAnnotation.scope(), "Scope should be ['UI']");
    }

    @Test
    void testLoginToUiSpecificPolicy() throws NoSuchMethodException {
        Method method = CustomerRole.class.getMethod("loginToUi");
        SpecificPolicy sp = method.getAnnotation(SpecificPolicy.class);
        assertNotNull(sp);
        assertArrayEquals(new String[]{"ui.loginToUi"}, sp.resources());
    }

    @Test
    void testCustomerDashboardViewAndMenuPolicy() throws NoSuchMethodException {
        Method method = CustomerRole.class.getMethod("customerDashboard");

        ViewPolicy vp = method.getAnnotation(ViewPolicy.class);
        assertNotNull(vp);
        assertArrayEquals(new String[]{"customer-dashboard"}, vp.viewIds());

        MenuPolicy mp = method.getAnnotation(MenuPolicy.class);
        assertNotNull(mp);
        assertArrayEquals(new String[]{"customer-dashboard"}, mp.menuIds());
    }

    @Test
    void testFoodPoliciesEntityPolicy() throws NoSuchMethodException {
        Method method = CustomerRole.class.getMethod("foodPolicies");
        EntityPolicy ep = method.getAnnotation(EntityPolicy.class);
        EntityAttributePolicy ap = method.getAnnotation(EntityAttributePolicy.class);

        assertNotNull(ep);
        assertEquals(FoodItem.class, ep.entityClass());
        assertArrayEquals(new EntityPolicyAction[]{EntityPolicyAction.READ}, ep.actions());

        assertNotNull(ap);
        assertEquals(FoodItem.class, ap.entityClass());
        assertArrayEquals(new String[]{"*"}, ap.attributes());
        assertEquals(EntityAttributePolicyAction.VIEW, ap.action());
    }

    @Test
    void testCartPoliciesEntityPolicy() throws NoSuchMethodException {
        Method method = CustomerRole.class.getMethod("cartPolicies");
        EntityPolicy ep = method.getAnnotation(EntityPolicy.class);
        EntityAttributePolicy ap = method.getAnnotation(EntityAttributePolicy.class);

        assertNotNull(ep);
        assertEquals(Cart.class, ep.entityClass());
        assertArrayEquals(new EntityPolicyAction[]{EntityPolicyAction.ALL}, ep.actions());

        assertNotNull(ap);
        assertEquals(Cart.class, ap.entityClass());
        assertArrayEquals(new String[]{"*"}, ap.attributes());
        assertEquals(EntityAttributePolicyAction.MODIFY, ap.action());
    }

    @Test
    void testOrderPoliciesEntityPolicy() throws NoSuchMethodException {
        Method method = CustomerRole.class.getMethod("orderPolicies");
        EntityPolicy ep = method.getAnnotation(EntityPolicy.class);
        EntityAttributePolicy ap = method.getAnnotation(EntityAttributePolicy.class);

        assertNotNull(ep);
        assertEquals(Order.class, ep.entityClass());
        assertArrayEquals(new EntityPolicyAction[]{EntityPolicyAction.READ, EntityPolicyAction.CREATE}, ep.actions());

        assertNotNull(ap);
        assertEquals(Order.class, ap.entityClass());
        assertArrayEquals(new String[]{"*"}, ap.attributes());
        assertEquals(EntityAttributePolicyAction.MODIFY, ap.action());
    }
}
