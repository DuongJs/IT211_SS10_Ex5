package com.example.b5.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private String orderCode;
    private Double amount;
}
