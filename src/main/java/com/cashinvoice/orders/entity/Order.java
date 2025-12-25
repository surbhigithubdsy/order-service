package com.cashinvoice.orders.entity;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Order {

	private String orderId;
	private String customerId;
	private String product;
	private double amount;
	private LocalDateTime createdAt;
}