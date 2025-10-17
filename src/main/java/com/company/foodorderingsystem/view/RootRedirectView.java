package com.company.foodorderingsystem.view;

import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import io.jmix.core.security.CurrentAuthentication;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Root redirect view that determines where to send users when they access the base URL ("/").
 *
 * <p>
 * Redirects users based on their roles:
 * <ul>
 *     <li>ADMIN → Orders view</li>
 *     <li>CUSTOMER → Customer dashboard</li>
 *     <li>DELIVERY BOY → Delivery dashboard</li>
 *     <li>Unauthenticated or unknown roles → Login view</li>
 * </ul>
 * </p>
 */
@Route("")
public class RootRedirectView implements BeforeEnterObserver {

    @Autowired
    CurrentAuthentication currentAuthentication;

    private static final String ROLE_ADMIN = "ADMIN";
    private static final String ROLE_CUSTOMER = "CUSTOMER";
    private static final String ROLE_DELIVERY = "DELIVERYBOY";

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        var auth = currentAuthentication.getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            event.forwardTo("login");
            return;
        }

        // debug authorities
        auth.getAuthorities().forEach(a -> System.out.println("Role: " + a.getAuthority()));

        if (hasAuthority(auth, ROLE_ADMIN)) {
            event.forwardTo("orders");
        } else if (hasAuthority(auth, ROLE_CUSTOMER)) {
            event.forwardTo("customer-dashboard");
        } else if (hasAuthority(auth, ROLE_DELIVERY)) {
            event.forwardTo("delivery-dashboard");
        } else {
            event.forwardTo("login");
        }
    }

    private boolean hasAuthority(org.springframework.security.core.Authentication auth, String roleAuthority) {
        return auth.getAuthorities().stream()
                .anyMatch(granted -> granted.getAuthority().equals(roleAuthority));
    }
}

