package com.arasmo.carrentalsales.carrentalsales_service.service;

import com.arasmo.carrentalsales.carrentalsales_service.dto.JwtResponse;
import com.arasmo.carrentalsales.carrentalsales_service.dto.RegisterRequest;

public interface UserService {

    JwtResponse register(RegisterRequest request);
    JwtResponse login(RegisterRequest request);
    
} 
