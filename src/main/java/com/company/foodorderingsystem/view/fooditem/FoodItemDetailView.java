package com.company.foodorderingsystem.view.fooditem;

import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.utility.Constants;
import com.company.foodorderingsystem.view.main.MainView;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;
/**
 * FoodItemDetailView is a detail view for managing FoodItem entities.
 *
 * It allows users to view and edit the details of a selected FoodItem.
 *
 * Features:
 *  - Uses StandardDetailView to handle a single FoodItem entity.
 *  - Provides ComboBox fields for:
 *      - Category: predefined options from Constants (SPICY, SWEET, VEG, NON_VEG, BEVERAGE)
 *      - Availability: "Available" or "Not Available"
 *  - Binds to the "foodItemDc" edited entity container for automatic data updates.
 *
 * Route:
 *  - URL: "food-items/:id"
 *  - Layout: MainView
 */




@Route(value = "food-items/:id", layout = MainView.class)
@ViewController(id = "FoodItem.detail")
@ViewDescriptor(path = "food-item-detail-view.xml")
@EditedEntityContainer("foodItemDc")
public class FoodItemDetailView extends StandardDetailView<FoodItem> {
    @ViewComponent
    private ComboBox<String> categoryField;

    @ViewComponent
    private ComboBox<String> availabilityField;

    @Subscribe
    public void onInit(InitEvent event) {
        categoryField.setItems(
                Constants.category.SPICY,
                Constants.category.SWEET,
                Constants.category.VEG,
                Constants.category.NON_VEG,
                Constants.category.BEVERAGE
        );


        availabilityField.setItems("Available", "Not Available");
    }
}