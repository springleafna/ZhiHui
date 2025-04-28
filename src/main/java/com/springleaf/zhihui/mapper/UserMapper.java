package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.domain.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;

@Mapper
public interface UserMapper {
    // 根据用户名查询用户
    User selectByUsername(@Param("username") String username);

    // 根据用户ID查询用户
    User selectById(@Param("userId") Long userId);

    // 插入用户
    int insert(User user);

    // 更新用户信息
    int update(User user);

    // 删除用户(软删除)
    int deleteById(@Param("userId") Long userId);

    // 根据邮箱查询用户
    User selectByEmail(@Param("email") String email);

    // 根据手机号查询用户
    User selectByPhone(@Param("phone") String phone);

    // 更新最后登录时间
    int updateLastLoginTime(@Param("userId") Long userId, @Param("lastLoginTime") Date lastLoginTime);
}