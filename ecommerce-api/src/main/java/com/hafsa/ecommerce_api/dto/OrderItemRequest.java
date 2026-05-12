package com.hafsa.ecommerce_api.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class OrderItemRequest {
    @NotNull
    private Long productId;

    @NotNull @Min(1)
    private Integer quantity;
}