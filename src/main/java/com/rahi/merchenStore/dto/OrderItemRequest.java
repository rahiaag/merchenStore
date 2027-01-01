package com.rahi.merchenStore.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequest {
    @NotNull(message="Product id is required")
    private String productId;
    @NotNull(message="Quantity is required")
    @Min(value=1,message="Quantity must be 1 or greater than 1")
    private Integer quantity;

}
