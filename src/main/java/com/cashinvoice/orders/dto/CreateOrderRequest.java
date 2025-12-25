package com.cashinvoice.orders.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateOrderRequest {

	@NotBlank(message = "customerId must not be null or empty")
    private String customerId;

    @NotBlank(message = "product must not be null or empty")
    private String product;

    @NotNull(message = "amount must not be null")
    @Positive(message = "amount must be greater than 0")
    private Double amount;
    
}