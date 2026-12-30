package com.rahi.merchenStore.entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
public class Order {
    private String status;
    @NotBlank(message="Product Name is Required")
    private BigDecimal totalPrice;
    private LocalDateTime createdAt;
    private List<Orderitem> orderItems;
}
