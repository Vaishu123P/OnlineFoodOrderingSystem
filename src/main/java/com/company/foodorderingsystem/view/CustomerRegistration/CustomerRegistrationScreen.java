package com.company.foodorderingsystem.view.CustomerRegistration;

import com.company.foodorderingsystem.entity.User;

import com.company.foodorderingsystem.exception.UsernameAlreadyExistsException;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import io.jmix.core.UnconstrainedDataManager;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.view.*;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.company.foodorderingsystem.exception.MissingFieldException;
import java.awt.*;

/**
 * CustomerRegistrationScreen view for the Food Ordering System.
 *
 * Allows new users to register as customers by providing:
 *  - Username
 *  - Password
 *  - First and last name
 *  - Email
 *  - Address
 *
 * Features:
 *  - Validates that all fields are filled.
 *  - Checks for duplicate usernames.
 *  - Encrypts the password before saving.
 *  - Persists the new user as a "CUSTOMER".
 *  - Redirects to the login page after successful registration.
 *  - Provides a cancel button to navigate back to loginPage.
 *
 * Security:
 *  - @PermitAll and @AnonymousAllowed allow access without authentication.
 *
 * Dependencies:
 *  - UnconstrainedDataManager: for user creation and saving.
 *  - PasswordEncoder: for encoding user passwords.
 *  - Notifications: to show user messages.
 *  - Environment: to log active Spring profiles.
 */
@Route("customer-register")
@ViewController("CustomerRegistrationScreen")
@ViewDescriptor("customer-registration-screen.xml")
@PermitAll
@AnonymousAllowed
public class CustomerRegistrationScreen extends StandardView {
    private static final Logger log = LoggerFactory.getLogger(CustomerRegistrationScreen.class);

    @Autowired
    public Environment environment;

    private Label formTitle;

    @Autowired
    public UnconstrainedDataManager dataManager;

    @Autowired
    public PasswordEncoder passwordEncoder;

    @Autowired
    public Notifications notifications;

    @ViewComponent
    public TextField usernameField;
    @ViewComponent
    public PasswordField passwordField;
    @ViewComponent
    public TextField firstNameField;
    @ViewComponent
    public TextField lastNameField;
    @ViewComponent
    public TextField emailField;
    @ViewComponent
    public TextArea addressField;

    @ViewComponent
    public Button registerBtn;

    @ViewComponent
    public Button cancelBtn; // Cancel button

    @Subscribe
    public void onInit(InitEvent event) {
        String[] activeProfiles = environment.getActiveProfiles();
        if (activeProfiles.length == 0) {
            log.info("No active profiles set.");
        } else {
            log.info("Active Profiles: {}", String.join(", ", activeProfiles));
        }

        // Register button logic with custom exceptions
        registerBtn.addClickListener(e -> {
            // Validate all required fields
            validateFields();

            // Check for existing username
            checkUsernameExists();

            // Save the new customer
            saveCustomer();

            // Show success notification
            notifications.show("Registration successful! Please login.");

            // Redirect to login page
            UI.getCurrent().navigate("login-view");
        });

        // Cancel button logic
        cancelBtn.addClickListener(e -> UI.getCurrent().navigate("login-view"));
    }

    @Subscribe
    public void onBeforeShow(BeforeShowEvent event) {
        // Clear all input fields to prevent autofill
        clearFields();
    }

    // ------------------ Helper Methods ------------------

    private void validateFields() {
        if (usernameField.isEmpty()) throw new MissingFieldException("Username");
        if (passwordField.isEmpty()) throw new MissingFieldException("Password");
        if (firstNameField.isEmpty()) throw new MissingFieldException("First Name");
        if (lastNameField.isEmpty()) throw new MissingFieldException("Last Name");
        if (emailField.isEmpty()) throw new MissingFieldException("Email");
        if (addressField.isEmpty()) throw new MissingFieldException("Address");
    }

    private void checkUsernameExists() {
        boolean usernameExists = dataManager.load(User.class)
                .query("e.username = :username")
                .parameter("username", usernameField.getValue())
                .optional()
                .isPresent();

        if (usernameExists) throw new UsernameAlreadyExistsException(usernameField.getValue());
    }

    private void saveCustomer() {
        User customer = dataManager.create(User.class);
        customer.setUsername(usernameField.getValue());
        customer.setPassword(passwordEncoder.encode(passwordField.getValue()));
        customer.setFirstName(firstNameField.getValue());
        customer.setLastName(lastNameField.getValue());
        customer.setEmail(emailField.getValue());
        customer.setAddress(addressField.getValue());
        customer.setUserType("CUSTOMER");
        customer.setActive(true);

        dataManager.save(customer);
    }

    private void clearFields() {
        usernameField.getElement().setProperty("value", "");
        usernameField.getElement().setAttribute("autocomplete", "new-username");

        passwordField.getElement().setProperty("value", "");
        passwordField.getElement().setAttribute("autocomplete", "new-password");

        firstNameField.getElement().setProperty("value", "");
        lastNameField.getElement().setProperty("value", "");
        emailField.getElement().setProperty("value", "");
        addressField.getElement().setProperty("value", "");
    }
}
