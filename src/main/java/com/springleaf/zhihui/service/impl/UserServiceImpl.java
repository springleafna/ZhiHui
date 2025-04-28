package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.User;
import com.springleaf.zhihui.mapper.UserMapper;
import com.springleaf.zhihui.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Date;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public Result<User> register(User user) {
        // 检查用户名是否已存在
        if (isUsernameExist(user.getUsername())) {
            return Result.error("用户名已存在");
        }

        // 检查邮箱是否已存在
        if (user.getEmail() != null && isEmailExist(user.getEmail())) {
            return Result.error("邮箱已存在");
        }

        // 检查手机号是否已存在
        if (user.getPhone() != null && isPhoneExist(user.getPhone())) {
            return Result.error("手机号已存在");
        }

        // 密码加密
        String encryptedPassword = DigestUtils.md5DigestAsHex(user.getPassword().getBytes());
        user.setPassword(encryptedPassword);

        // 设置默认状态和删除标记
        user.setAccountStatus(1); // 默认启用
        user.setDeleted(false);
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());

        // 插入用户
        int result = userMapper.insert(user);
        if (result > 0) {
            return Result.success(user);
        }
        return Result.error("注册失败");
    }

    @Override
    public Result<User> login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            return Result.error("用户名或密码错误");
        }

        // 检查账号状态
        if (user.getAccountStatus() == 0) {
            return Result.error("账号已被禁用");
        }

        // 验证密码
        String encryptedPassword = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!encryptedPassword.equals(user.getPassword())) {
            return Result.error("用户名或密码错误");
        }

        // 更新最后登录时间
        user.setLastLoginTime(new Date());
        userMapper.updateLastLoginTime(user.getUserId(), user.getLastLoginTime());

        // 返回用户信息(不包含密码)
        user.setPassword(null);
        return Result.success(user);
    }

    @Override
    public Result<User> getUserInfo(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        // 不返回密码
        user.setPassword(null);
        return Result.success(user);
    }

    @Override
    public Result<User> updateUser(User user) {
        User existingUser = userMapper.selectById(user.getUserId());
        if (existingUser == null) {
            return Result.error("用户不存在");
        }

        // 检查邮箱是否被其他用户使用
        if (user.getEmail() != null && !user.getEmail().equals(existingUser.getEmail())) {
            if (isEmailExist(user.getEmail())) {
                return Result.error("邮箱已被其他用户使用");
            }
        }

        // 检查手机号是否被其他用户使用
        if (user.getPhone() != null && !user.getPhone().equals(existingUser.getPhone())) {
            if (isPhoneExist(user.getPhone())) {
                return Result.error("手机号已被其他用户使用");
            }
        }

        // 更新用户信息
        user.setUpdateTime(new Date());
        int result = userMapper.update(user);
        if (result > 0) {
            return Result.success(userMapper.selectById(user.getUserId()));
        }
        return Result.error("更新失败");
    }

    @Override
    public Result<Void> deleteUser(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }

        int result = userMapper.deleteById(userId);
        if (result > 0) {
            return Result.success();
        }
        return Result.error("删除失败");
    }

    @Override
    public boolean isUsernameExist(String username) {
        return userMapper.selectByUsername(username) != null;
    }

    @Override
    public boolean isEmailExist(String email) {
        return email != null && userMapper.selectByEmail(email) != null;
    }

    @Override
    public boolean isPhoneExist(String phone) {
        return phone != null && userMapper.selectByPhone(phone) != null;
    }
}