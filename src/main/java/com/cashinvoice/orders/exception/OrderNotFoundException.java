package com.cashinvoice.orders.exception;

public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(String orderId) {
        super("Order not found with id: " + orderId);
    }
}
