package com.springleaf.zhihui.common;

/**
 * @autor:CWJ
 * @time:2025/4/28
 **/

import org.springframework.util.DigestUtils;

public class PasswordUtil {
    public static String encrypt(String password) {
        return DigestUtils.md5DigestAsHex(password.getBytes());
    }

    public static boolean matches(String rawPassword, String encryptedPassword) {
        return encryptedPassword.equals(encrypt(rawPassword));
    }
}