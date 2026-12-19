package com.mahendra.ecommerce.controller;

import com.mahendra.ecommerce.dto.request.AddToCartRequest;
import com.mahendra.ecommerce.dto.request.UpdateCartItemRequest;
import com.mahendra.ecommerce.dto.response.CartResponse;
import com.mahendra.ecommerce.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<CartResponse> getCart(Authentication authentication) {
        return ResponseEntity.ok(cartService.getCart(authentication.getName()));
    }

    @PostMapping("/items")
    public ResponseEntity<CartResponse> addItem(Authentication authentication,
                                                @Valid @RequestBody AddToCartRequest request) {
        return ResponseEntity.ok(cartService.addItem(authentication.getName(), request));
    }

    @PutMapping("/items/{cartItemId}")
    public ResponseEntity<CartResponse> updateItem(Authentication authentication,
                                                   @PathVariable Long cartItemId,
                                                   @Valid @RequestBody UpdateCartItemRequest request) {
        return ResponseEntity.ok(cartService.updateItemQuantity(
                authentication.getName(), cartItemId, request.getQuantity()));
    }

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<CartResponse> removeItem(Authentication authentication,
                                                   @PathVariable Long cartItemId) {
        return ResponseEntity.ok(cartService.removeItem(authentication.getName(), cartItemId));
    }
}
