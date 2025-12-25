package com.cashinvoice.orders.serviceImpl;


import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cashinvoice.orders.dto.CreateOrderRequest;
import com.cashinvoice.orders.entity.Order;
import com.cashinvoice.orders.exception.OrderNotFoundException;
import com.cashinvoice.orders.repository.OrderRepository;
import com.cashinvoice.orders.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

	@Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public String createOrder(CreateOrderRequest request) {

        String orderId = UUID.randomUUID().toString();

        Order order = new Order();
        order.setOrderId(orderId);
        order.setCustomerId(request.getCustomerId());
        order.setProduct(request.getProduct());
        order.setAmount(request.getAmount());
        order.setCreatedAt(LocalDateTime.now());

        orderRepository.save(order);
        
        writeOrderToFile(order);

        log.info("Order created successfully. OrderId={}", orderId);

        return orderId;
    }

    @Override
    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    @Override
    public List<Order> getOrdersByCustomer(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
    
    private void writeOrderToFile(Order order) {
        try {
            Path dir = Path.of("input/orders");
            Files.createDirectories(dir);

            Path filePath = dir.resolve("order-" + order.getOrderId() + ".json");
            objectMapper.writeValue(filePath.toFile(), order);

            log.info("Order written to file: {}", filePath);
        } catch (Exception e) {
            log.error("Failed to write order file", e);
        }
    }
}
