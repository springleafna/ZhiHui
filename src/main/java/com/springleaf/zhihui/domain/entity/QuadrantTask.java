package com.springleaf.zhihui.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 任务四象限实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuadrantTask {
    private Integer quadrantTaskId; // 象限任务ID

    private Integer userId; // 所属用户ID

    private String title; // 任务标题

    private String description; // 任务描述

    private Integer quadrantType; // 象限类型(1:紧急重要 2:紧急不重要 3:不紧急重要 4:不紧急不重要)

    private Date dueDate; // 截止日期

    private Integer completed = 0; // 完成状态(0:未完成 1:已完成)

    private Integer priority = 0; // 优先级(0:低 1:中 2:高)

    private Integer sortOrder = 0; // 排序序号

    private Date createTime; // 创建时间

    private Date updateTime; // 更新时间

    private Integer deleted = 0; // 删除标记(0:正常 1:删除)
}
