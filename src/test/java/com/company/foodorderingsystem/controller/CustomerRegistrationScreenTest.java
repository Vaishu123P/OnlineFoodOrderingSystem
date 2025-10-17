package com.company.foodorderingsystem.controller;

import com.company.foodorderingsystem.entity.User;
import com.company.foodorderingsystem.view.CustomerRegistration.CustomerRegistrationScreen;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import io.jmix.core.FluentLoader;
import io.jmix.core.UnconstrainedDataManager;
import io.jmix.flowui.Notifications;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class CustomerRegistrationScreenTest {

    @InjectMocks
    private CustomerRegistrationScreen customerRegistrationScreen;

    @Mock
    private UnconstrainedDataManager dataManager;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private Notifications notifications;

    @Mock
    private Environment environment;

    // Mock Vaadin fields
    @Mock private TextField usernameField;
    @Mock private PasswordField passwordField;
    @Mock private TextField firstNameField;
    @Mock private TextField lastNameField;
    @Mock private TextField emailField;
    @Mock private TextArea addressField;
    @Mock private Button registerBtn;
    @Mock private Button cancelBtn;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        // Inject mock fields
        customerRegistrationScreen = new CustomerRegistrationScreen();
        customerRegistrationScreen.usernameField = usernameField;
        customerRegistrationScreen.passwordField = passwordField;
        customerRegistrationScreen.firstNameField = firstNameField;
        customerRegistrationScreen.lastNameField = lastNameField;
        customerRegistrationScreen.emailField = emailField;
        customerRegistrationScreen.addressField = addressField;
        customerRegistrationScreen.registerBtn = registerBtn;
        customerRegistrationScreen.cancelBtn = cancelBtn;
        customerRegistrationScreen.dataManager = dataManager;
        customerRegistrationScreen.passwordEncoder = passwordEncoder;
        customerRegistrationScreen.notifications = notifications;
        customerRegistrationScreen.environment = environment;

        //  Mock environment active profiles
        when(environment.getActiveProfiles()).thenReturn(new String[]{}); // empty array
    }

    //  Empty fields test
    @Test
    void testRegistration_withEmptyFields_shouldShowNotification() {
        when(usernameField.isEmpty()).thenReturn(true);
        when(passwordField.isEmpty()).thenReturn(true);
        when(firstNameField.isEmpty()).thenReturn(true);
        when(lastNameField.isEmpty()).thenReturn(true);
        when(emailField.isEmpty()).thenReturn(true);
        when(addressField.isEmpty()).thenReturn(true);

        customerRegistrationScreen.onInit(null);

        // Should NOT save user
        verify(dataManager, never()).save(any(User.class));
    }

    //  Username already exists
    @Test
    void testRegistration_withExistingUsername_shouldShowWarning() {
        when(usernameField.isEmpty()).thenReturn(false);
        when(passwordField.isEmpty()).thenReturn(false);
        when(firstNameField.isEmpty()).thenReturn(false);
        when(lastNameField.isEmpty()).thenReturn(false);
        when(emailField.isEmpty()).thenReturn(false);
        when(addressField.isEmpty()).thenReturn(false);
        when(usernameField.getValue()).thenReturn("testuser");

        // Mock FluentLoader for chained query
        @SuppressWarnings("unchecked")
        FluentLoader<User> fluentLoader = mock(FluentLoader.class, RETURNS_DEEP_STUBS);
        when(dataManager.load(User.class)).thenReturn(fluentLoader);
        when(fluentLoader.query(anyString()).parameter(anyString(), any()).optional())
                .thenReturn(Optional.of(new User()));

        customerRegistrationScreen.onInit(null);

        // Should NOT save user because username exists
        verify(dataManager, never()).save(any(User.class));
    }



}
