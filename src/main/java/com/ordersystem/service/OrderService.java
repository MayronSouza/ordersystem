package com.ordersystem.service;

import com.ordersystem.model.Order;
import com.ordersystem.repository.OrderRepository;

public class OrderService {

    private OrderRepository repository = new OrderRepository();

    public Order createOrder(String product) {
        Order order = new Order(product);

        repository.save(order);

        return order;
    }
}
