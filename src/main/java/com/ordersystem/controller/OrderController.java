package com.ordersystem.controller;

import com.ordersystem.model.Order;
import com.ordersystem.service.OrderService;

public class OrderController {

    private OrderService service = new OrderService();

    public Order create(String product) {

        return service.createOrder(product);
    }
}
