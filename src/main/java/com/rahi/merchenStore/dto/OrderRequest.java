package com.rahi.merchenStore.dto;


import com.rahi.merchenStore.entity.OrderItem;
import jakarta.validation.*;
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
public class OrderRequest {
    @NotBlank(message="Customer Name is Required")
    private String customerName;
    @NotBlank(message="Customer Email is Required")
    @Email(message="Enter the valid Email")
    private String customerEmail;
    @Valid
    @NotEmpty(message="Order must contain atleast 1 Item")
    private List<OrderItemRequest>items;
}
