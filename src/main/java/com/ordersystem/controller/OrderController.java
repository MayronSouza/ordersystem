package com.ordersystem.controller;

import com.ordersystem.model.Order;
import com.ordersystem.service.OrderService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderController {

    private OrderService service = new OrderService();

    @POST
    public Order create(Order order) {

        return service.createOrder(order);
    }
}
