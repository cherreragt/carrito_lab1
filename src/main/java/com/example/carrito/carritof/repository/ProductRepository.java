package com.example.carrito.carritof.repository;

import com.example.carrito.carritof.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}