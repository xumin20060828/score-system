package com.example.scoresystem.service.impl;

import com.example.scoresystem.common.LoginUser;
import com.example.scoresystem.common.TokenUtil;
import com.example.scoresystem.dto.LoginRequest;
import com.example.scoresystem.dto.LoginVO;
import com.example.scoresystem.entity.User;
import com.example.scoresystem.mapper.UserMapper;
import com.example.scoresystem.service.AuthService;
import org.springframework.stereotype.Service;

/**
 * 认证服务实现
 */
@Service
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;

    public AuthServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public LoginVO login(LoginRequest request) {
        if (request.getUsername() == null || request.getPassword() == null) {
            throw new RuntimeException("用户名或密码不能为空");
        }
        User user = userMapper.selectByUsername(request.getUsername().trim());
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        LoginUser loginUser = new LoginUser(user.getId(), user.getUsername(), user.getRealName(),
                user.getRole(), user.getClassId());
        String token = TokenUtil.createToken(loginUser);
        return new LoginVO(token, user.getId(), user.getUsername(), user.getRealName(),
                user.getRole(), user.getClassId());
    }

    @Override
    public void logout(String token) {
        TokenUtil.remove(token);
    }
}
