package com.cashinvoice.orders.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cashinvoice.orders.dto.CreateOrderRequest;
import com.cashinvoice.orders.dto.CreateOrderResponse;
import com.cashinvoice.orders.entity.Order;
import com.cashinvoice.orders.service.OrderService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")

public class OrderController {

	private final OrderService orderService;

	@PostMapping
	public ResponseEntity<CreateOrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {

		String orderId = orderService.createOrder(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(new CreateOrderResponse(orderId, "CREATED"));
	}

	@GetMapping("/{orderId}")
	public ResponseEntity<Order> getOrderById(@PathVariable String orderId) {

		Order order = orderService.getOrderById(orderId);
		return ResponseEntity.ok(order);
	}

	@GetMapping
	public ResponseEntity<List<Order>> getOrdersByCustomer(@RequestParam String customerId) {

		List<Order> orders = orderService.getOrdersByCustomer(customerId);
		return ResponseEntity.ok(orders);
	}
}
