package com.rahi.merchenStore.entity;
import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder

public class Product {
        private Long id;
        @NotBlank (message="Product Name is Required")

        private String name;
        private String description;
        private String category;
        @NotNull(message="price cannot be 0")
        private BigDecimal price;
        private Integer stockQuantity;
        //@JsonIgnore
    private List<Orderitem> orderItems;
    }

