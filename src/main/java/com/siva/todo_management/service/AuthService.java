package com.siva.todo_management.service;

import com.siva.todo_management.dto.JwtAuthResponse;
import com.siva.todo_management.dto.LoginDto;
import com.siva.todo_management.dto.RegisterDto;

public interface AuthService {

    String register(RegisterDto registerDto);

//    String register(RegisterDto registerDto);

    JwtAuthResponse  login(LoginDto loginDto);
}
