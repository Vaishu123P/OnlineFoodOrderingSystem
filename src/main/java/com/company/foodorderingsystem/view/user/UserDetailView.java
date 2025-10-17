package com.company.foodorderingsystem.view.user;

import com.company.foodorderingsystem.entity.User;
import com.company.foodorderingsystem.view.main.MainView;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextArea;

import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import io.jmix.core.EntityStates;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Objects;
import java.util.TimeZone;

@Route(value = "users/:id", layout = MainView.class)
@ViewController(id = "User.detail")
@ViewDescriptor(path = "user-detail-view.xml")
@EditedEntityContainer("userDc")
public class UserDetailView extends StandardDetailView<User> {

    @ViewComponent
    private TextField usernameField; // Must match XML: textField
    @ViewComponent
    private PasswordField passwordField;
    @ViewComponent
    private PasswordField confirmPasswordField;
    @ViewComponent
    private TextArea addressField; // Matches XML: textArea
    @ViewComponent
    private ComboBox<String> timeZoneField;
    @ViewComponent
    private ComboBox<String> userTypeField;
    @ViewComponent
    private MessageBundle messageBundle;

    @Autowired
    private Notifications notifications;

    @Autowired
    private EntityStates entityStates;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Subscribe
    public void onInit(final InitEvent event) {
        timeZoneField.setItems(List.of(TimeZone.getAvailableIDs()));
        userTypeField.setItems("CUSTOMER", "DELIVERYBOY", "ADMIN");
        userTypeField.setPlaceholder("Select Role");
        addressField.setVisible(true);
    }

    @Subscribe
    public void onInitEntity(final InitEntityEvent<User> event) {
        usernameField.setReadOnly(false);
        passwordField.setVisible(true);
        confirmPasswordField.setVisible(true);
        addressField.setVisible(true);
    }

    @Subscribe
    public void onReady(final ReadyEvent event) {
        if (entityStates.isNew(getEditedEntity())) {
            usernameField.focus();
        }
    }

    @Subscribe
    public void onValidation(final ValidationEvent event) {
        if (entityStates.isNew(getEditedEntity())
                && !Objects.equals(passwordField.getValue(), confirmPasswordField.getValue())) {
            event.getErrors().add(messageBundle.getMessage("passwordsDoNotMatch"));
        }

        if (userTypeField.getValue() == null) {
            event.getErrors().add(messageBundle.getMessage("userTypeRequired"));
        }
    }

    @Subscribe
    public void onBeforeSave(final BeforeSaveEvent event) {
        User user = getEditedEntity();

        if (entityStates.isNew(user)) {
            user.setPassword(passwordEncoder.encode(passwordField.getValue()));
        } else if (!passwordField.isEmpty()) {
            user.setPassword(passwordEncoder.encode(passwordField.getValue()));
        }

        if (userTypeField.getValue() != null) {
            user.setUserType(userTypeField.getValue());
        }

        if (addressField.getValue() != null) {
            user.setAddress(addressField.getValue());
        }

        String msg = messageBundle.getMessage("userSavedNotification");
        System.out.println("DEBUG: " + msg);
        notifications.create(msg)
                .withPosition(Notification.Position.TOP_END)
                .show();



    }
}
