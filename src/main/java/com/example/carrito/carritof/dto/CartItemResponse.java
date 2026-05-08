package com.example.carrito.carritof.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class CartItemResponse {

    private Long id;
    private Long productId;
    private String productName;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal subtotal;
}