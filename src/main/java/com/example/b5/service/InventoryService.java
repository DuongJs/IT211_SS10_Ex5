package com.example.b5.service;

import com.example.b5.entity.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

    public void deductInventory(Order order) {
        log.info("Bắt đầu trừ kho cho đơn hàng: {}", order.getOrderCode());
        // Chủ động ném ngoại lệ theo yêu cầu
        throw new RuntimeException("Inventory Update Failed");
    }
}
