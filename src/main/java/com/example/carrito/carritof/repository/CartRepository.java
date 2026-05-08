package com.example.carrito.carritof.repository;

import com.example.carrito.carritof.entity.Cart;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findFirstByOrderByCreatedAtDesc();
}