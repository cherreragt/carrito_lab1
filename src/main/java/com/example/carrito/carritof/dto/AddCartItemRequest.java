package com.example.carrito.carritof.dto;

import lombok.Data;

@Data
public class AddCartItemRequest {

    private Long productId;
    private Integer quantity = 1;
}