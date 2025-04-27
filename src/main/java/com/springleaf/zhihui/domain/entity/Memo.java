package com.springleaf.zhihui.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 便签实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Memo {
    private Integer memoId; // 便签ID

    private Integer userId; // 所属用户ID

    private String title; // 便签标题

    private String content; // 便签内容

    private String color = "#FFFFFF"; // 便签颜色

    private Integer pinned = 0; // 是否置顶(0:否 1:是)

    private Date createTime; // 创建时间

    private Date updateTime; // 更新时间

    private Integer deleted = 0; // 删除标记(0:正常 1:删除)
}
