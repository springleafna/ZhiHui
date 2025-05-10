package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.UserRegisterDTO;
import com.springleaf.zhihui.model.entity.User;
import com.springleaf.zhihui.model.vo.UserVO;
import com.springleaf.zhihui.service.UserService;
import com.springleaf.zhihui.utils.AccountValidatorUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Resource
    private UserService userService;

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