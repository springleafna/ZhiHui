package com.springleaf.zhihui.utils;

import org.springframework.util.DigestUtils;

/**
 * 密码加密工具类
 */
public class PasswordUtil {
    public static String encrypt(String password) {
        return DigestUtils.md5DigestAsHex(password.getBytes());
    }

    public static boolean matches(String rawPassword, String encryptedPassword) {
        return encrypt(rawPassword).equals(encryptedPassword);
    }
}