package com.zestrova.user.service;

import com.zestrova.user.dto.AuthResponse;
import com.zestrova.user.dto.LoginRequest;
import com.zestrova.user.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}