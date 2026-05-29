package com.example.carrito.carritof.service;

import com.example.carrito.carritof.entity.Cart;
import com.example.carrito.carritof.repository.CartRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ShoppingCartService {

    private final CartRepository cartRepository;
    private final ProductCatalogService productCatalogService;
    @Setter
    private PricingStrategy pricingStrategy = new RegularPricingStrategy(); // Default strategy

    public Cart getCurrentCart() {
        Cart cart = findOrCreateCart(); // Example method to fetch the current cart
        double baseTotal = cart.getItems().stream()
                .mapToDouble(item -> item.getQuantity() * item.getProduct().getPrice().intValue())
                .sum();
        cart.setTotal(pricingStrategy.calculateTotal(baseTotal));
        return cart;
    }

    /*@Transactional
    public Cart getCurrentCart() {
        return findOrCreateCart();
    }*/

    @Transactional
    public void addProduct(Long productId, int quantity) {
        Cart cart = findOrCreateCart();
        cart.addItem(productCatalogService.findById(productId), Math.max(quantity, 1));
        cartRepository.save(cart);
    }

    @Transactional
    public void removeItem(Long itemId) {
        Cart cart = findOrCreateCart();
        cart.removeItem(itemId);
        cartRepository.save(cart);
    }

    @Transactional
    public void clearCart() {
        Cart cart = findOrCreateCart();
        cart.clear();
        cartRepository.save(cart);
    }

    private Cart findOrCreateCart() {
        Optional<Cart> existingCart = cartRepository.findFirstByOrderByCreatedAtDesc();
        if (existingCart.isPresent()) {
            return existingCart.get();
        }

        return cartRepository.save(new Cart());
    }
}