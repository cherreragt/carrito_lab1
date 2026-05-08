package com.example.carrito.carritof.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Carritof API",
                version = "1.0.0",
                description = "API REST monolítica para carrito de compras con Spring Boot, H2 y Lombok",
                contact = @Contact(name = "UMG"),
                license = @License(name = "Proprietary")
        )
)
public class OpenApiConfig {
}