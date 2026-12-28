package com.example.scoresystem.service;

import com.example.scoresystem.dto.LoginRequest;
import com.example.scoresystem.dto.LoginVO;

/**
 * 认证服务
 */
public interface AuthService {

    LoginVO login(LoginRequest request);

    void logout(String token);
}
