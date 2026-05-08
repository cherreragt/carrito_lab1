package com.example.carrito.carritof.bootstrap;

import com.example.carrito.carritof.entity.Product;
import com.example.carrito.carritof.repository.ProductRepository;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) {
            return;
        }

        productRepository.save(Product.builder()
                .name("Laptop Pro 14")
                .description("Equipo portátil para productividad y ventas")
                .price(new BigDecimal("8999.00"))
                .stock(12)
                .build());

        productRepository.save(Product.builder()
                .name("Mouse Inalámbrico")
                .description("Accesorio compacto para trabajo diario")
                .price(new BigDecimal("249.00"))
                .stock(40)
                .build());

        productRepository.save(Product.builder()
                .name("Teclado Mecánico")
                .description("Teclado con retroiluminación y respuesta rápida")
                .price(new BigDecimal("799.00"))
                .stock(18)
                .build());
    }
}