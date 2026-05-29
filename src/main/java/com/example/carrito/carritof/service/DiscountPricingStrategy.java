package com.example.carrito.carritof.service;

public class DiscountPricingStrategy implements PricingStrategy {
    private final double discountRate;

    public DiscountPricingStrategy(double discountRate) {
        this.discountRate = discountRate;
    }

    @Override
    public double calculateTotal(double baseTotal) {
        return baseTotal - (baseTotal * discountRate);
    }
}