package com.example.b5.controller;

import com.example.b5.dto.OrderRequest;
import com.example.b5.entity.Order;
import com.example.b5.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(@RequestBody OrderRequest request) {
        Order order = orderService.checkout(request);
        return ResponseEntity.ok(order);
    }
}
