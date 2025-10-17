package com.company.foodorderingsystem.view.cart;

import com.company.foodorderingsystem.entity.Cart;
import com.company.foodorderingsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "carts/:id", layout = MainView.class)
@ViewController(id = "Cart.detail")
@ViewDescriptor(path = "cart-detail-view.xml")
@EditedEntityContainer("cartDc")
public class CartDetailView extends StandardDetailView<Cart> {
}