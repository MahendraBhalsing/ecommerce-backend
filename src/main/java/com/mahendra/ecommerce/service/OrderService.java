package com.mahendra.ecommerce.service;

import com.mahendra.ecommerce.dto.response.OrderResponse;
import java.util.List;

public interface OrderService {
    OrderResponse placeOrder(String email);
    List<OrderResponse> myOrders(String email);
    OrderResponse getOrder(String email, Long orderId);
}
