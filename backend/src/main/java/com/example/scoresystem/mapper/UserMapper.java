package com.example.scoresystem.mapper;

import com.example.scoresystem.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户 Mapper
 */
public interface UserMapper {

    /** 按用户名查询（登录用） */
    User selectByUsername(@Param("username") String username);

    /** 按角色分页查询用户，支持姓名/学号模糊检索 */
    List<User> selectByRole(@Param("role") String role,
                            @Param("keyword") String keyword,
                            @Param("offset") int offset,
                            @Param("limit") int limit);

    long countByRole(@Param("role") String role, @Param("keyword") String keyword);

    User selectById(@Param("id") Long id);

    int insert(User user);

    int update(User user);

    int deleteById(@Param("id") Long id);

    /** 教师列表（用于课程下拉） */
    List<User> selectTeachers();
}
