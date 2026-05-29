package com.example.carrito.carritof.service;

public class RegularPricingStrategy implements PricingStrategy {
    @Override
    public double calculateTotal(double baseTotal) {
        return baseTotal; // No discounts or additional charges
    }
}