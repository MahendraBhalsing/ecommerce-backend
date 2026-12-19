package com.mahendra.ecommerce.service;

import com.mahendra.ecommerce.dto.request.AddToCartRequest;
import com.mahendra.ecommerce.dto.response.CartResponse;

public interface CartService {
    CartResponse getCart(String email);
    CartResponse addItem(String email, AddToCartRequest request);
    CartResponse updateItemQuantity(String email, Long cartItemId, int quantity);
    CartResponse removeItem(String email, Long cartItemId);
}
