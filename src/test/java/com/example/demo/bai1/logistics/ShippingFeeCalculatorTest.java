package com.example.demo.bai1.logistics;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    @Test
    void testWeightLessThanOneKgAndDistanceLessThanTenKm() {
        double fee = calculator.calculateFee(0.8, 5.5);
        assertThat(fee).isEqualTo(50000.0);
    }

    @Test
    void testWeightIntegerGreaterThanOneKgAndDistanceBetweenTenAndFiftyKm() {

        double fee = calculator.calculateFee(3.0, 20.0);
        assertThat(fee).isEqualTo(120000.0);
    }

    @Test
    void testWeightFractionAndDistanceGreaterThanFiftyKm() {

        double fee = calculator.calculateFee(1.5, 60.0);
        assertThat(fee).isEqualTo(300000.0);
    }

    @Test
    void testDistanceExactlyTenKmAndFiftyKm() {
        double feeAt10Km = calculator.calculateFee(1.0, 10.0);
        assertThat(feeAt10Km).isEqualTo(50000.0);

        double feeAt50Km = calculator.calculateFee(1.0, 50.0);
        assertThat(feeAt50Km).isEqualTo(250000.0);
    }

    @Test
    void testInvalidInputThrowsException() {
       
        assertThatThrownBy(() -> calculator.calculateFee(0, 10.0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Weight and distance must be positive");

        assertThatThrownBy(() -> calculator.calculateFee(2.0, -1.0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Weight and distance must be positive");
    }
}