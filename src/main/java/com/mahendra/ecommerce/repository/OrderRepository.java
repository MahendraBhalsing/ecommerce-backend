package com.mahendra.ecommerce.repository;

import com.mahendra.ecommerce.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
    java.util.List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);
}
