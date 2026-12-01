package com.example.orderservice;

public record OrderResponse(
        int orderId,
        int userId,
        String customerName,
        int productId,
        String productName,
        int quantity,
        double totalAmount) {}
