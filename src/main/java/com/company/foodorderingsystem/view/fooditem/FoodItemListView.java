package com.company.foodorderingsystem.view.fooditem;

import com.company.foodorderingsystem.entity.FoodItem;
import com.company.foodorderingsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "food-items", layout = MainView.class)
@ViewController(id = "FoodItem.list")
@ViewDescriptor(path = "food-item-list-view.xml")
@LookupComponent("foodItemsDataGrid")
@DialogMode(width = "64em")
public class FoodItemListView extends StandardListView<FoodItem> {

}