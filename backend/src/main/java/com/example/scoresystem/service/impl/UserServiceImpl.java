package com.example.scoresystem.service.impl;

import com.example.scoresystem.dto.PageResult;
import com.example.scoresystem.entity.User;
import com.example.scoresystem.mapper.UserMapper;
import com.example.scoresystem.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public PageResult<User> pageUsers(String role, String keyword, int page, int size) {
        int offset = (page - 1) * size;
        List<User> records = userMapper.selectByRole(role, keyword, offset, size);
        long total = userMapper.countByRole(role, keyword);
        return new PageResult<>(total, records);
    }

    @Override
    public List<User> listTeachers() {
        return userMapper.selectTeachers();
    }

    @Override
    public User getById(Long id) {
        return userMapper.selectById(id);
    }

    @Override
    public void save(User user) {
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword("123456");
        }
        userMapper.insert(user);
    }

    @Override
    public void update(User user) {
        userMapper.update(user);
    }

    @Override
    public void delete(Long id) {
        userMapper.deleteById(id);
    }
}
