package com.example.demo.bai1.controller;

import com.example.demo.bai1.dto.ShippingRequest;
import com.example.demo.bai1.logistics.ShippingFeeCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shipping")
public class ShippingController {

    @Autowired
    private ShippingFeeCalculator calculator;

    // Phải là @PostMapping thì Postman chọn POST mới chạy được
    @PostMapping("/calculate")
    public ResponseEntity<Double> calculate(@RequestBody ShippingRequest request) {
        double fee = calculator.calculateFee(request.getWeightKg(), request.getDistanceKm());
        return ResponseEntity.ok(fee);
    }
}