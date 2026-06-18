package com.todolist.backend.service;

import com.todolist.backend.dto.LoginRequest;
import com.todolist.backend.dto.RegisterRequest;
import com.todolist.backend.entity.User;
import com.todolist.backend.dto.AuthResponse;


public interface AuthService {

    User register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}