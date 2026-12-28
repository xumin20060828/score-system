package com.example.scoresystem.common;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 简易 Token 工具：登录成功后生成固定会话标识，内存保存登录信息。
 * 课程设计场景下不引入 Redis，使用内存 Map 即可满足演示要求。
 */
public class TokenUtil {

    private static final Map<String, LoginUser> TOKEN_STORE = new ConcurrentHashMap<>();

    public static String createToken(LoginUser user) {
        String token = java.util.UUID.randomUUID().toString().replace("-", "");
        TOKEN_STORE.put(token, user);
        return token;
    }

    public static LoginUser parse(String token) {
        if (token == null || token.isEmpty()) {
            return null;
        }
        return TOKEN_STORE.get(token);
    }

    public static void remove(String token) {
        if (token != null) {
            TOKEN_STORE.remove(token);
        }
    }
}
