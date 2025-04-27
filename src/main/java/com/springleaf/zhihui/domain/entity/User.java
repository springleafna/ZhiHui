package com.springleaf.zhihui.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
    private Long userId;            // 用户ID

    private String username;        // 用户名

    private String password;        // 加密密码

    private String email;           // 邮箱(唯一)

    private String phone;           // 手机号(唯一)

    private String avatarUrl;       // 头像URL

    private Integer accountStatus;  // 账号状态(0:禁用 1:正常)

    private Date lastLoginTime;     // 最后登录时间

    private Date createTime;         // 创建时间

    private Date updateTime;         // 更新时间

    private Boolean deleted;        // 软删除标记(0:正常 1:已删除)
}
