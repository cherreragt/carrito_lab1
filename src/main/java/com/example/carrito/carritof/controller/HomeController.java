package com.example.carrito.carritof.controller;

import com.example.carrito.carritof.dto.AddCartItemRequest;
import com.example.carrito.carritof.dto.CartItemResponse;
import com.example.carrito.carritof.dto.CartResponse;
import com.example.carrito.carritof.dto.ProductRequest;
import com.example.carrito.carritof.dto.ProductResponse;
import com.example.carrito.carritof.entity.Cart;
import com.example.carrito.carritof.entity.CartItem;
import com.example.carrito.carritof.entity.Product;
import com.example.carrito.carritof.service.ProductCatalogService;
import com.example.carrito.carritof.service.ShoppingCartService;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Carrito", description = "Operaciones REST para productos y carrito")
public class HomeController {

    private final ProductCatalogService productCatalogService;
    private final ShoppingCartService shoppingCartService;

    @GetMapping("/products")
    @Operation(summary = "Listar productos", description = "Devuelve el catálogo completo de productos")
    @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente")
    public List<ProductResponse> listProducts() {
        return productCatalogService.findAll().stream()
                .map(this::toProductResponse)
                .collect(Collectors.toList());
    }

    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear producto", description = "Agrega un producto nuevo al catálogo")
    @ApiResponse(responseCode = "201", description = "Producto creado correctamente")
    public ProductResponse createProduct(@RequestBody ProductRequest request) {
        Product product = productCatalogService.createProduct(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getStock());
        return toProductResponse(product);
    }

    @GetMapping("/cart")
    @Operation(summary = "Ver carrito", description = "Obtiene el carrito actual con sus items y total")
    @ApiResponse(responseCode = "200", description = "Carrito obtenido correctamente")
    public CartResponse currentCart() {
        return toCartResponse(shoppingCartService.getCurrentCart());
    }

    @PostMapping("/cart/items")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Agregar item al carrito", description = "Agrega un producto al carrito con la cantidad indicada")
    @ApiResponse(responseCode = "201", description = "Item agregado correctamente")
    public CartResponse addToCart(@RequestBody AddCartItemRequest request) {
        shoppingCartService.addProduct(request.getProductId(), request.getQuantity());
        return toCartResponse(shoppingCartService.getCurrentCart());
    }

    @DeleteMapping("/cart/items/{itemId}")
    @Operation(summary = "Eliminar item", description = "Elimina un item específico del carrito")
    @ApiResponse(responseCode = "200", description = "Item eliminado correctamente")
    public CartResponse removeItem(@PathVariable Long itemId) {
        shoppingCartService.removeItem(itemId);
        return toCartResponse(shoppingCartService.getCurrentCart());
    }

    @DeleteMapping("/cart")
    @Operation(summary = "Vaciar carrito", description = "Elimina todos los items del carrito actual")
    @ApiResponse(responseCode = "200", description = "Carrito vaciado correctamente")
    public CartResponse clearCart() {
        shoppingCartService.clearCart();
        return toCartResponse(shoppingCartService.getCurrentCart());
    }

    private ProductResponse toProductResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setStock(product.getStock());
        return response;
    }

    private CartResponse toCartResponse(Cart cart) {
        CartResponse response = new CartResponse();
        response.setId(cart.getId());
        response.setCreatedAt(cart.getCreatedAt());
        response.setTotal(cart.getTotal());
        response.setItemCount(cart.getItemCount());
        response.setItems(cart.getItems().stream()
                .map(this::toCartItemResponse)
                .collect(Collectors.toList()));
        return response;
    }

    private CartItemResponse toCartItemResponse(CartItem item) {
        CartItemResponse response = new CartItemResponse();
        response.setId(item.getId());
        response.setProductId(item.getProduct().getId());
        response.setProductName(item.getProduct().getName());
        response.setQuantity(item.getQuantity());
        response.setUnitPrice(item.getUnitPrice());
        response.setSubtotal(item.getSubtotal());
        return response;
    }
}