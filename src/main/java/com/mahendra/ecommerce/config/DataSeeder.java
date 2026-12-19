package com.mahendra.ecommerce.config;

import com.mahendra.ecommerce.entity.*;
import com.mahendra.ecommerce.repository.CategoryRepository;
import com.mahendra.ecommerce.repository.ProductRepository;
import com.mahendra.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Set;

/**
 * Seeds sample data on first run so the API is demo-ready immediately.
 * Admin credentials come from env vars (ADMIN_EMAIL / ADMIN_PASSWORD);
 * the defaults in application.yml are for local dev only - change them anywhere real.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        seedAdmin();
        seedCatalog();
    }

    private void seedAdmin() {
        if (userRepository.existsByEmail(adminEmail)) return;
        User admin = User.builder()
                .name("Mahendra Bhalsing (Admin)")
                .email(adminEmail)
                .password(passwordEncoder.encode(adminPassword))
                .roles(Set.of(Role.USER, Role.ADMIN))
                .build();
        admin.setCart(Cart.builder().user(admin).build());
        userRepository.save(admin);
        log.info("Seeded admin user: {}", adminEmail);
    }

    private void seedCatalog() {
        if (productRepository.count() > 0) return;
        Category electronics = categoryRepository.save(Category.builder()
                .name("Electronics").description("Gadgets and accessories").build());
        Category books = categoryRepository.save(Category.builder()
                .name("Books").description("Programming and tech books").build());
        Category fashion = categoryRepository.save(Category.builder()
                .name("Fashion").description("Clothing and wearables").build());

        productRepository.saveAll(java.util.List.of(
                Product.builder().name("Wireless Headphones").description("Bluetooth 5.3, 40h battery")
                        .price(new BigDecimal("2999.00")).stock(50).category(electronics).build(),
                Product.builder().name("Mechanical Keyboard").description("Hot-swappable switches, RGB")
                        .price(new BigDecimal("4499.00")).stock(30).category(electronics).build(),
                Product.builder().name("Effective Java").description("Joshua Bloch - must-read for Java devs")
                        .price(new BigDecimal("899.00")).stock(100).category(books).build(),
                Product.builder().name("Spring in Action").description("Craig Walls - Spring Boot guide")
                        .price(new BigDecimal("1299.00")).stock(60).category(books).build(),
                Product.builder().name("Java Developer Hoodie").description("Coffee first, code later")
                        .price(new BigDecimal("1499.00")).stock(40).category(fashion).build()
        ));
        log.info("Seeded sample categories and products");
    }
}
