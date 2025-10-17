package com.company.foodorderingsystem.security;

import com.company.foodorderingsystem.entity.Order;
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
public class DeliveryRoleTest {

    @Test
    void testResourceRoleAnnotation() {
        ResourceRole roleAnnotation = DeliveryRole.class.getAnnotation(ResourceRole.class);
        assertNotNull(roleAnnotation, "DeliveryRole should have @ResourceRole annotation");
        assertEquals("Delivery Role", roleAnnotation.name());
        assertEquals("delivery-role", roleAnnotation.code());
        assertArrayEquals(new String[]{"UI"}, roleAnnotation.scope(), "Scope should be ['UI']");
    }

    @Test
    void testLoginToUiSpecificPolicy() throws NoSuchMethodException {
        Method method = DeliveryRole.class.getMethod("loginToUi");
        SpecificPolicy sp = method.getAnnotation(SpecificPolicy.class);
        assertNotNull(sp, "loginToUi method should have @SpecificPolicy");
        assertArrayEquals(new String[]{"ui.loginToUi"}, sp.resources());
    }

    @Test
    void testDeliveryDashboardViewAndMenuPolicy() throws NoSuchMethodException {
        Method method = DeliveryRole.class.getMethod("deliveryDashboard");

        ViewPolicy vp = method.getAnnotation(ViewPolicy.class);
        assertNotNull(vp, "deliveryDashboard method should have @ViewPolicy");
        assertArrayEquals(new String[]{"RootRedirectView", "Deliverydashboard"}, vp.viewIds());

        MenuPolicy mp = method.getAnnotation(MenuPolicy.class);
        assertNotNull(mp, "deliveryDashboard method should have @MenuPolicy");
        assertArrayEquals(new String[]{"delivery-dashboard"}, mp.menuIds());
    }

    @Test
    void testOrderPoliciesEntityPolicy() throws NoSuchMethodException {
        Method method = DeliveryRole.class.getMethod("orderPolicies");
        EntityPolicy ep = method.getAnnotation(EntityPolicy.class);
        EntityAttributePolicy ap = method.getAnnotation(EntityAttributePolicy.class);

        assertNotNull(ep, "orderPolicies should have @EntityPolicy");
        assertEquals(Order.class, ep.entityClass());
        assertArrayEquals(new EntityPolicyAction[]{EntityPolicyAction.READ, EntityPolicyAction.UPDATE}, ep.actions());

        assertNotNull(ap, "orderPolicies should have @EntityAttributePolicy");
        assertEquals(Order.class, ap.entityClass());
        assertArrayEquals(new String[]{"*"}, ap.attributes());
        assertEquals(EntityAttributePolicyAction.MODIFY, ap.action());
    }
}
