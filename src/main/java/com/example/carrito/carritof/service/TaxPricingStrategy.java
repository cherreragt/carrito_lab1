package com.example.carrito.carritof.service;

public class TaxPricingStrategy implements PricingStrategy {
    private final double taxRate;

    public TaxPricingStrategy(double taxRate) {
        this.taxRate = taxRate;
    }

    @Override
    public double calculateTotal(double baseTotal) {
        return baseTotal + (baseTotal * taxRate);
    }
}