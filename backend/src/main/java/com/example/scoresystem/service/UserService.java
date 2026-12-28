package com.example.scoresystem.service;

import com.example.scoresystem.dto.PageResult;
import com.example.scoresystem.entity.User;

import java.util.List;

/**
 * 用户管理服务
 */
public interface UserService {

    PageResult<User> pageUsers(String role, String keyword, int page, int size);

    List<User> listTeachers();

    User getById(Long id);

    void save(User user);

    void update(User user);

    void delete(Long id);
}
