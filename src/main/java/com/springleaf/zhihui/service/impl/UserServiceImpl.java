package com.springleaf.zhihui.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.stp.parameter.SaLoginParameter;
import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.user.UserRegisterDTO;
import com.springleaf.zhihui.model.entity.User;
import com.springleaf.zhihui.mapper.UserMapper;
import com.springleaf.zhihui.model.vo.user.UserVO;
import com.springleaf.zhihui.service.UserService;
import com.springleaf.zhihui.utils.AccountValidatorUtil;
import com.springleaf.zhihui.utils.PasswordUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Date;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    @Override
    public Result<Void> register(UserRegisterDTO userRegisterDTO) {
        // 检查用户名是否已存在
        // 用户名目前设置的是可以重复
        /*if (isUsernameExist(userRegisterDTO.getUsername())) {
            return Result.error("用户名已存在");
        }*/
        if (userRegisterDTO.getUsername() == null || userRegisterDTO.getUsername().isEmpty()) {
            return Result.error("用户名不能为空！");
        }

        if (userRegisterDTO.getPassword() == null || userRegisterDTO.getPassword().isEmpty()) {
            return Result.error("密码不能为空！");
        }

        // 检查邮箱是否已存在
        if (userRegisterDTO.getEmail() != null && !userRegisterDTO.getEmail().isEmpty() && isEmailExist(userRegisterDTO.getEmail())) {
            return Result.error("邮箱已存在");
        }

        // 检查手机号是否已存在
        if (userRegisterDTO.getPhone() != null && !userRegisterDTO.getPhone().isEmpty() && isPhoneExist(userRegisterDTO.getPhone())) {
            return Result.error("手机号已存在");
        }

        User user = new User();
        BeanUtils.copyProperties(userRegisterDTO, user);
        // 密码加密
        String encryptedPassword = DigestUtils.md5DigestAsHex(userRegisterDTO.getPassword().getBytes());
        user.setPassword(encryptedPassword);

        // 插入用户
        int result = userMapper.insert(user);
        if (result > 0) {
            return Result.success();
        }
        return Result.error("注册失败！");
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
    public Result<UserVO> loginByAccount(String account, String password) {
        // 1. 校验账号格式是手机号还是邮箱
        AccountValidatorUtil.AccountType accountType = AccountValidatorUtil.detectAccountType(account);
        if (accountType == null) {
            return Result.error("账号格式无效");
        }

        UserVO userVO = new UserVO();
        User user;

        // 2. 根据不同类型处理
        switch (accountType) {
            case CHINA_PHONE:
                // 手机号登录逻辑
                user = userMapper.selectByPhone(account);
                if (user == null) {
                    return Result.error("账号或密码输入错误！");
                }
                // 检查账号状态
                if (user.getAccountStatus() == 0) {
                    return Result.error("账号已被禁用");
                }
                // 验证密码
                if (!PasswordUtil.matches(password, user.getPassword())) {
                    return Result.error("账号或密码输入错误！");
                }
                // 更新最后登录时间
                userMapper.updateLastLoginTime(user.getUserId(), new Date());
                BeanUtils.copyProperties(user, userVO);
            break;
            case EMAIL:
                // 邮箱登录逻辑
                user = userMapper.selectByEmail(account);
                if (user == null) {
                    return Result.error("账号或密码输入错误！");
                }
                // 检查账号状态
                if (user.getAccountStatus() == 0) {
                    return Result.error("账号已被禁用");
                }
                // 验证密码
                if (!PasswordUtil.matches(password, user.getPassword())) {
                    return Result.error("账号或密码输入错误！");
                }
                // 更新最后登录时间
                userMapper.updateLastLoginTime(user.getUserId(), new Date());
                BeanUtils.copyProperties(user, userVO);
            break;
            default:
                return Result.error("暂不支持该登录方式");
        }
        StpUtil.login(user.getUserId(), new SaLoginParameter());
        userVO.setToken(StpUtil.getTokenValue());
        return Result.success(userVO);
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

    // 登录逻辑
    public Result<UserVO> loginLogic(String account, String password, User user, UserVO userVO) {
        if (user == null) {
            return Result.error("账号或密码输入错误！");
        }
        // 检查账号状态
        if (user.getAccountStatus() == 0) {
            return Result.error("账号已被禁用");
        }
        // 验证密码
        String encryptedPassword = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!encryptedPassword.equals(user.getPassword())) {
            return Result.error("账号或密码输入错误！");
        }
        // 更新最后登录时间
        userMapper.updateLastLoginTime(user.getUserId(), new Date());
        BeanUtils.copyProperties(user, userVO);
        return Result.success(userVO);
    }
}