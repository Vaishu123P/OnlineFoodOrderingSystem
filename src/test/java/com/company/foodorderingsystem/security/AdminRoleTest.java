package com.company.foodorderingsystem.security;

import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.entity.Order;
import com.company.foodorderingsystem.entity.User;
import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.security.role.annotation.SpecificPolicy;
import io.jmix.securityflowui.role.annotation.ViewPolicy;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.model.EntityAttributePolicyAction;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class AdminRoleTest {

    @Test
    void testResourceRoleAnnotation() {
        ResourceRole roleAnnotation = AdminRole.class.getAnnotation(ResourceRole.class);
        assertNotNull(roleAnnotation, "AdminRole should have @ResourceRole annotation");
        assertEquals("Admin Role", roleAnnotation.name());
        assertEquals("admin-role", roleAnnotation.code());
        assertArrayEquals(new String[]{"UI"}, roleAnnotation.scope());
    }

    @Test
    void testLoginToUiSpecificPolicy() throws NoSuchMethodException {
        Method method = AdminRole.class.getMethod("loginToUi");
        SpecificPolicy sp = method.getAnnotation(SpecificPolicy.class);
        assertNotNull(sp, "loginToUi method should have @SpecificPolicy");
        assertArrayEquals(new String[]{"ui.loginToUi"}, sp.resources());
    }

    @Test
    void testRootRedirectViewPolicy() throws NoSuchMethodException {
        Method method = AdminRole.class.getMethod("rootRedirect");
        ViewPolicy vp = method.getAnnotation(ViewPolicy.class);
        assertNotNull(vp, "rootRedirect method should have @ViewPolicy");
        assertArrayEquals(new String[]{"RootRedirectView"}, vp.viewIds());
    }

    @Test
    void testFoodPoliciesEntityPolicy() throws NoSuchMethodException {
        Method method = AdminRole.class.getMethod("foodPolicies");
        EntityPolicy ep = method.getAnnotation(EntityPolicy.class);
        EntityAttributePolicy ap = method.getAnnotation(EntityAttributePolicy.class);

        assertNotNull(ep, "foodPolicies should have @EntityPolicy");
        assertEquals(FoodItem.class, ep.entityClass());
        assertArrayEquals(new EntityPolicyAction[]{EntityPolicyAction.ALL}, ep.actions());

        assertNotNull(ap, "foodPolicies should have @EntityAttributePolicy");
        assertEquals(FoodItem.class, ap.entityClass());
        assertArrayEquals(new String[]{"*"}, ap.attributes());
        assertEquals(EntityAttributePolicyAction.MODIFY, ap.action());
    }

    @Test
    void testOrderPoliciesEntityPolicy() throws NoSuchMethodException {
        Method method = AdminRole.class.getMethod("orderPolicies");
        EntityPolicy ep = method.getAnnotation(EntityPolicy.class);
        EntityAttributePolicy ap = method.getAnnotation(EntityAttributePolicy.class);

        assertNotNull(ep, "orderPolicies should have @EntityPolicy");
        assertEquals(Order.class, ep.entityClass());
        assertArrayEquals(new EntityPolicyAction[]{EntityPolicyAction.ALL}, ep.actions());

        assertNotNull(ap, "orderPolicies should have @EntityAttributePolicy");
        assertEquals(Order.class, ap.entityClass());
        assertArrayEquals(new String[]{"*"}, ap.attributes());
        assertEquals(EntityAttributePolicyAction.MODIFY, ap.action());
    }

    @Test
    void testUserPoliciesEntityPolicy() throws NoSuchMethodException {
        Method method = AdminRole.class.getMethod("userPolicies");
        EntityPolicy ep = method.getAnnotation(EntityPolicy.class);
        EntityAttributePolicy ap = method.getAnnotation(EntityAttributePolicy.class);

        assertNotNull(ep, "userPolicies should have @EntityPolicy");
        assertEquals(User.class, ep.entityClass());
        assertArrayEquals(new EntityPolicyAction[]{EntityPolicyAction.READ}, ep.actions());

        assertNotNull(ap, "userPolicies should have @EntityAttributePolicy");
        assertEquals(User.class, ap.entityClass());
        assertArrayEquals(new String[]{"*"}, ap.attributes());
        assertEquals(EntityAttributePolicyAction.VIEW, ap.action());
    }

    @Test
    void testAdminAccessViewAndMenuPolicy() throws NoSuchMethodException {
        Method method = AdminRole.class.getMethod("adminAccess");

        ViewPolicy vp = method.getAnnotation(ViewPolicy.class);
        assertNotNull(vp, "adminAccess should have @ViewPolicy");
        assertArrayEquals(new String[]{
                "FoodItem.browse", "FoodItem.edit",
                "Order.browse", "Order.edit",
                "OrderDetail.browse", "OrderDetail.edit",
                "User.browse"
        }, vp.viewIds());

        MenuPolicy mp = method.getAnnotation(MenuPolicy.class);
        assertNotNull(mp, "adminAccess should have @MenuPolicy");
        assertArrayEquals(new String[]{
                "FoodItem.browse", "Order.browse", "OrderDetail.browse", "User.browse"
        }, mp.menuIds());
    }
}
