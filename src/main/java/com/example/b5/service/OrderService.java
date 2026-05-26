package com.example.b5.service;

import com.example.b5.entity.Order;
import com.example.b5.dto.OrderRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private InventoryService inventoryService;

    public Order checkout(OrderRequest request) {
        log.info("Khởi tạo đơn hàng: {}", request.getOrderCode());
        Order order = Order.builder()
                .orderCode(request.getOrderCode())
                .totalAmount(request.getAmount())
                .status("PENDING")
                .build();

        paymentService.processPayment(order);
        inventoryService.deductInventory(order);

        order.setStatus("SUCCESS");
        log.info("Đơn hàng {} hoàn tất.", order.getOrderCode());
        return order;
    }
}
