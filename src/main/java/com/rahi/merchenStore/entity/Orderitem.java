package com.rahi.merchenStore.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder

public class Orderitem {

        private Long id;
        @NotBlank(message="Product Name is Required")

        private Integer quantity;
        private BigDecimal priceAtPurchase;
}
