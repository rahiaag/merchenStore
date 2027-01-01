package com.rahi.merchenStore.services;

import com.rahi.merchenStore.dto.OrderItemRequest;
import com.rahi.merchenStore.dto.OrderRequest;
import com.rahi.merchenStore.entity.Order;
import com.rahi.merchenStore.entity.OrderItem;
import com.rahi.merchenStore.entity.Product;
import com.rahi.merchenStore.repositories.OrderRepository;
import com.rahi.merchenStore.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor

public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;


    public Order createOrder(OrderRequest orderRequest){
        List<OrderItem> orderItems=new ArrayList<>();
        BigDecimal totalPrice= BigDecimal.ZERO;
        Order order=new Order();
        order.setCustomerName(orderRequest.getCustomerName());
        order.setCustomerEmail(orderRequest.getCustomerEmail());
        order.setStatus("Confirmed");

        for (OrderItemRequest itemRequest:orderRequest.getItems()){
            Product product=productRepository.findById(itemRequest.getProductId()).orElseThrow(()->new RuntimeException("Product not found"));

        // Check the Product Stock
            if (product.getStockQuantity()<itemRequest.getQuantity()) {
                throw new RuntimeException("Not Enough Stock");
            }

        // Calculate Total Price
            BigDecimal priceOfItem=product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            totalPrice=totalPrice.add(priceOfItem);

        // Update the product table with latest stock quantity
            product.setStockQuantity(product.getStockQuantity()-itemRequest.getQuantity());

            productRepository.save(product);

            //Builder Patter to make obj
            OrderItem orderItem=OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .priceAtPurchase(product.getPrice())
                    .build();

            orderItems.add(orderItem);
        }
        order.setTotalPrice(totalPrice);
        order.setOrderItems(orderItems);
        return orderRepository.save(order);
    }
}
