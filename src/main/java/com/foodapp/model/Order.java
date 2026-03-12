package com.foodapp.model;

public class Order {

    private int orderId;
    private String foodName;
    private int quantity;

    public Order() {}

    public Order(int orderId, String foodName, int quantity) {
        this.orderId = orderId;
        this.foodName = foodName;
        this.quantity = quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getFoodName() {
        return foodName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}