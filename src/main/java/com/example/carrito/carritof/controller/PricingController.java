package com.example.carrito.carritof.controller;

import com.example.carrito.carritof.service.DiscountPricingStrategy;
import com.example.carrito.carritof.service.ShoppingCartService;
import com.example.carrito.carritof.service.TaxPricingStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class PricingController {
    private final ShoppingCartService shoppingCartService;

    @PostMapping("/strategy/discount")
    public void applyDiscountStrategy(@RequestParam double discountRate) {
        shoppingCartService.setPricingStrategy(new DiscountPricingStrategy(discountRate));
    }

    @PostMapping("/strategy/tax")
    public void applyTaxStrategy(@RequestParam double taxRate) {
        shoppingCartService.setPricingStrategy(new TaxPricingStrategy(taxRate));
    }
}
