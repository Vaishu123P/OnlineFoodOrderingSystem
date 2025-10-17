package com.company.foodorderingsystem.view.login;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.login.AbstractLogin.LoginEvent;
import com.vaadin.flow.router.Route;

import io.jmix.flowui.component.loginform.JmixLoginForm;
import io.jmix.flowui.view.*;
import io.jmix.securityflowui.authentication.AuthDetails;
import io.jmix.securityflowui.authentication.LoginViewSupport;
import io.jmix.core.security.CurrentAuthentication;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Login view for the Food Ordering System application.
 *
 * <p>
 * Provides a login form for all users and handles authentication.
 * Also includes a registration link for new customers.
 * After successful login, users are redirected to their respective dashboards
 * based on their roles.
 * </p>
 */
@Route("login-view")
@ViewController("LoginView")
@ViewDescriptor("login-view.xml")
@PermitAll
public class LoginView extends StandardView {

    /** Login form component for user credentials. */
    @ViewComponent
    private JmixLoginForm login;

    /** Vertical layout container for the login form. */
    @ViewComponent
    private VerticalLayout loginLayout;

    /** Provides access to the currently authenticated user. */
    @Autowired
    private CurrentAuthentication currentAuthentication;

    /** Support class for handling login authentication and navigation. */
    @Autowired
    private LoginViewSupport loginViewSupport;

    /**
     * Initializes the login view.
     *
     * <p>
     * - Clears username and password fields and sets placeholders.
     * - Adds a "Register" button for new customers that navigates to the registration view.
     * </p>
     *
     * @param event the initialization event
     */
    @Subscribe
    public void onInit(InitEvent event) {
        login.getElement().executeJs(
                "const username = this.querySelector('input[type=text]');" +
                        "if(username) { username.value = ''; username.setAttribute('placeholder','Username'); username.autocomplete='new-username'; }" +
                        "const password = this.querySelector('input[type=password]');" +
                        "if(password) { password.value = ''; password.setAttribute('placeholder','Password');password.autocomplete='new-password'; }"
        );

        // Add registration button below login form
        Button registerLink = new Button("New Customer? Register Here");
        registerLink.getStyle().set("margin-top", "10px");
        registerLink.addClickListener(e -> UI.getCurrent().navigate("customer-register"));

        loginLayout.add(registerLink);
    }

    /**
     * Handles user login attempts.
     *
     * <p>
     * Authenticates the user using Jmix security. Upon successful authentication,
     * navigates the user to the appropriate dashboard based on their role:
     * <ul>
     *     <li>Customer → customer-dashboard</li>
     *     <li>Delivery boy → delivery-dashboard</li>
     *     <li>Admin → users view</li>
     * </ul>
     * If authentication fails, the login form displays an error.
     * </p>
     *
     * @param event the login event containing username and password
     */
    @Subscribe("login")
    public void onLogin(LoginEvent event) {
        try {
            // Authenticate user
            loginViewSupport.authenticate(
                    AuthDetails.of(event.getUsername(), event.getPassword())
            );

            var user = currentAuthentication.getUser();

            // Role-based navigation
            if (user.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_customer-role"))) {
                UI.getCurrent().navigate("customer-dashboard");
            } else if (user.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_delivery-role"))) {
                UI.getCurrent().navigate("delivery-dashboard");
            } else if (user.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_admin-role"))) {
                UI.getCurrent().navigate("users");
            } else {
                // Default fallback
                UI.getCurrent().navigate("");
            }
        } catch (Exception ex) {
            // Login failed
            event.getSource().setError(true);
        }
    }
}
