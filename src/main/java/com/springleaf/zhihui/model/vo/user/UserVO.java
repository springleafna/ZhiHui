package com.springleaf.zhihui.model.vo.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserVO {
    private Long userId;            // 用户ID

    private String username;        // 用户名

    private String email;           // 邮箱(唯一)

    private String phone;           // 手机号(唯一)

    private String avatarUrl;       // 头像URL

    private String token;
}
