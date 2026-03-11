package com.ordersystem.model;

public class Order {

    private Long id;
    private String product;
    private String status;

    public Order() {
        this.status = "CREATED";
    }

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

    public void setProduct(String product) {
        this.product = product;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.product = status;
    }
}
