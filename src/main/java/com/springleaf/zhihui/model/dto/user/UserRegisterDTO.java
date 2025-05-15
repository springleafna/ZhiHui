package com.springleaf.zhihui.model.dto.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterDTO {

    private String username;        // 用户名

    private String password;        // 密码

    private String email;           // 邮箱(唯一)

    private String phone;           // 手机号(唯一)

    private String avatarUrl;       // 头像URL
}
