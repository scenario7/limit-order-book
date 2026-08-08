package com.kevinthomas.limitorderbook.model;

import java.math.BigDecimal;

public class Order {
    private final long id;
    private final OrderType orderType;
    private final OrderSide orderSide;
    private final long quantity;
    private long remainingQuantity;
    private final BigDecimal price;
    private final long timestamp;

    public Order(long id, OrderType orderType, OrderSide orderSide, long quantity, BigDecimal price, long timestamp) {
        this.id = id;
        this.orderType = orderType;
        this.orderSide = orderSide;
        this.quantity = quantity;
        this.price = price;
        this.timestamp = timestamp;
        this.remainingQuantity = quantity;
    }

    public long getId() {
        return id;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public OrderSide getOrderSide() {
        return orderSide;
    }

    public long getQuantity() {
        return quantity;
    }

    public long getRemainingQuantity() {
        return remainingQuantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void fillOrder(long quantity){
        this.remainingQuantity -= quantity;
    }

    public Boolean isFilled(){
        return remainingQuantity == 0;
    }
}