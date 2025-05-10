package com.springleaf.zhihui.controller;

import cn.dev33.satoken.SaManager;
import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.dao.SaTokenDao;
import cn.dev33.satoken.stp.StpUtil;
import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.UserRegisterDTO;
import com.springleaf.zhihui.model.entity.User;
import com.springleaf.zhihui.model.vo.UserVO;
import com.springleaf.zhihui.service.UserService;
import com.springleaf.zhihui.utils.AccountValidatorUtil;
import com.springleaf.zhihui.utils.ThreadLocalUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@Slf4j
public class UserController {

    @Resource
    private UserService userService;

    /**
     * 注册
     */
    @PostMapping("/register")
    public Result<Void> register(@RequestBody UserRegisterDTO userRegisterDTO) {
        return userService.register(userRegisterDTO);
    }

    /**
     * 密码登录
     * @param account 手机号/邮箱
     * @param password 密码
     * @return 登录结果
     */
    @PostMapping("/loginPassword")
    public Result<UserVO> loginByPassword(@RequestParam String account, @RequestParam String password) {
        return userService.loginByAccount(account, password);
    }

    /**
     * 退出登录
     */
    @SaCheckLogin
    @GetMapping("/logout")
    public Result<Void> logout() {
        try {
            String token = StpUtil.getTokenValue();
            log.info("退出Token: {}", token);

            // 1. 加入黑名单（需Redis）
            SaTokenDao dao = SaManager.getSaTokenDao();
            dao.set("jwt-blacklist:" + token, "1", StpUtil.getTokenTimeout());

            // 2. 清理会话
            StpUtil.logout();
            return Result.success();
        } finally {
            ThreadLocalUtil.remove();
        }
    }

    @GetMapping("/{userId}")
    public Result<User> getUserInfo(@PathVariable Long userId) {
        return userService.getUserInfo(userId);
    }

    @PutMapping
    public Result<User> updateUser(@RequestBody User user) {
        return userService.updateUser(user);
    }

    @DeleteMapping("/{userId}")
    public Result<Void> deleteUser(@PathVariable Long userId) {
        return userService.deleteUser(userId);
    }

    @GetMapping("/check/username")
    public Result<Boolean> checkUsername(@RequestParam String username) {
        return Result.success(userService.isUsernameExist(username));
    }

    @GetMapping("/check/email")
    public Result<Boolean> checkEmail(@RequestParam String email) {
        return Result.success(userService.isEmailExist(email));
    }

    @GetMapping("/check/phone")
    public Result<Boolean> checkPhone(@RequestParam String phone) {
        return Result.success(userService.isPhoneExist(phone));
    }
}