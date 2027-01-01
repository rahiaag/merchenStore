package com.rahi.merchenStore.controllers;

import com.rahi.merchenStore.dto.OrderRequest;
import com.rahi.merchenStore.entity.Order;
import com.rahi.merchenStore.services.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("./api/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public Order createOrder(@Valid @RequestBody OrderRequest orderRequest){
        return orderService.createOrder(orderRequest);
    }

    // Get all Order
    @GetMapping
    public List<Order> getAllOrders(){
        // TODO: to be implemented
        return null;
    }
    // Get order by id
    @GetMapping
    public void GetOrderByID(){
        // TODO: to be implemented
    }
}
