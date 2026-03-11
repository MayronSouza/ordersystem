package com.ordersystem.repository;

import com.ordersystem.model.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository {

    private List<Order> database = new ArrayList<>();

    public void save(Order order) {
        order.setId((long) (database.size() + 1));

        database.add(order);
    }

    public List<Order> findAll() {
        return database;
    }
}
