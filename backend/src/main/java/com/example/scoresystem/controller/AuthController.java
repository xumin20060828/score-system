package com.example.scoresystem.controller;

import com.example.scoresystem.common.LoginUser;
import com.example.scoresystem.common.Result;
import com.example.scoresystem.dto.LoginRequest;
import com.example.scoresystem.dto.LoginVO;
import com.example.scoresystem.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

/**
 * 登录 / 登出
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginRequest request) {
        return Result.success(authService.login(request));
    }

    @PostMapping("/logout")
    public Result<Void> logout(HttpServletRequest request) {
        authService.logout(request.getHeader("Authorization"));
        return Result.success();
    }

    @GetMapping("/me")
    public Result<LoginUser> me() {
        return Result.success(LoginUser.get());
    }
}
