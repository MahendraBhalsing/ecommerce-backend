package com.mahendra.ecommerce.service.impl;

import com.mahendra.ecommerce.dto.request.AddToCartRequest;
import com.mahendra.ecommerce.dto.response.CartItemResponse;
import com.mahendra.ecommerce.dto.response.CartResponse;
import com.mahendra.ecommerce.entity.Cart;
import com.mahendra.ecommerce.entity.CartItem;
import com.mahendra.ecommerce.entity.Product;
import com.mahendra.ecommerce.entity.User;
import com.mahendra.ecommerce.exception.BadRequestException;
import com.mahendra.ecommerce.exception.ResourceNotFoundException;
import com.mahendra.ecommerce.repository.CartRepository;
import com.mahendra.ecommerce.repository.ProductRepository;
import com.mahendra.ecommerce.repository.UserRepository;
import com.mahendra.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional // may create an empty cart on first access
    public CartResponse getCart(String email) {
        return toResponse(getOrCreateCart(email));
    }

    @Override
    @Transactional
    public CartResponse addItem(String email, AddToCartRequest request) {
        Cart cart = getOrCreateCart(email);
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + request.getProductId()));
        CartItem existing = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(product.getId()))
                .findFirst().orElse(null);
        int newQty = request.getQuantity() + (existing != null ? existing.getQuantity() : 0);
        if (newQty > product.getStock()) {
            throw new BadRequestException("Only " + product.getStock() + " units in stock for " + product.getName());
        }
        if (existing != null) {
            existing.setQuantity(newQty);
        } else {
            cart.getItems().add(CartItem.builder()
                    .cart(cart).product(product).quantity(request.getQuantity()).build());
        }
        return toResponse(cartRepository.save(cart));
    }

    @Override
    @Transactional
    public CartResponse updateItemQuantity(String email, Long cartItemId, int quantity) {
        Cart cart = getOrCreateCart(email);
        CartItem item = findItem(cart, cartItemId);
        if (quantity > item.getProduct().getStock()) {
            throw new BadRequestException("Only " + item.getProduct().getStock() + " units in stock");
        }
        item.setQuantity(quantity);
        return toResponse(cartRepository.save(cart));
    }

    @Override
    @Transactional
    public CartResponse removeItem(String email, Long cartItemId) {
        Cart cart = getOrCreateCart(email);
        cart.getItems().remove(findItem(cart, cartItemId));
        return toResponse(cartRepository.save(cart));
    }

    private CartItem findItem(Cart cart, Long cartItemId) {
        return cart.getItems().stream()
                .filter(i -> i.getId().equals(cartItemId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found: " + cartItemId));
    }

    // Package-private helper reused by OrderServiceImpl via its own copy of the logic.
    private Cart getOrCreateCart(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
        return cartRepository.findByUserId(user.getId())
                .orElseGet(() -> cartRepository.save(Cart.builder().user(user).build()));
    }

    private CartResponse toResponse(Cart cart) {
        var items = cart.getItems().stream().map(CartItemResponse::from).collect(Collectors.toList());
        BigDecimal total = items.stream().map(CartItemResponse::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return CartResponse.builder().id(cart.getId()).items(items).totalAmount(total).build();
    }
}
