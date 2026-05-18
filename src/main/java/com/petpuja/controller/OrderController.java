package com.petpuja.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.petpuja.dto.OrderRequestDto;
import com.petpuja.entity.OrderItem;
import com.petpuja.entity.Orders;
import com.petpuja.service.OrderService;

@RestController
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("user/place-order")
    public String placeOrder(
            @RequestBody OrderRequestDto orderRequestDto) {

        return orderService.placeOrder(orderRequestDto);
    }

    @GetMapping("/owner/order")
    public ResponseEntity<List<Orders>> getOrderDetails(
            Authentication auth) {

        return orderService.getOwnerOrders(auth.getName());
    }

    @GetMapping("/owner/order-details/{order_id}")
    public ResponseEntity<List<OrderItem>> getOrderDetailsById(
            @PathVariable("order_id") Integer orderId) {

        return orderService.getOrderDetailsById(orderId);
    }
}