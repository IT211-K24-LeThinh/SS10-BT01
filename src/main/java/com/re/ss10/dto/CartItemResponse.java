package com.re.ss10.dto;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class CartItemResponse {
    private String userId;
    private String productId;
    private int quantity;
}
