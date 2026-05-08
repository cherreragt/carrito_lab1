package com.example.carrito.carritof.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class CartResponse {

    private Long id;
    private LocalDateTime createdAt;
    private List<CartItemResponse> items;
    private BigDecimal total;
    private Integer itemCount;
}