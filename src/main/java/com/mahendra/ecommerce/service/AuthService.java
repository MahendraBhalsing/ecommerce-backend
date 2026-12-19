package com.mahendra.ecommerce.service;

import com.mahendra.ecommerce.dto.request.LoginRequest;
import com.mahendra.ecommerce.dto.request.RegisterRequest;
import com.mahendra.ecommerce.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
