package com.example.scoresystem.common;

/**
 * 登录用户上下文（存放在 ThreadLocal）
 */
public class LoginUser {

    private static final ThreadLocal<LoginUser> HOLDER = new ThreadLocal<>();

    private Long id;
    private String username;
    private String realName;
    private String role;
    private Long classId;

    public LoginUser() {
    }

    public LoginUser(Long id, String username, String realName, String role, Long classId) {
        this.id = id;
        this.username = username;
        this.realName = realName;
        this.role = role;
        this.classId = classId;
    }

    public static void set(LoginUser user) {
        HOLDER.set(user);
    }

    public static LoginUser get() {
        return HOLDER.get();
    }

    public static void clear() {
        HOLDER.remove();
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
