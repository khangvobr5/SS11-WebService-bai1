package com.example.demo.bai1.logistics;


import org.springframework.stereotype.Component; // Thêm dòng import này

@Component // <-- BẮT BUỘC PHẢI THÊM DÒNG NÀY
public class ShippingFeeCalculator {

    public double calculateFee(double weightKg, double distanceKm) {
        if (weightKg <= 0 || distanceKm <= 0) {
            throw new IllegalArgumentException("Weight and distance must be positive");
        }
        // ... giữ nguyên phần code tính toán đã sửa ở câu trước ...
        double weightFee = 0;
        if (weightKg <= 1) {
            weightFee = 50000;
        } else {
            weightFee = 50000 + (Math.ceil(weightKg - 1) * 10000);
        }

        double distanceFee = 0;
        if (distanceKm < 10) {
            distanceFee = 0;
        } else if (distanceKm < 50) {
            distanceFee = (distanceKm - 10) * 5000;
        } else {
            distanceFee = (40 * 5000) + ((distanceKm - 50) * 4000);
        }

        return weightFee + distanceFee;
    }
}