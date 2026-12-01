package com.example.orderservice;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderResponse createOrder(
            @RequestParam int userId,
            @RequestParam int productId,
            @RequestParam int quantity) {
        return orderService.createOrder(userId, productId, quantity);
    }
}
