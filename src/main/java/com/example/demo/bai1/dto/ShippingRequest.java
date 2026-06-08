package com.example.demo.bai1.dto;

import lombok.Data;

@Data
public class ShippingRequest {
    private double weightKg;
    private double distanceKm;
}