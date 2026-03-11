package com.ordersystem;

import com.ordersystem.controller.OrderController;
import com.ordersystem.model.Order;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Application {
    public static void main(String[] args) {
        OrderController controller = new OrderController();

        Order order = controller.create("Notebook");

        System.out.println("Order created: " + order.getProduct());
    }
}