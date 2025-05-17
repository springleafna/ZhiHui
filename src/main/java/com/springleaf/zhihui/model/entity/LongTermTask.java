package com.springleaf.zhihui.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 长期任务实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LongTermTask {
    private Integer longTermTaskId; // 任务ID

    private Integer categoryId; // 所属任务类ID

    private Long userId; // 用户Id

    private String taskName; // 任务名称

    private String description; // 任务描述

    private Date dueDate; // 截止时间

    private Integer priority; // 优先级(0:低 1:中 2:高)

    private Integer completed; // 完成状态(0:未完成 1:已完成)

    private Integer sortOrder; // 排序序号

    private Date createTime; // 创建时间

    private Date updateTime; // 更新时间

    private Integer deleted; // 删除标记(0:正常 1:删除)
}
