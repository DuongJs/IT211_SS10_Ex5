package com.example.b5.service;

import com.example.b5.entity.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    public void processPayment(Order order) {
        log.info("Thanh toán thành công cho đơn hàng: {}, số tiền: {}", order.getOrderCode(), order.getTotalAmount());
    }
}
