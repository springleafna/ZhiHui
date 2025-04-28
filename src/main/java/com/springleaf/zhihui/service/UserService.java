package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.User;

public interface UserService {
    // 用户注册
    Result<User> register(User user);

    // 用户登录
    Result<User> login(String username, String password);

    // 获取用户信息
    Result<User> getUserInfo(Long userId);

    // 更新用户信息
    Result<User> updateUser(User user);

    // 删除用户
    Result<Void> deleteUser(Long userId);

    // 检查用户名是否已存在
    boolean isUsernameExist(String username);

    // 检查邮箱是否已存在
    boolean isEmailExist(String email);

    // 检查手机号是否已存在
    boolean isPhoneExist(String phone);
}