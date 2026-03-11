package com.ordersystem.service;

import com.ordersystem.model.Order;
import com.ordersystem.repository.OrderRepository;

public class OrderService {

    private OrderRepository repository = new OrderRepository();

    public Order createOrder(Order order) {

        order.setId(null);

        repository.save(order);

        return order;
    }
}
