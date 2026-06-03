package com.re.ss10.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemRequest {
    @NotBlank(message = "User Id ko được để trống")
    private String userId;
    @NotBlank(message = "Product Id ko được để trống")
    private String productId;
    @Min(value = 1, message = "Số lượng sản phẩm phải > 0")
    private int quantity;
}






