package com.example.scoresystem.dto;

/**
 * 登录返回信息
 */
public class LoginVO {

    private String token;
    private Long id;
    private String username;
    private String realName;
    private String role;
    private Long classId;

    public LoginVO(String token, Long id, String username, String realName, String role, Long classId) {
        this.token = token;
        this.id = id;
        this.username = username;
        this.realName = realName;
        this.role = role;
        this.classId = classId;
    }

    public String getToken() {
        return token;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getRealName() {
        return realName;
    }

    public String getRole() {
        return role;
    }

    public Long getClassId() {
        return classId;
    }
}
