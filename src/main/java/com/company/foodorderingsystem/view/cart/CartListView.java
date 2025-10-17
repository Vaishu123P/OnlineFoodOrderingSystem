package com.company.foodorderingsystem.view.cart;

import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "carts", layout = MainView.class)
@ViewController(id = "Cart.list")
@ViewDescriptor(path = "cart-list-view.xml")
@LookupComponent("cartsDataGrid")
@DialogMode(width = "64em")
public class CartListView extends StandardListView<Cart> {
}