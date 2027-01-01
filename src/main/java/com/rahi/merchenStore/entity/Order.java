package com.rahi.merchenStore.entity;
import jakarta.validation.constraints.*;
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

    private Long id;
    private String customerName;
    private String customerEmail;
    private String status;
    @NotBlank(message="Product Name is Required")
    private BigDecimal totalPrice;
    private LocalDateTime createdAt;
    private List<Orderitem> orderItems;
}
