package com.bai5.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    public String createOrder() {
        throw new RuntimeException("Đứt kết nối DB");
    }
}