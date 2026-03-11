package com.ordersystem.model;

public class Order {

    private Long id;
    private String product;
    private String status;

    public Order() {}

    public Order(String product) {
        this.product = product;
        this.status = "CREATED";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProduct() {
        return this.product;
    }

    public String getStatus() {
        return this.status;
    }
}
