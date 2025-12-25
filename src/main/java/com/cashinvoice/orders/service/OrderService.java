package com.cashinvoice.orders.service;

import java.util.List;

import com.cashinvoice.orders.dto.CreateOrderRequest;
import com.cashinvoice.orders.entity.Order;

public interface OrderService {

    String createOrder(CreateOrderRequest request);

    Order getOrderById(String orderId);

    List<Order> getOrdersByCustomer(String customerId);
}
